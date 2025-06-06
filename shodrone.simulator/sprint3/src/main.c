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
    printf("\t-help                        \tShow this help message and exit\n");
    printf("\t-random <dq> <tq> <x> <y> <z>\tMake the random drone scripts\n");
    printf("\t-collision-threshold <th>    \tDefine the collision threshold (1 by default)\n");
    printf("\nIf no flags are provided, the program runs in normal mode.\n");
}

/**
 * @brief Handles the `-random` flag arguments and initiates random drone script generation.
 *
 * Expects 5 arguments: <dq> <tq> <x> <y> <z> representing number of drones, timestep quantity and grid size.
 *
 * @param argv Command-line argument array.
 * @param index Index of the `-random` flag in argv.
 * @param argc Argument count.
 * @return 0 on success, -1 on invalid input or failure.
 */
int handle_random_args(char *argv[], int index, int argc) {
    
    // Check if the arguments are the correct quantity
    if(index + 6 > argc) {
        print_error("Error: -random requires 5 arguments");
        return -1;
    }

    // Get the inserted data
    int drone_quant = atoi(argv[index + 1]);
    int timestep_quant = atoi(argv[index + 2]);
    int x_size = atoi(argv[index + 3]);
    int y_size = atoi(argv[index + 4]);
    int z_size = atoi(argv[index + 5]);

    // Check if its valid data
    if(drone_quant <= 0 || timestep_quant <= 0 || x_size <= 0 || y_size <= 0 || z_size <= 0){
        print_error("Error: Arguments must be positive integers");
        return -1;
    }

    // Run the random file generation
    return generate_random_files(drone_quant, timestep_quant, x_size, y_size, z_size);
}

/**
 * @brief Handles the `-collision-threshold` flag argument.
 *
 * Expects 1 argument: <th> representing the collision threshold.
 *
 * @param argv Command-line argument array.
 * @param index Index of the `-collision-threshold` flag in argv.
 * @param argc Argument count.
 * @return threshold on success, -1 on invalid input or failure.
 */
int handle_threshold(char *argv[], int index, int argc) {

    // Check if the arguments are the correct quantity
    if(index + 1 > argc) {
        print_error("Error: -collision-threshold requires 1 argument");
        return -1;
    }

    // Get the threshold
    int threshold = atoi(argv[index + 1]);

    // Check if its valid data
    if(threshold <= 0){
        print_error("Error: Argument must be positive integer");
        return -1;
    }

    return threshold;
}

/**
 * @brief Entry point for the program. Parses command-line flags and runs the simulation.
 *
 * Supported flags:
 * - `-help`: Display help information.
 * - `-random <dq> <tq> <x> <y> <z>`: Generate random drone scripts.
 * - `-collision-threshold <th>`: Define the collision threshold.
 *
 * If no arguments are given, it proceeds with the standard simulation.
 *
 * @param argc Argument count.
 * @param argv Argument vector.
 * @return 0 on success, 1 on error.
 */
int main(int argc, char *argv[]){
    int collision_threshold = 1; // Default threshold of 1

    int status = 0;
    for(int i = 1; i < argc; i++){

        if(strcmp(argv[i], "-help") == 0 || strcmp(argv[i], "-h") == 0){
            print_help();
            status = -1;
        }
        else if(strcmp(argv[i], "-random") == 0 || strcmp(argv[i], "-r") == 0){
            status = handle_random_args(argv, i, argc);
            i += 5; // Skip the arguments handled
        }
        else if(strcmp(argv[i], "-collision-threshold") == 0 || strcmp(argv[i], "-c") == 0){
            collision_threshold = handle_threshold(argv, i, argc);
            if(collision_threshold == -1) status = -1;

            i++; // Skip the arguments handled
        }
        else print_error_value("Warning: Unknown flag", argv[i]);

        if(status == -1) return 1;
    }

    if(start_simulation(collision_threshold) == -1){
        printf("An error ocurred during the simulation!\n");
        return 1;
    }
        
    printf("The simulation was successfull!\n");
    return 0;
}