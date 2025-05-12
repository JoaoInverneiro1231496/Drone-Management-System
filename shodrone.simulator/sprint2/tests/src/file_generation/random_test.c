#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/stat.h>
#include <unistd.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/file_handler.h"
#include "../../../include/random.h"

#include "../../include/random_test.h"

int test_rand_between_range() {
    int min = 5, max = 15;
    int result = rand_between(min, max);
    int in_range = result >= min && result <= max;
    return assert_int_equal("test_rand_between_range", 1, in_range);
}

int test_random_point_within_bounds() {
    int x1 = 0, x2 = 10, y1 = 0, y2 = 20, z1 = 0, z2 = 30;
    Point3D p = random_point(x1, x2, y1, y2, z1, z2);
    int in_bounds =
        p.x >= x1 && p.x <= x2 &&
        p.y >= y1 && p.y <= y2 &&
        p.z >= z1 && p.z <= z2;
    return assert_int_equal("test_random_point_within_bounds", 1, in_bounds);
}

int test_random_points_path_connected() {
    int point_quantity = 10;
    int max = 5;
    Point3D* pts = random_points(point_quantity, max, max, max);
    if (!pts) return assert_not_null("test_random_points_path_connected", NULL);

    int valid = 1;
    for (int i = 1; i < point_quantity; i++) {
        int dx = abs(pts[i].x - pts[i - 1].x);
        int dy = abs(pts[i].y - pts[i - 1].y);
        int dz = abs(pts[i].z - pts[i - 1].z);
        if (dx > 1 || dy > 1 || dz > 1) {
            valid = 0;
            break;
        }
    }

    free(pts);
    return assert_int_equal("test_random_points_path_connected", 1, valid);
}

int test_generate_random_file_output() {
    ensure_dir_exists("test_dir");
    char* filename = "test_dir/tmp_file.txt";

    int result = generate_random_file(filename, 10, 10, 10);
    int file_created = file_exists(filename);
    int success = file_created && (!result);
    
    remove_all("test_dir");
    return assert_int_equal("test_generate_random_file_output", 1, success);
}

int test_generate_random_files_multiple() {
    ensure_dir_exists(DIRECTORY_NAME);
    int file_quant = 3;

    int result = generate_random_files(file_quant, 10, 10, 10);
    if(result == -1) assert_int_equal("test_generate_random_files_multiple", 0, result);

    char buffer[128];
    int count = 0;
    for(int i = 0; i < file_quant; i++){
        snprintf(buffer, sizeof(buffer), "%s/%s%d.csv", DIRECTORY_NAME, FILE_NAME_BASE, i);
        if(file_exists(buffer)) count++;
    }

    remove_all(DIRECTORY_NAME);
    return assert_int_equal("generated_file_count", file_quant, count);
}

void random_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for random.c%s\n", BLUE, RESET);
    
    passed += test_rand_between_range(); total++;
    passed += test_random_point_within_bounds(); total++;
    passed += test_random_points_path_connected(); total++;
    passed += test_generate_random_file_output(); total++;
    passed += test_generate_random_files_multiple(); total++;

    print_summary(passed, total);
}