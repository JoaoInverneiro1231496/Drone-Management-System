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

#include "../../include/coordinator.h"

// Filter non regular files
int filter(const struct dirent *name) {
  return name->d_type == DT_REG;
}

// Kill processes and reap them to avoid zombies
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

// Free memory allocated by scandir
void free_scripts(struct dirent **scripts, int count) {
    for (int i = 0; i < count; i++) {
        free(scripts[i]);
    }
    free(scripts);
}

int scan_scripts(struct dirent ***scripts_out) {
    int count = scandir(DIRECTORY_NAME, scripts_out, filter, alphasort);
    if (count == -1) print_error("Error: Failed to scan script directory.");
    else if(count == 0) print_error("Error: No script files found");
    return count;
}

int create_child_pipes(int pipes[][2], int count) {
    for (int i = 0; i < count; i++) {
        if (pipe(pipes[i]) == -1) {
            print_error("Error: Failed to create pipe");
            return 0;
        }
    }
    return 1;
}

void close_read_pipes(int pipes[][2], int count) {
    for (int i = 0; i < count; i++) {
        close(pipes[i][0]); // Read end
    }
}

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

void coordinate_drones(int pipes[][2], int script_count, int child_pids[]) {
    Point3D point;

    // Create the HashMap list
    HashMapList list;
    init_hashmap_list(&list);

    int finished_reads = 0;
    int timestep = 0;
    int colision_count = 0; // Stores the quantity of colisions that ocurred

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
            
            // Continue if no colision ocurred
            if(added){ 
                if(kill(child_pids[i], SIGUSR2) == -1)
                    print_error("Error: Failed to send process continuation signal");
                continue;
            } 

            // Drone colosion ocurred
            colision_count++;

            // Get the PID of the drone that have colided
            int drone_pid;
            get(&list.tail->map, point, &drone_pid);

            // Make the colision warning log
            char msg[256];
            snprintf(msg, sizeof(msg),
                "Timestep %d: Collision detected at (%d, %d, %d) between drone \"%d\" and drone \"%d\"",
                timestep, point.x, point.y, point.z, drone_pid, child_pids[i]);
            log_message(msg, LOG_WARNING);

            // Notify drones of colision
            if (kill(child_pids[i], SIGUSR1) == -1 || kill(drone_pid, SIGUSR1) == -1) 
                print_error("Error: Failed to send colision message to drone");
            
            // Check if colisions exceed the threshold
            if(colision_count >= COLISION_THRESHOLD){

                // Kill drone processes
                kill_processes(child_pids, script_count);

                // Log 
                snprintf(msg, sizeof(msg),
                    "Collision threshold exceeded: %d collisions detected", colision_count);
                log_message(msg, LOG_ERROR);
                printf("Collision threshold exceeded: %d collisions detected!\n", colision_count);

                // Finish the drone coordination
                finished_reads = script_count;
                break;
            }
        }

        timestep++; // Advance the time step
    }

    free_hashmap_list(&list);
}

int start_simulation() {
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
    coordinate_drones(pipes, script_count, child_pids);

    // Close read after coordinator process finishes
    close_read_pipes(pipes, script_count);
    return 0;
}