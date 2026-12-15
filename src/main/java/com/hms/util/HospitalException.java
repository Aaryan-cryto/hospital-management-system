package com.hms.util;

/**
 * Custom checked exception for the Hospital Management System.
 *
 * OOP Concepts Demonstrated:
 * - EXCEPTION HANDLING: This is a custom exception that extends Exception,
 *   providing domain-specific error reporting throughout the application.
 * - INHERITANCE: Extends the built-in Exception class.
 *
 * Usage: Thrown by service and DAO layers when business logic errors occur
 * (e.g., patient not found, invalid appointment, duplicate record).
 *
 * @author HMS Team
 */
public class HospitalException extends Exception {

    /**
     * Creates a new HospitalException with a descriptive message.
     *
     * @param message human-readable error description
     */
    public HospitalException(String message) {
        super(message);
    }

    /**
     * Creates a new HospitalException with a message and root cause.
     *
     * @param message human-readable error description
     * @param cause   the underlying exception that triggered this error
     */
    public HospitalException(String message, Throwable cause) {
        super(message, cause);
    }
}
