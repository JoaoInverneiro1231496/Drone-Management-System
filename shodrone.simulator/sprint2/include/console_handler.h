// Header guard to avoid multiple inclusion 
#ifndef CONSOLE_HANDLER_H
#define CONSOLE_HANDLER_H 

/**
 * @brief Prints an error message with the system error description to stderr.
 *
 * Uses `strerror(errno)` to append a human-readable error message after the provided text.
 *
 * @param msg The custom error message to display.
 */
void print_error(const char *msg);

/**
 * @brief Prints an error message with a specific value and the system error description to stderr.
 *
 * Formats the output as: `msg 'value': <error description>`, making it suitable for file names,
 * function parameters, or other contextual info.
 *
 * @param msg The custom error message to display.
 * @param value The specific value (e.g., filename or parameter) related to the error.
 */
void print_error_value(const char *msg, const char *value);

#endif 