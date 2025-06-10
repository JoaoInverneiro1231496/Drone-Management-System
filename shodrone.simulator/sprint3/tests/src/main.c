#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#include "../include/string_handler_test.h"
#include "../include/file_handler_test.h"
#include "../include/random_test.h"
#include "../include/report_test.h"
#include "../include/Point3D_test.h"
#include "../include/HashMap_test.h"
#include "../include/LinkedList_test.h"
#include "../include/Barrier_test.h"
#include "../include/SharedData_test.h"

int main(int argc, char *argv[]) {
    int run_util = 0, run_file = 0, run_data = 0;
    int run_all = 1;

    if (argc > 1) {
        run_all = 0;
        for (int i = 1; i < argc; ++i) {
            if (strcmp(argv[i], "-util") == 0) {
                run_util = 1;
            } else if (strcmp(argv[i], "-file") == 0) {
                run_file = 1;
            } else if (strcmp(argv[i], "-data") == 0) {
                run_data = 1;
            } else {
                printf("Unknown option: %s\n", argv[i]);
                return 1;
            }
        }
    }

    // Util
    if (run_all || run_util) {
        string_handler_tester();
        file_handler_tester();
    }

    // File generation
    if (run_all || run_file) {
        random_tester();
        report_tester();
    }

    // Data structure
    if (run_all || run_data) {
        point_tester();
        hashmap_tester();
        linkedlist_tester();
        barrier_tester();
        shared_data_tester();
    }
}