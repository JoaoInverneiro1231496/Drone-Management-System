// Header guard to avoid multiple inclusion 
#ifndef COORDINATOR_H
#define COORDINATOR_H 

/**
 * @brief Entry point to launch the drone simulation.
 *
 * Initializes synchronization primitives, launches both the collision detection and
 * report threads, and waits for them to complete. Ensures proper cleanup afterward.
 *
 * @param collision Maximum allowed number of collisions before aborting the simulation.
 * @return 0 if the simulation completes successfully, -1 if it fails to start.
 */
int start_simulation(int collision_threshold);

#endif 