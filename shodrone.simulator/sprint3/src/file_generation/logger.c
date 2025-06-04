#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <string.h>

#include "../../include/config.h"
#include "../../include/file_handler.h"

#include "../../include/logger.h"

/**
 * @brief Static buffer holding the name of the log file.
 *
 * The filename is generated once during the first call to log_message().
 */
static char log_filename[64] = {0};

/**
 * @brief Initializes the log file with a timestamped filename.
 *
 * The log file is created in the directory defined by LOG_DIRECTORY,
 * using the current date and time for uniqueness. This function does nothing
 * if the log file has already been initialized.
 */
void init_log_file() {
    if (log_filename[0] != '\0') return; // Already initialized

    time_t now = time(NULL);
    struct tm *t = localtime(&now);

    char timestamp[32];
    strftime(timestamp, sizeof(timestamp), "%Y%m%d_%H%M%S", t);

    snprintf(log_filename, sizeof(log_filename), "%s/log_%s.txt", LOG_DIRECTORY, timestamp);

    create_dir(LOG_DIRECTORY);
}

/**
 * @brief Logs a message with a specific severity level to the log file.
 *
 * Automatically initializes the log file if not already done. Each log entry
 * includes a timestamp, severity level, and the message content.
 *
 * @param message The message to log.
 * @param level The severity level of the message (e.g., LOG_INFO, LOG_ERROR).
 */
void log_message(const char *message, int level) {
    init_log_file();

    // Get the log level
    const char *level_str;
    switch (level) {
        case LOG_WARNING: level_str = "WARNING"; break;
        case LOG_ERROR:   level_str = "ERROR";   break;
        case LOG_INFO:    level_str = "INFO";    break;
        default:          level_str = "UNKNOWN";
    }

    time_t now = time(NULL);
    struct tm *t = localtime(&now);

    char timebuf[32];
    strftime(timebuf, sizeof(timebuf), "%Y-%m-%d %H:%M:%S", t);

    char log_entry[512];
    snprintf(log_entry, sizeof(log_entry), "[%s] [%s] %s\n", timebuf, level_str, message);

    write_file(log_filename, log_entry);
}