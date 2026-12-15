package com.hms.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class for date formatting and parsing operations.
 *
 * OOP Concepts Demonstrated:
 * - STATIC MEMBERS: All methods and formatters are static.
 *   Provides reusable date utilities without needing an instance.
 *
 * @author HMS Team
 */
public class DateUtils {

    // ─── Static Date Formatters ────────────────────────────────────────

    /** Standard date format used throughout the application: YYYY-MM-DD */
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /** Date-time format for timestamps: YYYY-MM-DD HH:mm:ss */
    private static final DateTimeFormatter DATETIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // ─── Private Constructor ───────────────────────────────────────────

    /**
     * Private constructor — utility class should not be instantiated.
     */
    private DateUtils() {
    }

    // ─── Static Methods ────────────────────────────────────────────────

    /**
     * Returns today's date as a formatted string (YYYY-MM-DD).
     *
     * @return today's date string
     */
    public static String getTodayDate() {
        return LocalDate.now().format(DATE_FORMAT);
    }

    /**
     * Returns the current date and time as a formatted string.
     *
     * @return current datetime string (YYYY-MM-DD HH:mm:ss)
     */
    public static String getCurrentDateTime() {
        return LocalDateTime.now().format(DATETIME_FORMAT);
    }

    /**
     * Formats a LocalDate to the standard string format.
     *
     * @param date the date to format
     * @return formatted date string, or empty string if null
     */
    public static String formatDate(LocalDate date) {
        if (date == null) return "";
        return date.format(DATE_FORMAT);
    }

    /**
     * Parses a date string (YYYY-MM-DD) into a LocalDate.
     *
     * @param dateString the date string to parse
     * @return parsed LocalDate
     * @throws HospitalException if the date string is in an invalid format
     */
    public static LocalDate parseDate(String dateString) throws HospitalException {
        try {
            return LocalDate.parse(dateString.trim(), DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new HospitalException("Invalid date format. Expected YYYY-MM-DD, got: " + dateString);
        }
    }

    /**
     * Checks if a given date string represents a date in the future.
     *
     * @param dateString the date string to check (YYYY-MM-DD)
     * @return true if the date is today or in the future
     * @throws HospitalException if the date format is invalid
     */
    public static boolean isFutureOrToday(String dateString) throws HospitalException {
        LocalDate date = parseDate(dateString);
        return !date.isBefore(LocalDate.now());
    }
}
