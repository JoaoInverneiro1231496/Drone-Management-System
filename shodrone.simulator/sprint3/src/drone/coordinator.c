#define _GNU_SOURCE

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <dirent.h>
#include <unistd.h>
#include <signal.h>
#include <sys/wait.h>

#include "../../include/config.h"
#include "../../include/console_handler.h"
#include "../../include/LinkedList.h"
#include "../../include/drone.h"
#include "../../include/logger.h"
#include "../../include/report.h"
#include "../../include/SharedData.h"

#include "../../include/coordinator.h"

/**
 * @brief Filters out non-regular files during directory scanning.
 *
 * @param name Pointer to dirent structure.
 * @return 1 if the entry is a regular file, 0 otherwise.
 */
int filter(const struct dirent *name) {
  return name->d_type == DT_REG;
}

/**
 * @brief Terminates child processes and waits for them to prevent zombies.
 *
 * @param processes Array of child process PIDs.
 * @param quantity Number of child processes.
 */
void kill_processes(pid_t *processes, int quantity) {
    // Kill any already-forked child processes
    for (int i = 0; i < quantity; i++) {
        kill(processes[i], SIGTERM);
    }

    // Wait for the terminated children to avoid zombies
    for (int i = 0; i < quantity; i++) {
        waitpid(processes[i], NULL, 0);
    }
}

/**
 * @brief Frees memory allocated by scandir for script file entries.
 *
 * @param scripts Array of dirent pointers.
 * @param count Number of entries to free.
 */
void free_scripts(struct dirent **scripts, int count) {
    for (int i = 0; i < count; i++) {
        free(scripts[i]);
    }
    free(scripts);
}

/**
 * @brief Scans the script directory and returns an array of script files.
 *
 * Filters only regular files using filter().
 *
 * @param scripts_out Output parameter to hold array of script dirent pointers.
 * @return Number of scripts found or -1 on failure.
 */
int scan_scripts(struct dirent ***scripts_out) {
    int count = scandir(DIRECTORY_NAME, scripts_out, filter, alphasort);
    if (count == -1) print_error("Error: Failed to scan script directory.");
    else if(count == 0) print_error("Error: No script files found");
    return count;
}

int make_drones(struct dirent **scripts, SharedDrones* shared, pid_t *pids) {
    for (int i = 0; i < shared->drone_count; i++) {
        pids[i] = fork();

        if (pids[i] < 0) {
            print_error("Error: Fork failed.");
            return i;
        }

        if (pids[i] == 0) {
            // Drone update positions 
            int process_success = drone_process(scripts[i]->d_name, get_drone_slot(shared, i));
            exit(!process_success);
        }
    }
    return shared->drone_count;
}

SimulationReport coordinate_drones(SharedDrones* shared, sem_t** sem_ready, sem_t** sem_done, int collision, int child_pids[]) {
    // Create the report struct
    SimulationReport report;
    init_report(&report, shared->drone_count, collision, child_pids);

    // Create the HashMap list
    HashMapList list;
    init_hashmap_list(&list);

    // Stores different counts
    int finished_reads = 0;
    int finished_ids[shared->drone_count]; // Stores what drones have ended
    memset(finished_ids, 0, sizeof(finished_ids));
    int timestep = 0;

    // Loops through all timesteps
    while(finished_reads < shared->drone_count){

        // Add an HashMap to the list
        append_hashmap(&list, shared->drone_count);

        // Go through each drone
        for(int i = 0; i < shared->drone_count; i++) {
            sem_wait(sem_ready[i]); // Wait for the drone to write

            // Skip the drones that have ended
            if(shared->slots[i].status == -1) {
                if(finished_ids[i] == 0) { 
                    finished_ids[i] = 1;
                    finished_reads++;
                }
                continue;
            }

            // Get the point
            Point3D point = shared->slots[i].point;
            //fprintf(stderr, "Point %d, (%d,%d,%d)\n", i, point.x, point.y, point.z);
            sem_post(sem_done[i]); // Tell the drone that it has been read

            // Add point to the HashMap
            int added = add(&list.tail->map, point, child_pids[i]);

            // Continue if no collision ocurred
            if(added){ 
                if(kill(child_pids[i], SIGUSR2) == -1)
                    print_error("Error: Failed to send process continuation signal");
                continue;
            }

            // =========== Collision ocurred ===========

            // Get the PID of the drone that have colided
            int drone_pid;
            get(&list.tail->map, point, &drone_pid);

            // Add collision to report
            add_collision(&report, timestep, point, drone_pid, child_pids[i]);

            // Make the collision warning log
            char msg[256];
            snprintf(msg, sizeof(msg),
                "Timestep %3d: Collision detected at (%d, %d, %d) between drone \"%d\" and drone \"%d\"",
                timestep, point.x, point.y, point.z, drone_pid, child_pids[i]);
            log_message(msg, LOG_WARNING);

            // Notify drones of collision
            if (kill(child_pids[i], SIGUSR1) == -1 || kill(drone_pid, SIGUSR1) == -1) 
                print_error("Error: Failed to send collision message to drone");

            // Check if collisions exceed the threshold
            if(report.collision_count >= report.collision_capacity){

                // Kill drone processes
                kill_processes(child_pids, shared->drone_count);

                // Log 
                snprintf(msg, sizeof(msg),
                    "Collision threshold exceeded: %d collisions detected", report.collision_count);
                log_message(msg, LOG_ERROR);
                printf("Collision threshold exceeded: %d collisions detected!\n", report.collision_count);

                // Finish the drone coordination
                finished_reads = shared->drone_count;
                break;
            }
        }

        timestep++; // Advance the time step
    }

    free_hashmap_list(&list);
    return report;
}

int start_simulation(int collision_threshold) {
    struct dirent **scripts = NULL;
    int script_count = scan_scripts(&scripts);
    if (script_count <= 0) return -1;

    // Make the shared memory for all child processes
    int shm_fd;
    SharedDrones *shared = create_shared_drones(script_count, &shm_fd, DRONE_SHM_NAME);
    if (!shared){
        free_scripts(scripts, script_count);
        return -1;
    }

    // Make the semaphores
    sem_t* sem_ready[script_count];
    sem_t* sem_done[script_count];
    if(open_semaphores(shared, sem_ready, sem_done) != 0){
        free_scripts(scripts, script_count);
        free_shared_drones(shared, shm_fd, DRONE_SHM_NAME);
        return -1;
    }

    // Stores the process id of each drone
    pid_t child_pids[script_count];

    // Make the child processes and run their code
    int forked_count = make_drones(scripts, shared, child_pids);
    if (forked_count < script_count) {
        kill_processes(child_pids, forked_count); // Only kill forked children
        free_shared_drones(shared, shm_fd, DRONE_SHM_NAME);
        free_scripts(scripts, script_count);
        return -1;
    }

    free_scripts(scripts, script_count);

    // Coordinator code
    SimulationReport report = coordinate_drones(shared, sem_ready, sem_done, collision_threshold, child_pids);
    write_simulation_report(&report);
    free_report(&report);

    // Free the shared memory
    free_shared_drones(shared, shm_fd, DRONE_SHM_NAME);
    return 0;
}