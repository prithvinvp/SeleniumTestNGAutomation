package org.SeleniumAutomation.UI.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogUtils {
    /**
     * Gets the logger for the specified class.
     * @param clazz The class for which to get the logger.
     * @return The Logger instance.
     */
    private static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    /**
     * Logs an INFO message.
     * @param clazz The class from which the log is being made.
     * @param message The message to log.
     */
    public static void info(Class<?> clazz, String message) {
        getLogger(clazz).info(message);
    }

    /**
     * Logs a WARN message.
     * @param clazz The class from which the log is being made.
     * @param message The message to log.
     */
    public static void warn(Class<?> clazz, String message) {
        getLogger(clazz).warn(message);
    }

    /**
     * Logs an ERROR message.
     * @param clazz The class from which the log is being made.
     * @param message The message to log.
     * @param t The throwable/exception to log.
     */
    public static void error(Class<?> clazz, String message, Throwable t) {
        getLogger(clazz).error(message, t);
        throw new RuntimeException(t);
    }
}
