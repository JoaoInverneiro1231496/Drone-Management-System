#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <string.h>
#include <errno.h>
#include <unistd.h>
#include <sys/wait.h>

#include "../../include/random.h"

#include "../../include/file_handler.h"
#include "../../include/string_handler.h"

#define POINT_QUANT 100
#define BUFFER_SIZE 128

#define DIRECTORY_NAME "resources/"
#define FILE_NAME_BASE "drone_script_"
#define FILE_NAME_LENGTH 64

void print_error2(const char *msg) {
    fprintf(stderr, "%s: %s\n", msg, strerror(errno));
    fflush(stderr); // Flush to ensure output isn't duplicated
}

/**
 * @brief Generates a random float (as int) between the given min and max values (inclusive).
 *
 * @param min The minimum value.
 * @param max The maximum value.
 * @return A random float value between min and max.
 */
float rand_between(int min, int max) {
    return rand() % (max - min + 1) + min;
}

/**
 * @brief Generates a random 3D point with coordinates within the given bounds.
 *
 * @param x_min Minimum x-coordinate.
 * @param x_max Maximum x-coordinate.
 * @param y_min Minimum y-coordinate.
 * @param y_max Maximum y-coordinate.
 * @param z_min Minimum z-coordinate.
 * @param z_max Maximum z-coordinate.
 * @return A Point3D structure with random coordinates in the specified range.
 */
Point3D random_point(int x_min, int x_max, int y_min, int y_max, int z_min, int z_max) {
    Point3D point;
    point.x = rand_between(x_min, x_max);
    point.y = rand_between(y_min, y_max);
    point.z = rand_between(z_min, z_max);
    return point;
}

/**
 * @brief Generates an array of random 3D points, where each point is near the previous one.
 *
 * The first point is generated within the full bounds; subsequent points are constrained
 * to be adjacent (distance of 1 unit) to the previous point, and within bounds.
 *
 * @param quantity Number of 3D points to generate.
 * @param x_max Maximum x-coordinate (0 is assumed as minimum).
 * @param y_max Maximum y-coordinate (0 is assumed as minimum).
 * @param z_max Maximum z-coordinate (0 is assumed as minimum).
 * @return A dynamically allocated array of Point3D structures, or NULL on failure.
 */
Point3D* random_points(int quantity, int x_max, int y_max, int z_max) {
    if(quantity <= 0) return NULL;

    // Allocate memory to the array
    Point3D* arr = (Point3D*)malloc(sizeof(Point3D) * quantity);
    if (!arr) return NULL;

    // Get the first point
    arr[0] = random_point(0, x_max, 0, y_max, 0, z_max);
    Point3D last = arr[0];

    // Generate the rest of the 3D points
    for(int i = 1; i < quantity; i++){
        int x_min = last.x - 1 > 0 ? last.x - 1 : 0;
        int x_max_bounded = last.x + 1 < x_max ? last.x + 1 : x_max;

        int y_min = last.y - 1 > 0 ? last.y - 1 : 0;
        int y_max_bounded = last.y + 1 < y_max ? last.y + 1 : y_max;

        int z_min = last.z - 1 > 0 ? last.z - 1 : 0;
        int z_max_bounded = last.z + 1 < z_max ? last.z + 1 : z_max;

        arr[i] = random_point(x_min, x_max_bounded, y_min, y_max_bounded, z_min, z_max_bounded);
        last = arr[i];
    }

    return arr;
}

/**
 * @brief Generates a file containing random 3D points.
 *
 * Each line in the file will represent a point formatted as "x;y;z".
 * Points are generated using `random_points()`. If any step fails, returns an error.
 *
 * @param filename The name of the file to create.
 * @param x_max Maximum x-coordinate.
 * @param y_max Maximum y-coordinate.
 * @param z_max Maximum z-coordinate.
 * @return 0 on success, -1 on failure.
 */
int generate_random_file(char* filename, int x_max, int y_max, int z_max) {
    srand((unsigned int)time(NULL) + getpid()); // Seed the random number generator

    // Get the random points
    Point3D* points = random_points(POINT_QUANT, x_max, y_max, z_max);
    if (!points) {
        print_error2("Error: Failed to generate the 3D points");
        return -1;
    }

    // Make the string to add into the file
    char* result = NULL;
    char temp[64];
    for (int i = 0; i < POINT_QUANT; i++) {
        snprintf(temp, sizeof(temp), "%d;%d;%d\n", points[i].x, points[i].y, points[i].z);
        result = append_string(result, temp);
        if (!result) {
            free(points);
            print_error2("Error: String allocation failed");
            return -1;
        }
    }

    // Make the file
    int sucess = write_file(filename, result);

    // Clean the heap
    free(result);
    free(points);
    return sucess;
}

/**
 * @brief Generates multiple files containing random 3D points using child processes.
 *
 * First, the target directory is cleaned. Then, each file is generated in a separate process
 * using `generate_random_file()`. The parent process waits for all children to finish.
 *
 * @param quantity Number of random files to generate.
 * @param x_max Maximum x-coordinate.
 * @param y_max Maximum y-coordinate.
 * @param z_max Maximum z-coordinate.
 * @return 0 if all files are generated successfully, -1 on any failure.
 */
int generate_random_files(int quantity, int x_max, int y_max, int z_max) {

    // Clean the directory
    int success = clean_dir(DIRECTORY_NAME);
    if(success == -1){
        return -1;
    }

    // Make child processes to generate the files
    for(int i = 0; i < quantity; i++){
        pid_t cpid = fork();

        // Check if the fork was successfull
        if(cpid < 0) {
            print_error2("Error: Fork failed");
            success = -1;
            break;
        }

        if(cpid == 0){ // Child process
            char filename[FILE_NAME_LENGTH];
            snprintf(filename, sizeof(filename), "%s%s%d.csv", DIRECTORY_NAME, FILE_NAME_BASE, i);

            int result = generate_random_file(filename, x_max, y_max, z_max);
            exit(result);
        }
    }

    // Parent waits for all children
    for (int i = 0; i < quantity; i++) {
        int status;
        if (wait(&status) == -1) {
            print_error2("Error: Wait failed");
            success = -1;
        } else if (WIFEXITED(status) && WEXITSTATUS(status) != 0) {
            success = -1;  // At least one child failed
        }
    }

    return success;
}
