#include <stdlib.h>
#include <string.h>
#include <stdio.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/string_handler.h"

#include "../../include/string_handler_test.h"

// --- Helper to free memory from str_split ---
void free_split(char** split, int count) {
    for (int i = 0; i < count; i++) free(split[i]);
    free(split);
}

// --- Individual test functions ---

int test_string_dup() {
    char* result = string_dup("hello");
    int success = assert_string_equal("test_string_dup", "hello", result);
    free(result);
    return success;
}

int test_str_split_count() {
    char input[] = "a,b,c";
    char** result = NULL;
    int count = str_split(input, &result, ",");
    int success = assert_int_equal("test_str_split_count", 3, count);
    free_split(result, count);
    return success;
}

int test_str_split_parts() {
    char input[] = "one,two,three";
    char** result = NULL;
    int count = str_split(input, &result, ",");
    int success = 1;
    success &= (strcmp("one", result[0]) == 0);
    success &= (strcmp("two", result[1]) == 0);
    success &= (strcmp("three", result[2]) == 0);

    assert_int_equal("test_str_split_parts", 1, success);
    free_split(result, count);
    return success;
}

int test_append_string() {
    char* base = string_dup("foo");
    char* result = append_string(base, "bar");
    int success = assert_string_equal("test_append_string", "foobar", result);
    free(result);
    return success;
}

int test_append_string_null_original() {
    char* result = append_string(NULL, "start");
    int success = assert_string_equal("test_append_string_null_original", "start", result);
    free(result);
    return success;
}

int test_append_formatted() {
    char* result = append_formatted(NULL, "value: %d", 123);
    int success = assert_string_equal("test_append_formatted", "value: 123", result);
    free(result);
    return success;
}

int test_append_formatted_with_base() {
    char* base = string_dup("score = ");
    char* result = append_formatted(base, "%.1f", 9.5);
    int success = assert_string_equal("test_append_formatted_with_base", "score = 9.5", result);
    free(result);
    return success;
}

void string_handler_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for string_handler.c%s\n", BLUE, RESET);
    
    passed += test_string_dup(); total++;
    passed += test_str_split_count(); total++;
    passed += test_str_split_parts(); total++;
    passed += test_append_string(); total++;
    passed += test_append_string_null_original(); total++;
    passed += test_append_formatted(); total++;
    passed += test_append_formatted_with_base(); total++;

    print_summary(passed, total);
}