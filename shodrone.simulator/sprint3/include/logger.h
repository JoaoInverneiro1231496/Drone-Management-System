// Header guard to avoid multiple inclusion 
#ifndef LOG_H
#define LOG_H

/**
 * @brief Enum representing the severity level of a log message.
 */
typedef enum {
    LOG_UNKNOWN,  /**< Unknown log level >*/
    LOG_WARNING,  /**< Warning message >*/
    LOG_ERROR,    /**< Error message >*/
    LOG_INFO      /**< Info message >*/
} LogLevel;

/**
 * @brief Logs a message with a specific severity level to the log file.
 *
 * Automatically initializes the log file if not already done. Each log entry
 * includes a timestamp, severity level, and the message content.
 *
 * @param message The message to log.
 * @param level The severity level of the message (e.g., LOG_INFO, LOG_ERROR).
 */
void log_message(const char *message, int level);

#endif