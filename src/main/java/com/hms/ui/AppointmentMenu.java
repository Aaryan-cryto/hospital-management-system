package com.hms.ui;

import com.hms.model.Appointment;
import com.hms.service.AppointmentService;
import com.hms.util.HospitalException;
import com.hms.util.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * Console UI for Appointment Management operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Dedicated UI class for appointment workflows.
 * - EXCEPTION HANDLING: All errors are caught and shown as friendly messages.
 *
 * @author HMS Team
 */
public class AppointmentMenu {

    private final AppointmentService appointmentService;
    private final Scanner scanner;

    public AppointmentMenu(Scanner scanner) {
        this.appointmentService = new AppointmentService();
        this.scanner = scanner;
    }

    /** Displays the appointment management sub-menu. */
    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║     APPOINTMENT MANAGEMENT           ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Schedule Appointment             ║");
            System.out.println("║  2. View All Appointments            ║");
            System.out.println("║  3. View Appointments by Patient     ║");
            System.out.println("║  4. Cancel Appointment               ║");
            System.out.println("║  5. Mark as Completed                ║");
            System.out.println("║  6. Back to Main Menu                ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter choice: ");

            int choice = InputValidator.parseIntSafe(scanner.nextLine());
            switch (choice) {
                case 1 -> scheduleAppointment();
                case 2 -> viewAllAppointments();
                case 3 -> viewByPatient();
                case 4 -> cancelAppointment();
                case 5 -> markCompleted();
                case 6 -> back = true;
                default -> System.out.println("⚠ Invalid choice. Please enter 1-6.");
            }
        }
    }

    /** Collects info and schedules a new appointment. */
    private void scheduleAppointment() {
        try {
            System.out.println("\n── Schedule New Appointment ──");

            System.out.print("Patient ID: ");
            int patientId = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(patientId)) {
                System.out.println("⚠ Invalid Patient ID."); return;
            }

            System.out.print("Doctor ID: ");
            int doctorId = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(doctorId)) {
                System.out.println("⚠ Invalid Doctor ID."); return;
            }

            System.out.print("Date (YYYY-MM-DD): ");
            String date = scanner.nextLine().trim();
            if (!InputValidator.isValidDate(date)) {
                System.out.println("⚠ Invalid date format. Use YYYY-MM-DD."); return;
            }

            System.out.print("Time Slot (HH:MM, 24hr): ");
            String time = scanner.nextLine().trim();
            if (!InputValidator.isValidTime(time)) {
                System.out.println("⚠ Invalid time format. Use HH:MM (24-hour)."); return;
            }

            int id = appointmentService.scheduleAppointment(patientId, doctorId, date, time);
            System.out.println("✅ Appointment scheduled successfully! ID: " + id);

        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Displays all appointments. */
    private void viewAllAppointments() {
        try {
            List<Appointment> appointments = appointmentService.getAllAppointments();
            if (appointments.isEmpty()) {
                System.out.println("\nNo appointments found.");
                return;
            }
            System.out.println("\n── All Appointments (" + appointments.size() + ") ──");
            for (Appointment a : appointments) {
                System.out.println("  " + a);
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Views appointments for a specific patient. */
    private void viewByPatient() {
        try {
            System.out.print("\nEnter Patient ID: ");
            int patientId = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(patientId)) {
                System.out.println("⚠ Invalid ID."); return;
            }

            List<Appointment> appointments = appointmentService.getAppointmentsByPatient(patientId);
            if (appointments.isEmpty()) {
                System.out.println("No appointments found for Patient #" + patientId + ".");
                return;
            }
            System.out.println("\n── Appointments for Patient #" + patientId + " ──");
            for (Appointment a : appointments) {
                System.out.println("  " + a);
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Cancels a scheduled appointment. */
    private void cancelAppointment() {
        try {
            System.out.print("\nEnter Appointment ID to cancel: ");
            int id = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(id)) {
                System.out.println("⚠ Invalid ID."); return;
            }
            appointmentService.cancelAppointment(id);
            System.out.println("✅ Appointment #" + id + " has been cancelled.");
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Marks an appointment as completed. */
    private void markCompleted() {
        try {
            System.out.print("\nEnter Appointment ID to mark as completed: ");
            int id = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(id)) {
                System.out.println("⚠ Invalid ID."); return;
            }
            appointmentService.completeAppointment(id);
            System.out.println("✅ Appointment #" + id + " has been marked as COMPLETED.");
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
