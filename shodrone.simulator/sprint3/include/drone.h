// Header guard to avoid multiple inclusion 
#ifndef DRONE_H
#define DRONE_H 

#include "SharedData.h"
#include "Barrier.h"

/**
 * @brief Executes the drone's movement logic based on a script file.
 *
 * Reads coordinate data from a script file, writes each `Point3D` to a shared memory slot.
 *
 * @param filename The name of the file containing the drone path.
 * @param slot Pointer to the shared memory slot assigned to this drone.
 * @param barrier Pointer to a reusable Barrier structure used to synchronize with other drones.
 * @return 1 on success, 0 on failure.
 */
int drone_process(char* filename, DroneSlot* slot, Barrier* barrier);

#endif