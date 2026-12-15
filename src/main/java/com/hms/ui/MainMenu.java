package com.hms.ui;

import com.hms.util.InputValidator;

import java.util.Scanner;

/**
 * Main Menu — the entry point for the console-based Hospital Management System.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Orchestrates all sub-menu classes.
 * - ENCAPSULATION: Menu logic is encapsulated; sub-menus handle their own flows.
 *
 * @author HMS Team
 */
public class MainMenu {

    // ─── Sub-menu instances ────────────────────────────────────────────
    private final PatientMenu patientMenu;
    private final DoctorMenu doctorMenu;
    private final AppointmentMenu appointmentMenu;
    private final BillingMenu billingMenu;
    private final Scanner scanner;

    /**
     * Constructor — initializes all sub-menus with a shared Scanner.
     *
     * @param scanner the shared Scanner for reading console input
     */
    public MainMenu(Scanner scanner) {
        this.scanner = scanner;
        this.patientMenu = new PatientMenu(scanner);
        this.doctorMenu = new DoctorMenu(scanner);
        this.appointmentMenu = new AppointmentMenu(scanner);
        this.billingMenu = new BillingMenu(scanner);
    }

    /**
     * Displays the main menu and loops until the user chooses to exit.
     */
    public void show() {
        boolean running = true;

        while (running) {
            // Display the main menu header
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║   🏥  HOSPITAL MANAGEMENT SYSTEM  🏥        ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║   1. 👤 Patient Management                  ║");
            System.out.println("║   2. 🩺 Doctor Management                   ║");
            System.out.println("║   3. 📅 Appointment Management              ║");
            System.out.println("║   4. 💰 Billing Management                  ║");
            System.out.println("║   5. 🚪 Exit                                ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.print("Enter your choice: ");

            // Read and parse user choice safely
            int choice = InputValidator.parseIntSafe(scanner.nextLine());

            // Delegate to the appropriate sub-menu
            switch (choice) {
                case 1 -> patientMenu.show();
                case 2 -> doctorMenu.show();
                case 3 -> appointmentMenu.show();
                case 4 -> billingMenu.show();
                case 5 -> {
                    running = false;
                    System.out.println("\n👋 Thank you for using Hospital Management System!");
                    System.out.println("   Goodbye!\n");
                }
                default -> System.out.println("⚠ Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}
