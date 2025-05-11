// Header guard to avoid multiple inclusion 
#ifndef REPORT_H
#define REPORT_H 

/**
 * @brief Orchestrates the full simulation: setup, execution, coordination, and cleanup.
 *
 * Handles script scanning, pipe and process creation, and final report generation.
 *
 * @return 0 on success, -1 on failure.
 */
int start_simulation();

#endif 