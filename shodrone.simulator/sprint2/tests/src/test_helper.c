#include <stdio.h>
#include <string.h>
#include <stdlib.h>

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

void print_summary(int passed, int total) {
    printf("%sSummary: %d/%d tests passed.%s\n", passed == total ? GREEN : RED
        ,passed, total, RESET);
}