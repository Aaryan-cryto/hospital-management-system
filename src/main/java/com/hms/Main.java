package com.hms;

import com.hms.dao.DatabaseConnection;
import com.hms.ui.MainMenu;

import java.io.File;
import java.util.Scanner;

/**
 * Application entry point for the Hospital Management System.
 *
 * This class bootstraps the application by:
 * 1. Ensuring the data directory exists (for SQLite DB file)
 * 2. Initializing the database connection (Singleton)
 * 3. Creating tables if they don't exist
 * 4. Seeding sample data on first run
 * 5. Launching the interactive console menu
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: This is the main orchestrator class.
 * - STATIC MEMBERS: Uses the static main() method as the entry point.
 *
 * @author HMS Team
 */
public class Main {

    /**
     * Main method — entry point of the Hospital Management System.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Print startup banner
        printBanner();

        // Step 1: Ensure the data directory exists (see HMS_DATA_DIR / DatabaseConnection)
        File dataDir = new File(DatabaseConnection.getDataDirectoryPath());
        if (!dataDir.exists()) {
            dataDir.mkdirs();
            System.out.println("[INIT] Created directory for database storage: " + dataDir.getPath());
        }

        // Step 2: Initialize the database connection (Singleton pattern)
        DatabaseConnection db = DatabaseConnection.getInstance();

        // Step 3: Create all tables if they don't already exist
        db.initializeTables();

        // Step 4: Seed sample data if the database is empty (first run)
        db.seedDataIfEmpty();

        // Step 5: Launch the interactive console menu
        Scanner scanner = new Scanner(System.in);
        MainMenu mainMenu = new MainMenu(scanner);
        mainMenu.show();

        // Step 6: Clean up — close the database connection
        db.closeConnection();
        scanner.close();
    }

    /**
     * Prints a styled ASCII banner at application startup.
     */
    private static void printBanner() {
        System.out.println();
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("   _   _  __  __  ____                               ");
        System.out.println("  | | | ||  \\/  |/ ___|                              ");
        System.out.println("  | |_| || |\\/| |\\___ \\                             ");
        System.out.println("  |  _  || |  | | ___) |                              ");
        System.out.println("  |_| |_||_|  |_||____/                               ");
        System.out.println("                                                       ");
        System.out.println("  Hospital Management System v1.0                     ");
        System.out.println("  OOP Capstone Project — Java 17 + SQLite             ");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println();
    }
}
