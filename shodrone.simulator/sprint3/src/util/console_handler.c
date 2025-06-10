#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <errno.h>

#include "../../include/console_handler.h"

/**
 * @brief Prints an error message to stderr.
 *
 * @param msg The custom error message to display.
 */
void print_error(const char *msg) {
    char buffer[256];
    int len = snprintf(buffer, sizeof(buffer), "%s\n", msg);
    size_t size_to_write = (len >= 0 && (size_t)len < sizeof(buffer)) ? (size_t)len : sizeof(buffer) - 1;
    write(STDERR_FILENO, buffer, size_to_write);
}

/**
 * @brief Prints an error message with a specific value to stderr.
 *
 * Formats the output as: `msg 'value', making it suitable for file names,
 * function parameters, or other contextual info.
 *
 * @param msg The custom error message to display.
 * @param value The specific value (e.g., filename or parameter) related to the error.
 */

void print_error_value(const char *msg, const char *value) {
    char buffer[256];
    int len = snprintf(buffer, sizeof(buffer), "%s '%s'\n", msg, value);
    size_t size_to_write = (len >= 0 && (size_t)len < sizeof(buffer)) ? (size_t)len : sizeof(buffer) - 1;
    write(STDERR_FILENO, buffer, size_to_write);
}