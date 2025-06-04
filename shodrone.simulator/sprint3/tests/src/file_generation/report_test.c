#define _DEFAULT_SOURCE
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/stat.h>
#include <unistd.h>
#include <dirent.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/file_handler.h"
#include "../../../include/report.h"

#include "../../include/report_test.h"

// --- Test helper ---

int directory_contains(const char* dir_path, const char* prefix) {
    DIR* dir = opendir(dir_path);
    if (!dir) return 0;

    struct dirent* entry;
    while ((entry = readdir(dir)) != NULL) {
        if (entry->d_type == DT_REG || entry->d_type == DT_UNKNOWN) {
            if (strncmp(entry->d_name, prefix, strlen(prefix)) == 0) {
                closedir(dir);
                return 1;
            }
        }
    }

    closedir(dir);
    return 0;
}

// --- Individual test functions ---

int test_report_initialization() {
    int drones[3] = {101, 102, 103};
    SimulationReport report;

    init_report(&report, 3, 10, drones);

    int initialized =
        report.total_drones == 3 &&
        report.drones != NULL &&
        report.collisions != NULL &&
        report.collision_count == 0 &&
        report.validation_passed == 1 &&
        report.collision_capacity == 10;

    free_report(&report);
    return assert_true("test_report_initialization", initialized);
}

int test_add_collision_effect() {
    int drones[2] = {201, 202};
    SimulationReport report;

    init_report(&report, 2, 10, drones);

    Point3D loc = {5, 5, 5};
    add_collision(&report, 1, loc, 201, 202);

    int valid =
        report.collision_count == 1 &&
        report.validation_passed == 0 &&
        report.collisions[0].drone1_id == 201 &&
        report.collisions[0].drone2_id == 202 &&
        report.collisions[0].location.x == 5;

    free_report(&report);
    return assert_true("test_add_collision_effect", valid);
}

int test_write_simulation_report_file_creation() {
    ensure_dir_exists(REPORT_DIRECTORY);

    int drones[2] = {501, 502};
    SimulationReport report;
    init_report(&report, 2, 10, drones);

    Point3D pt = {0, 0, 0};
    add_collision(&report, 3, pt, 501, 502);

    write_simulation_report(&report);

    // Check if a file exists in the directory
    int file_found = directory_contains(REPORT_DIRECTORY, "report_"); // partial name check

    free_report(&report);
    remove_all(REPORT_DIRECTORY);
    return assert_true("test_write_simulation_report_file_creation", file_found);
}

void report_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for report.c%s\n", BLUE, RESET);

    passed += test_report_initialization(); total++;
    passed += test_add_collision_effect(); total++;
    passed += test_write_simulation_report_file_creation(); total++;

    print_summary(passed, total);
}