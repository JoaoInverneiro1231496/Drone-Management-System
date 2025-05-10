#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <signal.h>
#include <time.h>

#include "../../include/config.h"
#include "../../include/file_handler.h"
#include "../../include/string_handler.h"
#include "../../include/Point3D.h"
#include "../../include/console_handler.h"

#include "../../include/drone.h"

volatile int pipe_fd = -1;

void handle_USR1(int sig) {
    if(sig != SIGUSR1) return;

    char msg[256];
    snprintf(msg, sizeof(msg), "Collision detected! Drone %d collided!\n", getpid());
    write(STDOUT_FILENO, msg, strlen(msg));
}

void handle_termination(int sig) {
    if(sig != SIGTERM && sig != SIGINT) return;

    if (pipe_fd != -1) close(pipe_fd);
    
    _exit(0); // Use _exit to avoid unsafe cleanup in signal context
}

int setup_usr1_handler() {
    struct sigaction sa;
    memset(&sa, 0, sizeof(struct sigaction)); // Set the structure to zeroes
    sa.sa_handler = handle_USR1;

    // Block termination signals only during SIGUSR1 handling
    sigemptyset(&sa.sa_mask);
    sigaddset(&sa.sa_mask, SIGINT);
    sigaddset(&sa.sa_mask, SIGTERM);
    sa.sa_flags = 0;

    if (sigaction(SIGUSR1, &sa, NULL) == -1) {
        print_error("Error: sigaction for SIGUSR1 failed");
        return 0;
    }
    return 1;
}

int setup_term_handlers() {
    struct sigaction sa;
    memset(&sa, 0, sizeof(struct sigaction));
    sa.sa_handler = handle_termination;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;

    if (sigaction(SIGTERM, &sa, NULL) == -1 || sigaction(SIGINT, &sa, NULL) == -1) {
        print_error("Error: sigaction for SIGTERM/SIGINT failed");
        return 0;
    }
    return 1;
}

int drone_process(char* filename, int pipe) {
    pipe_fd = pipe;

    if(!setup_usr1_handler() || !setup_term_handlers())
        return 0;

    // Make the path for the file
    char path[FILE_NAME_LENGTH];
    snprintf(path, sizeof(path), "%s/%s", DIRECTORY_NAME, filename);

    // Get all the data from the file
    char* file_data = read_file(path);
    if(file_data == NULL) return 0; // Drone couldnt read file

    // Get the coord array from the file
    char** coords = NULL;
    int coord_count = str_split(file_data, &coords, "\n");

    // Iterate through all the coords
    for(int i = 0; i < coord_count; i++){

        // Get the values of each coordinate
        char** values = NULL;
        int value_count = str_split(coords[i], &values, ";");

        // Make the point 3D structure
        Point3D point = {
            atoi(values[0]), atoi(values[1]), atoi(values[2])
        };

        // Write the point to the pipe
        write(pipe, &point, sizeof(Point3D));
        
        // Sleep for 250 milliseconds
        struct timespec ts = {0, 250 * 1000000};  // 0.25 seconds
        nanosleep(&ts, NULL);

        // Free the memory
        for(int j = 0; j < value_count; j++) free(values[j]);
        free(values);
        free(coords[i]);
    }

    free(coords);
    free(file_data);
    
    return 1;
}