#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <string.h>

#include "../../include/config.h"
#include "../../include/file_handler.h"
#include "../../include/string_handler.h"
#include "../../include/console_handler.h"

#include "../../include/report.h"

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
void init_report(SimulationReport *report, int drone_quantity, int collision, int drones[]) {
    report->total_drones = drone_quantity;
    report->collision_count = 0;
    report->validation_passed = 1; // True by default; set false on failure
    report->collision_capacity = collision;

    // Allocate memory for collisions
    report->collisions = malloc(sizeof(CollisionEvent) * report->collision_capacity);
    if(!report->collisions) {
        print_error("Error: Failed to allocate memory for collision events");
        exit(EXIT_FAILURE);
    }

    // Allocate and copy drone IDs
    report->drones = malloc(sizeof(int) * report->total_drones);
    if (!report->drones) {
        print_error("Error: Failed to allocate memory for drone list");
        free(report->collisions); // Cleanup before exiting
        exit(EXIT_FAILURE);
    }
    for(int i = 0; i < report->total_drones; i++)
        report->drones[i] = drones[i];
}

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
void add_collision(SimulationReport *report, int timestep, Point3D point, int drone1, int drone2) {
    report->collisions[report->collision_count++] = (CollisionEvent){
        .timestep = timestep,
        .location = point,
        .drone1_id = drone1,
        .drone2_id = drone2
    };

    report->validation_passed = 0; // Mark as failed upon collision
}

/**
 * @brief Frees dynamically allocated memory associated with a SimulationReport.
 *
 * @param report Pointer to the SimulationReport to free.
 */
void free_report(SimulationReport *report) {
    free(report->drones);
    free(report->collisions);
}

/**
 * @brief Checks if a specific drone was involved in any recorded collisions.
 *
 *
 * @param drone The drone ID to check.
 * @param collisions Pointer to an array of CollisionEvent structures.
 * @param collition_count Number of elements in the collisions array.
 * @return 1 if the drone was involved in any collision, 0 otherwise.
 */
int has_collided(int drone, CollisionEvent *collisions, int collition_count) {
    for(int i = 0; i < collition_count; i++)
        if(collisions[i].drone1_id == drone || collisions[i].drone2_id == drone )
            return 1;

    return 0;
}

/**
 * @brief Generates a timestamped report file summarizing the simulation.
 *
 * The report includes drone IDs, validation status, and details of all recorded collisions.
 *
 * @param report Pointer to the SimulationReport to write.
 */
void write_simulation_report(SimulationReport *report) {

    // Make the name for the file
    char report_filename[64] = {0};
    char timestamp[32];
    time_t now = time(NULL);
    struct tm *t = localtime(&now);
    strftime(timestamp, sizeof(timestamp), "%Y%m%d_%H%M%S", t);
    snprintf(report_filename, sizeof(report_filename), "%s/report_%s.txt", REPORT_DIRECTORY, timestamp);

    // Make the report text
    char* result = NULL;
    result = append_string(result, "------------------------------------------------------------\n");
    result = append_string(result, "                 DRONE SIMULATION REPORT\n");

    strftime(timestamp, sizeof(timestamp), "%d %b %Y", t);
    result = append_formatted(result, "                   Date: %s\n", timestamp);
    strftime(timestamp, sizeof(timestamp), "%H:%M", t);
    result = append_formatted(result, "                   Time: %s\n", timestamp);
    result = append_string(result, "------------------------------------------------------------\n");

    result = append_string(result, "SUMMARY\n");
    result = append_string(result, "------------------------------------------------------------\n");
    result = append_formatted(result, "Total Drones Simulated : %d\n", report->total_drones);
    result = append_formatted(result, "Validation Status      : %s\n", report->validation_passed ? "PASSED" : "FAILED");
    result = append_formatted(result, "Total Collisions       : %d\n\n", report->collision_count);

    result = append_string(result, "DRONE STATUS OVERVIEW\n");
    result = append_string(result, "------------------------------------------------------------\n");
    result = append_string(result, " Drone ID   |    PID    |    Status\n");
    result = append_string(result, "------------|-----------|-------------\n");

    for(int i = 0; i < report->total_drones; i++){
        result = append_formatted(result, "   %3d#     |   %d    |  %s\n", i + 1, report->drones[i],
        has_collided(report->drones[i], report->collisions, report->collision_count) ? "Collided" : "OK");
    }


    // Add collision details
    if(report->collision_count > 0){
        result = append_string(result, "\nCOLLISION LOG\n");
        result = append_string(result, "------------------------------------------------------------\n");
        result = append_string(result, " Timestep | Location       | Drones Involved (PIDs)\n");
        result = append_string(result, "----------|----------------|-------------------------\n");

        for(int i = 0; i < report->collision_count; ++i){
            CollisionEvent event = report->collisions[i];

            char* coords = NULL;
            coords = append_formatted(coords, "(%d, %d, %d)", 
                event.location.x, event.location.y, event.location.z);

            result = append_formatted(result, "  %4d    | %-14s | %d and %d\n", 
                event.timestep, coords, event.drone1_id, event.drone2_id);

            free(coords);
        }
    }

    // Make the file
    if(create_dir(REPORT_DIRECTORY) == -1 || write_file(report_filename, result) == -1)
        print_error("Error: Failed to generate the simulation report file");

    free(result);
}