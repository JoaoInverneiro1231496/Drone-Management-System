#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

#include "../../include/config.h"
#include "../../include/file_handler.h"
#include "../../include/string_handler.h"
#include "../../include/Point3D.h"

#include "../../include/drone.h"

int drone_process(char* filename, int pipe) {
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

        // Free the memory
        for(int j = 0; j < value_count; j++) free(values[j]);
        free(values);
        free(coords[i]);
    }

    free(coords);
    free(file_data);
    
    return 1;
}