package com.hms.util;

import java.util.regex.Pattern;

/**
 * Utility class for validating user inputs.
 *
 * OOP Concepts Demonstrated:
 * - STATIC MEMBERS: All methods are static — no instance needed.
 *   This is a utility class that provides reusable validation logic.
 * - ENCAPSULATION: Validation logic is centralized here, not scattered.
 *
 * @author HMS Team
 */
public class InputValidator {

    // ─── Compiled Regex Patterns (Static Members) ──────────────────────

    /** Pattern for validating email format (basic check). */
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    /** Pattern for validating phone numbers (10 digits, optional + prefix). */
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?[0-9]{10,13}$");

    /** Pattern for validating date format YYYY-MM-DD. */
    private static final Pattern DATE_PATTERN =
            Pattern.compile("^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$");

    /** Pattern for validating time format HH:MM (24-hour). */
    private static final Pattern TIME_PATTERN =
            Pattern.compile("^([01]\\d|2[0-3]):([0-5]\\d)$");

    // ─── Private Constructor (Prevent Instantiation) ───────────────────

    /**
     * Private constructor — this is a utility class and should not be instantiated.
     */
    private InputValidator() {
        // Utility class — no instances allowed
    }

    // ─── Static Validation Methods ─────────────────────────────────────

    /**
     * Validates that a string is not null and not blank.
     *
     * @param value the string to check
     * @return true if the string has content
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validates an email address format.
     *
     * @param email the email string to validate
     * @return true if the email matches basic email format
     */
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates a phone number (10-13 digits, optional + prefix).
     *
     * @param phone the phone string to validate
     * @return true if the phone number is valid
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Validates a date string in YYYY-MM-DD format.
     *
     * @param date the date string to validate
     * @return true if the date format is valid
     */
    public static boolean isValidDate(String date) {
        if (date == null) return false;
        return DATE_PATTERN.matcher(date.trim()).matches();
    }

    /**
     * Validates a time string in HH:MM (24-hour) format.
     *
     * @param time the time string to validate
     * @return true if the time format is valid
     */
    public static boolean isValidTime(String time) {
        if (time == null) return false;
        return TIME_PATTERN.matcher(time.trim()).matches();
    }

    /**
     * Validates that an integer is positive (greater than zero).
     *
     * @param value the integer to check
     * @return true if the value is positive
     */
    public static boolean isPositive(int value) {
        return value > 0;
    }

    /**
     * Validates that a double amount is non-negative.
     *
     * @param amount the amount to check
     * @return true if the amount is >= 0
     */
    public static boolean isValidAmount(double amount) {
        return amount >= 0;
    }

    /**
     * Safely parses a string to an integer, returning -1 on failure.
     *
     * @param input the string to parse
     * @return the parsed integer, or -1 if parsing fails
     */
    public static int parseIntSafe(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;  // Return sentinel value on bad input
        }
    }

    /**
     * Safely parses a string to a double, returning -1.0 on failure.
     *
     * @param input the string to parse
     * @return the parsed double, or -1.0 if parsing fails
     */
    public static double parseDoubleSafe(String input) {
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }
}
