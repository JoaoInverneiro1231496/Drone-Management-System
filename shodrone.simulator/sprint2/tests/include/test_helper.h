#ifndef TEST_HELPER_H
#define TEST_HELPER_H

int assert_string_equal(const char* test_name, const char* expected, const char* actual);

int assert_int_equal(const char* test_name, int expected, int actual);

int assert_not_null(const char *test_name, const void *actual);

int assert_null(const char* test_name, const void* actual);

int assert_true(const char* test_name, int condition);

int assert_false(const char* test_name, int condition);

void print_summary(int passed, int total);

void ensure_dir_exists(const char* path);

int file_exists(const char* path);

#endif