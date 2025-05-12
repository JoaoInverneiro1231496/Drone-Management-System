// Header guard to avoid multiple inclusion 
#ifndef REPORT_H
#define REPORT_H

#include "Point3D.h"

/**
 * @brief Represents a single collision event between two drones at a specific timestep and location.
 */
typedef struct {
    int timestep;       /**< The timestep when the collision occurred >*/
    Point3D location;   /**< The 3D location of the collision >*/
    int drone1_id;     /**< Process ID of the first drone >*/
    int drone2_id;     /**< Process ID of the second drone >*/
} CollisionEvent;

/**
 * @brief Holds summary information about the drone simulation.
 */
typedef struct {
    int total_drones;           /**< Total number of drones in the simulation >*/
    int *drones;                /**< Array of drone IDs >*/
    int collision_count;        /**< Number of collisions recorded >*/
    int validation_passed;      /**< 1 if the simulation passed validation, 0 otherwise >*/
    CollisionEvent *collisions; /**< Array of collision events >*/
    int collision_capacity;     /**< Maximum number of collisions the array can hold >*/
} SimulationReport;

/**
 * @brief Initializes a SimulationReport with a given number of drones and their IDs.
 *
 * Allocates memory for drone IDs and collision records.
 *
 * @param report Pointer to the SimulationReport to initialize.
 * @param drone_quantity Number of drones in the simulation.
 * @param collision The collision threshold.
 * @param drones Array of drone IDs.
 */
void init_report(SimulationReport *report, int drone_quantity, int collision, int drones[]);

/**
 * @brief Records a new collision in the simulation report.
 *
 * Marks the report as failed and stores the event details.
 *
 * @param report Pointer to the SimulationReport.
 * @param timestep Timestep when the collision occurred.
 * @param point Location of the collision.
 * @param drone1 ID of the first drone.
 * @param drone2 ID of the second drone.
 */
void add_collision(SimulationReport *report, int timestep, Point3D point, int drone1, int drone2);

/**
 * @brief Frees dynamically allocated memory associated with a SimulationReport.
 *
 * @param report Pointer to the SimulationReport to free.
 */
void free_report(SimulationReport *report);

/**
 * @brief Generates a timestamped report file summarizing the simulation.
 *
 * The report includes drone IDs, validation status, and details of all recorded collisions.
 *
 * @param report Pointer to the SimulationReport to write.
 */
void write_simulation_report(SimulationReport *report);

#endif