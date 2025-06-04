#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <sys/stat.h>
#include <unistd.h>

#include "../include/test_config.h"

#include "../include/test_helper.h"

// Function to test string equality
int assert_string_equal(const char* test_name, const char* expected, const char* actual) {
    if (strcmp(expected, actual) == 0) {
        printf("%s- %s: PASS%s\n", GREEN, test_name, RESET);
        return 1;
    } else {
        printf("%s- %s: FAIL\n", RED, test_name);
        printf("    Expected: \"%s\"\n", expected ? expected : "NULL");
        printf("    Received: \"%s\"\n%s", actual ? actual : "NULL", RESET);
        return 0;
    }
}

// Function to test integer equality
int assert_int_equal(const char* test_name, int expected, int actual) {
    if (expected != actual) {
        printf("%s- %s: FAIL\n", RED, test_name);
        printf("    Expected: %d\n", expected);
        printf("    Received: %d\n%s", actual, RESET);
        return 0;
    }
    printf("%s- %s: PASS%s\n", GREEN, test_name, RESET);
    return 1;
}

// Generalized assertion function for pointer comparison
int assert_pointer_condition(const char* test_name, const void* actual, int expected) {
    if ((actual != NULL) == expected) {
        printf("%s- %s: PASS%s\n", GREEN, test_name, RESET);
        return 1;
    } else {
        printf("%s- %s: FAIL\n", RED, test_name);
        if (expected) {
            printf("  Expected non-null pointer but got NULL%s\n", RESET);
        } else {
            printf("  Expected NULL pointer but got non-null%s\n", RESET);
        }
        return 0;
    }
}

// Wrapper functions
int assert_not_null(const char* test_name, const void* actual) {
    return assert_pointer_condition(test_name, actual, 1);
}

int assert_null(const char* test_name, const void* actual) {
    return assert_pointer_condition(test_name, actual, 0);
}

// Generalized assertion function
int assert_condition(const char* test_name, int condition, int expected) {
    if (condition == expected) {
        printf("%s- %s: PASS%s\n", GREEN, test_name, RESET);
        return 1;
    } else {
        printf("%s- %s: FAIL\n", RED, test_name);
        printf("  Expected %s but got %s%s\n",
               expected ? "true" : "false",
               condition ? "true" : "false",
               RESET);
        return 0;
    }
}

// Wrapper functions
int assert_true(const char* test_name, int condition) {
    return assert_condition(test_name, condition, 1);
}

int assert_false(const char* test_name, int condition) {
    return assert_condition(test_name, condition, 0);
}

void print_summary(int passed, int total) {
    printf("%sSummary: %d/%d tests passed.%s\n", passed == total ? GREEN : RED
        ,passed, total, RESET);
}

void ensure_dir_exists(const char* path) {
    char tmp[4096];
    snprintf(tmp, sizeof(tmp), "mkdir -p %s > /dev/null 2>&1", path);
    system(tmp);
}

int file_exists(const char* path) {
    struct stat st;
    return stat(path, &st) == 0;
}