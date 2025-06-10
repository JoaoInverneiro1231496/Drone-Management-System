#include <stdio.h>
#include <stdlib.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/HashMap.h"

#include "../../include/HashMap_test.h"

int test_add_and_get() {
    HashMap map;
    init_map(&map, 10);

    Point3D key = {1, 2, 3};
    int value = 42;
    add(&map, key, value);

    int out;
    int found = get(&map, key, &out);

    int passed = found && (out == value);
    free_map(&map);
    return assert_true("test_add_and_get", passed);
}

int test_duplicate_key_addition() {
    HashMap map;
    init_map(&map, 5);

    Point3D key = {5, 5, 5};
    int result1 = add(&map, key, 10);
    int result2 = add(&map, key, 20);

    int out;
    get(&map, key, &out);

    int passed = result1 && !result2 && (out == 10);
    free_map(&map);
    return assert_true("test_duplicate_key_addition", passed);
}

int test_key_removal() {
    HashMap map;
    init_map(&map, 8);

    Point3D key = {9, 9, 9};
    add(&map, key, 100);

    int removed = remove_key(&map, key);
    int exists_after = contains(&map, key);

    int passed = removed && !exists_after;
    free_map(&map);
    return assert_true("test_key_removal", passed);
}

int test_probe_wraparound() {
    HashMap map;
    init_map(&map, 3); // Small to ensure wraparound

    Point3D a = {1, 0, 0};
    Point3D b = {1, 0, 1};
    Point3D c = {1, 0, 2};

    add(&map, a, 1);
    add(&map, b, 2);
    add(&map, c, 3);

    int out;
    int found = get(&map, c, &out);

    int passed = found && (out == 3);
    free_map(&map);
    return assert_true("test_probe_wraparound", passed);
}

void hashmap_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for HashMap%s\n", BLUE, RESET);

    passed += test_add_and_get(); total++;
    passed += test_duplicate_key_addition(); total++;
    passed += test_key_removal(); total++;
    passed += test_probe_wraparound(); total++;

    print_summary(passed, total);
}