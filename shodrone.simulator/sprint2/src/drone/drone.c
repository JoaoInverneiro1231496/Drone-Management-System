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

/**
 * @brief File descriptor for the communication pipe. Marked volatile due to signal handling.
 */
volatile int pipe_fd = -1;

/**
 * @brief Stores the signal received by the process. Used to synchronize with signal handlers.
 */
volatile sig_atomic_t signal_received = 0;

/**
 * @brief Handles coordination signals (e.g., SIGUSR1) sent to the drone process.
 *
 * For SIGUSR1, prints a collision warning with the drone's PID to STDOUT.
 * Sets the global `signal_received` to the received signal number.
 *
 * @param sig Signal number received.
 */
void signal_handler(int sig) {
    signal_received = sig;

    if(sig == SIGUSR1) {
        char msg[256];
        snprintf(msg, sizeof(msg), "Collision detected! Drone %d collided!\n", getpid());
        write(STDOUT_FILENO, msg, strlen(msg));
    }
}

/**
 * @brief Handles termination signals (e.g., SIGTERM, SIGINT).
 *
 * Closes the pipe file descriptor and exits the process immediately.
 *
 * @param sig Signal number received.
 */
void handle_termination(int sig) {
    if(sig != SIGTERM && sig != SIGINT) return;

    if (pipe_fd != -1) close(pipe_fd);
    _exit(0); // Safe exit from signal context
}

/**
 * @brief Sets up a signal handler for the given signal number.
 *
 * Optionally blocks SIGINT and SIGTERM while the handler is running.
 *
 * @param signum Signal number to handle.
 * @param handler Function to call when the signal is received.
 * @param block_sigint_term If non-zero, blocks SIGINT and SIGTERM in handler.
 * @return 1 on success, 0 on failure.
 */
int setup_signal_handler(int signum, void (*handler)(int), int block_sigint_term) {
    struct sigaction sa;
    memset(&sa, 0, sizeof(struct sigaction)); // Set the structure to zeroes
    sa.sa_handler = handler;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;

    if(block_sigint_term){
        sigaddset(&sa.sa_mask, SIGINT);
        sigaddset(&sa.sa_mask, SIGTERM);
    }

    return sigaction(signum, &sa, NULL) != -1;
}

/**
 * @brief Configures signal handlers for drone coordination (SIGUSR1 and SIGUSR2).
 *
 * These signals indicate synchronization or collision events.
 *
 * @return 1 if all handlers were set successfully, 0 otherwise.
 */
int setup_coordination_handlers() {
    return setup_signal_handler(SIGUSR1, signal_handler, 1) &&
           setup_signal_handler(SIGUSR2, signal_handler, 1);
}

/**
 * @brief Configures signal handlers for process termination (SIGTERM and SIGINT).
 *
 * Used to cleanly shut down the drone process.
 *
 * @return 1 if all handlers were set successfully, 0 otherwise.
 */
int setup_term_handlers() {
    return setup_signal_handler(SIGTERM, handle_termination, 0) &&
           setup_signal_handler(SIGINT, handle_termination, 0);
}

/**
 * @brief Main loop for a drone process.
 *
 * Reads coordinate data from a script file, writes each `Point3D` to a pipe,
 * and waits for coordination signals between each movement.
 *
 * @param filename The name of the file containing the drone path.
 * @param pipe Pipe file descriptor to communicate coordinates.
 * @return 1 on success, 0 on failure.
 */
int drone_process(char* filename, int pipe) {
    pipe_fd = pipe;

    if(!setup_coordination_handlers() || !setup_term_handlers())
        return 0;

    // Block SIGUSR1 and SIGUSR2 now
    sigset_t full_mask, empty_set;
    sigemptyset(&full_mask);
    sigaddset(&full_mask, SIGUSR1);
    sigaddset(&full_mask, SIGUSR2);
    sigprocmask(SIG_BLOCK, &full_mask, NULL);

    // Prepare a mask that *unblocks* the signals during suspend
    sigemptyset(&empty_set); 

    // Make the path for the file
    char path[FILE_NAME_LENGTH];
    snprintf(path, sizeof(path), "%s/%s", DIRECTORY_NAME, filename);

    // Get all the data from the file
    char* file_data = read_file(path);
    if(file_data == NULL) return 0; // Drone couldnt read file

    // Get the coord array from the file
    char** coords = NULL;
    int coord_count = str_split(file_data, &coords, "\n");
    if (coord_count <= 0) {
        print_error("Malformed drone script");
        free(file_data);
        return 0;
    }

    // Iterate through all the coords
    for(int i = 0; i < coord_count; i++){

        // Get the values of each coordinate
        char** values = NULL;
        int value_count = str_split(coords[i], &values, ";");

        if (value_count != 3) {
            print_error("Malformed coordinate data");
            for (int j = 0; j < value_count; ++j) free(values[j]);
            free(values);
            continue;
        }

        // Make the point 3D structure
        Point3D point = {
            atoi(values[0]), atoi(values[1]), atoi(values[2])
        };

        // Write the point to the pipe
        write(pipe, &point, sizeof(Point3D));

        signal_received = 0;
        while (!signal_received) {
            sigsuspend(&empty_set);  // This temporarily unblocks SIGUSR1/SIGUSR2
        }

        // Free the memory
        for(int j = 0; j < value_count; j++) free(values[j]);
        free(values);
        free(coords[i]);
    }

    // Restore original mask
    sigprocmask(SIG_SETMASK, &empty_set, NULL);

    free(coords);
    free(file_data);
    
    return 1;
}