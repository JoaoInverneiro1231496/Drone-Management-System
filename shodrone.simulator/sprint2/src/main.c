#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#include "../include/random.h"
#include "../include/console_handler.h"
#include "../include/coordinator.h"

void print_help() {
    printf("Usage:\n");
    printf("\t-help                   \tShow this help message and exit\n");
    printf("\t-random <dq> <x> <y> <z>\tMake teh random drone scripts\n");
    printf("\nIf no flags are provided, the program runs in normal mode.\n");
}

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

int main(int argc, char *argv[]){

    int status = 0;
    for(int i = 1; i < argc; i++){

        if(strcmp(argv[i], "-help") == 0){
            print_help();
            status = 1;
        }
        else if(strcmp(argv[i], "-random") == 0){
            status = handle_random_args(argv, i, argc);
            i += 4; // Skip the arguments handled
        }
        else print_error_value("Warning: Unknown flag", argv[i]);

        if(status == -1) return 1;
    }

    start_simulation();

    return 0;
}