package com.hms.ui;

import com.hms.model.Patient;
import com.hms.service.PatientService;
import com.hms.util.HospitalException;
import com.hms.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Console UI for Patient Management operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Dedicated UI class delegating to PatientService.
 * - EXCEPTION HANDLING: Catches all errors and displays friendly messages.
 *
 * @author HMS Team
 */
public class PatientMenu {

    private final PatientService patientService;
    private final Scanner scanner;

    public PatientMenu(Scanner scanner) {
        this.patientService = new PatientService();
        this.scanner = scanner;
    }

    /** Displays the patient management sub-menu and handles user choices. */
    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║       PATIENT MANAGEMENT             ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Register New Patient             ║");
            System.out.println("║  2. View All Patients                ║");
            System.out.println("║  3. Search Patient by ID             ║");
            System.out.println("║  4. Update Patient Info              ║");
            System.out.println("║  5. Delete Patient                   ║");
            System.out.println("║  6. Back to Main Menu                ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter choice: ");

            int choice = InputValidator.parseIntSafe(scanner.nextLine());
            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> viewAllPatients();
                case 3 -> searchPatientById();
                case 4 -> updatePatient();
                case 5 -> deletePatient();
                case 6 -> back = true;
                default -> System.out.println("⚠ Invalid choice. Please enter 1-6.");
            }
        }
    }

    /** Collects patient info from user and registers them. */
    private void registerPatient() {
        try {
            System.out.println("\n── Register New Patient ──");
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

            System.out.print("Blood Group (e.g., O+, A-, B+): ");
            String bloodGroup = scanner.nextLine().trim();

            System.out.print("Medical History (comma-separated, or 'none'): ");
            String historyInput = scanner.nextLine().trim();
            List<String> history = new ArrayList<>();
            if (!historyInput.equalsIgnoreCase("none") && !historyInput.isEmpty()) {
                for (String entry : historyInput.split(",")) {
                    history.add(entry.trim());
                }
            }

            // Create Patient object and register
            Patient patient = new Patient(0, name, age, phone, email, bloodGroup, history);
            int id = patientService.addPatient(patient);
            System.out.println("✅ Patient registered successfully with ID: " + id);

        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Displays all patients in a formatted list. */
    private void viewAllPatients() {
        try {
            List<Patient> patients = patientService.getAllPatients();
            if (patients.isEmpty()) {
                System.out.println("\nNo patients registered yet.");
                return;
            }
            System.out.println("\n── All Patients (" + patients.size() + ") ──");
            for (Patient p : patients) {
                System.out.println("  " + p);
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Prompts for an ID and displays the matching patient. */
    private void searchPatientById() {
        try {
            System.out.print("\nEnter Patient ID: ");
            int id = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(id)) {
                System.out.println("⚠ Invalid ID."); return;
            }
            Patient patient = patientService.findPatientById(id);
            System.out.println("\n  " + patient);
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Updates an existing patient's information. */
    private void updatePatient() {
        try {
            System.out.print("\nEnter Patient ID to update: ");
            int id = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(id)) {
                System.out.println("⚠ Invalid ID."); return;
            }

            Patient patient = patientService.findPatientById(id);
            System.out.println("Current info: " + patient);
            System.out.println("(Press Enter to keep current value)");

            System.out.print("New Name [" + patient.getName() + "]: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) patient.setName(name);

            System.out.print("New Age [" + patient.getAge() + "]: ");
            String ageStr = scanner.nextLine().trim();
            if (!ageStr.isEmpty()) {
                int age = InputValidator.parseIntSafe(ageStr);
                if (InputValidator.isPositive(age)) patient.setAge(age);
            }

            System.out.print("New Phone [" + patient.getPhone() + "]: ");
            String phone = scanner.nextLine().trim();
            if (!phone.isEmpty() && InputValidator.isValidPhone(phone)) patient.setPhone(phone);

            System.out.print("New Email [" + patient.getEmail() + "]: ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty() && InputValidator.isValidEmail(email)) patient.setEmail(email);

            System.out.print("New Blood Group [" + patient.getBloodGroup() + "]: ");
            String bg = scanner.nextLine().trim();
            if (!bg.isEmpty()) patient.setBloodGroup(bg);

            patientService.updatePatient(patient);
            System.out.println("✅ Patient updated successfully.");

        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Deletes a patient after confirmation. */
    private void deletePatient() {
        try {
            System.out.print("\nEnter Patient ID to delete: ");
            int id = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(id)) {
                System.out.println("⚠ Invalid ID."); return;
            }

            Patient patient = patientService.findPatientById(id);
            System.out.println("About to delete: " + patient);
            System.out.print("Are you sure? (yes/no): ");
            String confirm = scanner.nextLine().trim();

            if (confirm.equalsIgnoreCase("yes")) {
                patientService.removePatient(id);
                System.out.println("✅ Patient deleted successfully.");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
