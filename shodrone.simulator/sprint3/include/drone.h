// Header guard to avoid multiple inclusion 
#ifndef DRONE_H
#define DRONE_H 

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
int drone_process(char* filename, int pipe);

#endif