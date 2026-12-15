package com.hms.ui;

import com.hms.model.Doctor;
import com.hms.service.DoctorService;
import com.hms.util.HospitalException;
import com.hms.util.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * Console UI for Doctor Management operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Dedicated UI class delegating to DoctorService.
 * - EXCEPTION HANDLING: Catches all errors and displays friendly messages.
 *
 * @author HMS Team
 */
public class DoctorMenu {

    private final DoctorService doctorService;
    private final Scanner scanner;

    public DoctorMenu(Scanner scanner) {
        this.doctorService = new DoctorService();
        this.scanner = scanner;
    }

    /** Displays the doctor management sub-menu. */
    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║       DOCTOR MANAGEMENT              ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Add New Doctor                   ║");
            System.out.println("║  2. View All Doctors                 ║");
            System.out.println("║  3. Search by Specialization         ║");
            System.out.println("║  4. Toggle Doctor Availability       ║");
            System.out.println("║  5. Back to Main Menu                ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter choice: ");

            int choice = InputValidator.parseIntSafe(scanner.nextLine());
            switch (choice) {
                case 1 -> addDoctor();
                case 2 -> viewAllDoctors();
                case 3 -> searchBySpecialization();
                case 4 -> toggleAvailability();
                case 5 -> back = true;
                default -> System.out.println("⚠ Invalid choice. Please enter 1-5.");
            }
        }
    }

    /** Collects doctor info and adds them to the system. */
    private void addDoctor() {
        try {
            System.out.println("\n── Add New Doctor ──");
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            if (!InputValidator.isNotEmpty(name)) {
                System.out.println("⚠ Name cannot be empty."); return;
            }

            System.out.print("Age: ");
            int age = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(age)) {
                System.out.println("⚠ Invalid age."); return;
            }

            System.out.print("Phone (10 digits): ");
            String phone = scanner.nextLine().trim();
            if (!InputValidator.isValidPhone(phone)) {
                System.out.println("⚠ Invalid phone number format."); return;
            }

            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            if (!InputValidator.isValidEmail(email)) {
                System.out.println("⚠ Invalid email format."); return;
            }

            System.out.print("Specialization (e.g., Cardiologist): ");
            String specialization = scanner.nextLine().trim();
            if (!InputValidator.isNotEmpty(specialization)) {
                System.out.println("⚠ Specialization cannot be empty."); return;
            }

            // Create Doctor object (available by default)
            Doctor doctor = new Doctor(0, name, age, phone, email, specialization, true);
            int id = doctorService.addDoctor(doctor);
            System.out.println("✅ Doctor added successfully with ID: " + id);

        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Displays all doctors in a formatted list. */
    private void viewAllDoctors() {
        try {
            List<Doctor> doctors = doctorService.getAllDoctors();
            if (doctors.isEmpty()) {
                System.out.println("\nNo doctors registered yet.");
                return;
            }
            System.out.println("\n── All Doctors (" + doctors.size() + ") ──");
            for (Doctor d : doctors) {
                System.out.println("  " + d);
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Searches for doctors by specialization keyword. */
    private void searchBySpecialization() {
        try {
            System.out.print("\nEnter specialization to search: ");
            String spec = scanner.nextLine().trim();
            List<Doctor> results = doctorService.findBySpecialization(spec);
            if (results.isEmpty()) {
                System.out.println("No doctors found matching '" + spec + "'.");
                return;
            }
            System.out.println("\n── Search Results (" + results.size() + ") ──");
            for (Doctor d : results) {
                System.out.println("  " + d);
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Toggles a doctor's availability status. */
    private void toggleAvailability() {
        try {
            System.out.print("\nEnter Doctor ID to toggle availability: ");
            int id = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(id)) {
                System.out.println("⚠ Invalid ID."); return;
            }

            // Show current status
            Doctor before = doctorService.findDoctorById(id);
            System.out.println("Current: " + before);

            // Toggle and show new status
            doctorService.toggleAvailability(id);
            Doctor after = doctorService.findDoctorById(id);
            System.out.println("✅ Updated: " + after);

        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
