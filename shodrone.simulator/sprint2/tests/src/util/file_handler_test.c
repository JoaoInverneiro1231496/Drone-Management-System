#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/stat.h>
#include <unistd.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/file_handler.h"


// --- Test helpers ---
void ensure_dir_exists(const char* path) {
    char tmp[4096];
    snprintf(tmp, sizeof(tmp), "mkdir -p %s > /dev/null 2>&1", path);
    system(tmp);
}

int file_exists(const char* path) {
    struct stat st;
    return stat(path, &st) == 0;
}

void cleanup_test_dir() {
    remove_all("test_dir");
}

// --- Individual test functions ---

int test_write_and_read_file() {
    ensure_dir_exists("test_dir");

    const char* filename = "test_dir/test_file.txt";
    write_file(filename, "Hello ");
    write_file(filename, "World!");

    char* content = read_file(filename);
    int success = assert_string_equal("test_write_and_read_file", "Hello World!", content);
    free(content);

    remove_all("test_dir");
    return success;
}

int test_remove_all_file() {
    ensure_dir_exists("test_dir");

    const char* filename = "test_dir/tmp_file.txt";
    write_file(filename, "delete me");

    int removed = remove_all(filename);
    int file_missing = !file_exists(filename);
    int success = (removed == 0) && file_missing;

    int result = assert_int_equal("test_remove_all_file", 1, success);
    remove_all("test_dir");
    return result;
}

int test_remove_all_directory() {
    ensure_dir_exists("test_dir");
    ensure_dir_exists("test_dir/nested_dir");

    const char* file = "test_dir/nested_dir/file.txt";
    write_file(file, "nested content");

    int removed = remove_all("test_dir/nested_dir");
    int dir_missing = !file_exists("test_dir/nested_dir");
    int success = (removed == 0) && dir_missing;

    int result = assert_int_equal("test_remove_all_directory", 1, success);
    remove_all("test_dir");
    return result;
}

int test_clean_dir() {
    ensure_dir_exists("test_dir");
    ensure_dir_exists("test_dir/clean_me");

    const char* file1 = "test_dir/clean_me/a.txt";
    const char* file2 = "test_dir/clean_me/b.txt";
    write_file(file1, "a");
    write_file(file2, "b");

    int cleaned = clean_dir("test_dir/clean_me");
    int file1_removed = !file_exists(file1);
    int file2_removed = !file_exists(file2);
    int dir_still_exists = file_exists("test_dir/clean_me");

    int success = (cleaned == 0) && file1_removed && file2_removed && dir_still_exists;
    int result = assert_int_equal("test_clean_dir", 1, success);

    remove_all("test_dir");
    return result;
}

void file_handler_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for file_handler.c%s\n", BLUE, RESET);
    
    passed += test_write_and_read_file(); total++;
    passed += test_remove_all_file(); total++;
    passed += test_remove_all_directory(); total++;
    passed += test_clean_dir(); total++;

    print_summary(passed, total);
}