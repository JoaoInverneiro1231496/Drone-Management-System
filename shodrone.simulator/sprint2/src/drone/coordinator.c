#define _GNU_SOURCE

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <dirent.h>
#include <unistd.h>
#include <sys/wait.h>

#include "../../include/config.h"
#include "../../include/console_handler.h"

#include "../../include/coordinator.h"

// Filter non regular files
int filter(const struct dirent *name) {
  return name->d_type == DT_REG;
}

void kill_process(pid_t *processes, int quantity) {
    // Kill any already-forked child processes
    for (int j = 0; j < quantity; j++) {
        kill(processes[j], SIGTERM);
    }

    // Wait for the terminated children to avoid zombies
    for (int j = 0; j < quantity; j++) {
        waitpid(processes[j], NULL, 0);
    }
}

int start_simulation() {
    // Stores the drone script names
    struct dirent **scripts;
    int script_quantity;

    // Get the files
    script_quantity = scandir(DIRECTORY_NAME, &scripts, filter, alphasort);
    if(script_quantity == -1){
        print_error("Error: Failed to fetch the drone script files");
        return -1;
    }

    // Stores the process id of each drone
    pid_t cpid[script_quantity];
    int fork_failure = 0; // Used to check if a fork failed
    int i;

    // Make child process to represent the drones
    for(i = 0; i < script_quantity; i++){
        cpid[i] = fork();

        // Check if the fork was successfull
        if(cpid[i] < 0) {
            print_error("Error: Fork failed");
            fork_failure = 1;
            break;
        }

        if(cpid[i] == 0){ // Child process
            // Drone code
            printf("Drone %d: %d process, %s file\n", i, getpid(), scripts[i]->d_name);
            exit(0);
        }

    }

    // Terminate child processes if fork failure
    if (fork_failure) {
        kill_process(cpid, i);
        return -1;
    }

    // Free memory allocated by scandir
    for (int i = 0; i < script_quantity; i++) {
        free(scripts[i]);
    }
    free(scripts);

    // The rest of the code

    return 0;
}