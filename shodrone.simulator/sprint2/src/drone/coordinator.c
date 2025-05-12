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

/**
 * @brief Creates unnamed pipes for inter-process communication.
 *
 * @param pipes 2D array to store pipe file descriptors.
 * @param count Number of pipes to create.
 * @return 1 on success, 0 on failure.
 */
int create_child_pipes(int pipes[][2], int count) {
    for (int i = 0; i < count; i++) {
        if (pipe(pipes[i]) == -1) {
            print_error("Error: Failed to create pipe");
            return 0;
        }
    }
    return 1;
}

/**
 * @brief Closes the read ends of all pipes.
 *
 * @param pipes 2D array of pipe file descriptors.
 * @param count Number of pipes.
 */
void close_read_pipes(int pipes[][2], int count) {
    for (int i = 0; i < count; i++) {
        close(pipes[i][0]); // Read end
    }
}

/**
 * @brief Forks and starts drone processes for each script file.
 *
 * Sets up dedicated pipes for communication and invokes drone_process().
 *
 * @param scripts Array of script filenames.
 * @param script_count Number of scripts.
 * @param pipes 2D array of pipe file descriptors.
 * @param pids Output array to store child PIDs.
 * @return Number of successfully forked processes, or less on error.
 */
int make_drones(struct dirent **scripts, int script_count, int pipes[][2], pid_t *pids) {
    for (int i = 0; i < script_count; i++) {
        pids[i] = fork();

        if (pids[i] < 0) {
            print_error("Error: Fork failed");
            return i;
        }

        if (pids[i] == 0) {
            // Close all pipes except own write end
            for (int j = 0; j < script_count; j++) {
                close(pipes[j][0]);
                if (j != i) close(pipes[j][1]);
            }

            // Drone update positions 
            int process_success = drone_process(scripts[i]->d_name, pipes[i][1]);

            close(pipes[i][1]);
            exit(!process_success);
        }

        // Close write end
        close(pipes[i][1]);
    }
    return script_count;
}

/**
 * @brief Coordinates drone movement, detects collisions, and logs/report results.
 *
 * Reads drone updates through pipes, detects spatial collisions per timestep,
 * sends signals accordingly, and terminates on collision threshold.
 *
 * @param pipes 2D array of pipe file descriptors.
 * @param script_count Number of drone scripts/processes.
 * @param collision The collision threshold for the simulation.
 * @param child_pids Array of drone PIDs.
 * @return SimulationReport object with the results.
 */
SimulationReport coordinate_drones(int pipes[][2], int script_count, int collision, int child_pids[]) {
    Point3D point;

    // Create the report struct
    SimulationReport report;
    init_report(&report, script_count, collision, child_pids);

    // Create the HashMap list
    HashMapList list;
    init_hashmap_list(&list);

    int finished_reads = 0;
    int timestep = 0;

    while(finished_reads < script_count){

        // Add an HashMap to the list
        append_hashmap(&list, script_count);

        for(int i = 0; i < script_count; i++){
            if(!read(pipes[i][0], &point, sizeof(Point3D))){
                finished_reads++;
                continue;
            }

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
                kill_processes(child_pids, script_count);

                // Log 
                snprintf(msg, sizeof(msg),
                    "Collision threshold exceeded: %d collisions detected", report.collision_count);
                log_message(msg, LOG_ERROR);
                printf("Collision threshold exceeded: %d collisions detected!\n", report.collision_count);

                // Finish the drone coordination
                finished_reads = script_count;
                break;
            }
        }

        timestep++; // Advance the time step
    }

    free_hashmap_list(&list);
    return report;
}

/**
 * @brief Orchestrates the full simulation: setup, execution, coordination, and cleanup.
 *
 * Handles script scanning, pipe and process creation, and final report generation.
 * 
 * @param collision_threshold The collision threshold for the simulation
 *
 * @return 0 on success, -1 on failure.
 */
int start_simulation(int collision_threshold) {
    struct dirent **scripts = NULL;
    int script_count = scan_scripts(&scripts);
    if (script_count <= 0) return -1;

    // Stores the process id of each drone
    pid_t child_pids[script_count];
    int pipes[script_count][2]; // Stores the pipe file descriiptors

    // Make the pipes for all the child processes
    if (!create_child_pipes(pipes, script_count)) {
        free_scripts(scripts, script_count);
        return -1;
    }

    // Make the child processes and run their code
    int forked_count = make_drones(scripts, script_count, pipes, child_pids);
    if (forked_count < script_count) {
        kill_processes(child_pids, forked_count); // Only kill forked children
        close_read_pipes(pipes, script_count);
        free_scripts(scripts, script_count);
        return -1;
    }

    free_scripts(scripts, script_count);

    // Coordinator code
    SimulationReport report = coordinate_drones(pipes, script_count, collision_threshold, child_pids);
    write_simulation_report(&report);
    free_report(&report);

    // Close read after coordinator process finishes
    close_read_pipes(pipes, script_count);
    return 0;
}