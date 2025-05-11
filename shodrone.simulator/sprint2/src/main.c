#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#include "../include/random.h"
#include "../include/console_handler.h"
#include "../include/coordinator.h"

/**
 * @brief Prints usage instructions for the program.
 *
 * Explains how to run the program in normal mode, help mode, or random script generation mode.
 */
void print_help() {
    printf("Usage:\n");
    printf("\t-help                   \tShow this help message and exit\n");
    printf("\t-random <dq> <x> <y> <z>\tMake teh random drone scripts\n");
    printf("\nIf no flags are provided, the program runs in normal mode.\n");
}

/**
 * @brief Handles the `-random` flag arguments and initiates random drone script generation.
 *
 * Expects 4 arguments: <dq> <x> <y> <z> representing number of drones and grid size.
 *
 * @param argv Command-line argument array.
 * @param index Index of the `-random` flag in argv.
 * @param argc Argument count.
 * @return 0 on success, -1 on invalid input or failure.
 */
int handle_random_args(char *argv[], int index, int argc) {
    
    // Check if the arguments are the correct quantity
    if(index + 4 > argc) {
        fprintf(stderr, "Error: -random requires 4 arguments.\n");
        return -1;
    }

    // Get the inserted data
    int drone_quant = atoi(argv[index + 1]);
    int x_size = atoi(argv[index + 2]);
    int y_size = atoi(argv[index + 3]);
    int z_size = atoi(argv[index + 4]);

    // Check if its valid data
    if(drone_quant <= 0 || x_size <= 0 || y_size <= 0 || z_size <= 0){
        fprintf(stderr, "Error: Arguments must be positive integers.\n");
        return -1;
    }

    // Run the random file generation
    return generate_random_files(drone_quant, x_size, y_size, z_size);
}

/**
 * @brief Entry point for the program. Parses command-line flags and runs the simulation.
 *
 * Supported flags:
 * - `-help`: Display help information.
 * - `-random <dq> <x> <y> <z>`: Generate random drone scripts.
 *
 * If no arguments are given, it proceeds with the standard simulation.
 *
 * @param argc Argument count.
 * @param argv Argument vector.
 * @return 0 on success, 1 on error.
 */
int main(int argc, char *argv[]){

    int status = 0;
    for(int i = 1; i < argc; i++){

        if(strcmp(argv[i], "-help") == 0){
            print_help();
            status = -1;
        }
        else if(strcmp(argv[i], "-random") == 0){
            status = handle_random_args(argv, i, argc);
            i += 4; // Skip the arguments handled
        }
        else print_error_value("Warning: Unknown flag", argv[i]);

        if(status == -1) return 1;
    }

    if(start_simulation() == -1)
        return 1;

    return 0;
}