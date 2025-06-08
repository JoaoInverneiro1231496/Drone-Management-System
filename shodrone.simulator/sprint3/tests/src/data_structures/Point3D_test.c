#include <stdio.h>
#include <stdlib.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/Point3D.h"

#include "../../include/Point3D_test.h"

int test_points_equal_identical() {
    Point3D a = {1, 2, 3};
    Point3D b = {1, 2, 3};

    int result = points_equal(a, b);
    return assert_true("test_points_equal_identical", result);
}

int test_points_equal_different() {
    Point3D a = {1, 2, 3};
    Point3D b = {3, 2, 1};

    int result = points_equal(a, b);
    return assert_false("test_points_equal_different", result);
}

void point_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for Point3D utilities%s\n", BLUE, RESET);

    passed += test_points_equal_identical(); total++;
    passed += test_points_equal_different(); total++;

    print_summary(passed, total);
}