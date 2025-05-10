#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <errno.h>

#include "../../include/console_handler.h"

/**
 * @brief Prints an error message with the system error description to stderr.
 *
 * Uses `strerror(errno)` to append a human-readable error message after the provided text.
 *
 * @param msg The custom error message to display.
 */
void print_error(const char *msg) {
    fprintf(stderr, "%s: %s\n", msg, strerror(errno));
    fflush(stderr); // Flush to ensure output isn't duplicated
}

/**
 * @brief Prints an error message with a specific value and the system error description to stderr.
 *
 * Formats the output as: `msg 'value': <error description>`, making it suitable for file names,
 * function parameters, or other contextual info.
 *
 * @param msg The custom error message to display.
 * @param value The specific value (e.g., filename or parameter) related to the error.
 */
void print_error_value(const char *msg, const char *value) {
    fprintf(stderr, "%s '%s': %s\n", msg, value, strerror(errno));
    fflush(stderr); // Flush to ensure output isn't duplicated
}