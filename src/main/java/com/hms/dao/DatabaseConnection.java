package com.hms.dao;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton class that manages the SQLite database connection.
 *
 * OOP Concepts Demonstrated:
 * - STATIC MEMBERS: Uses a static instance for the Singleton pattern.
 * - ENCAPSULATION: The connection details are hidden; only getConnection() is public.
 * - EXCEPTION HANDLING: All SQL errors are caught and reported gracefully.
 *
 * Design Pattern: Singleton — ensures only ONE database connection exists
 * throughout the entire application lifecycle.
 *
 * @author HMS Team
 */
public class DatabaseConnection {

    // ─── Constants ─────────────────────────────────────────────────────

    /**
     * SQLite files live here. Defaults to {@code data} (under the JVM working directory).
     * Set env {@code HMS_DATA_DIR} to override (e.g. {@code /app/data} in Docker Compose).
     */
    private static final String DATA_DIR = resolveDataDir();

    private static final String DB_URL;

    static {
        File dbFile = new File(DATA_DIR, "hospital.db");
        DB_URL = "jdbc:sqlite:" + dbFile.getAbsolutePath();
    }

    private static String resolveDataDir() {
        String env = System.getenv("HMS_DATA_DIR");
        return (env != null && !env.isBlank()) ? env.trim() : "data";
    }

    /** Same directory Main uses to {@code mkdir}; keeps SQLite path and folders aligned. */
    public static String getDataDirectoryPath() {
        return DATA_DIR;
    }

    // ─── Singleton Instance (Static Member) ────────────────────────────

    /** The single instance of DatabaseConnection (Singleton pattern). */
    private static DatabaseConnection instance;

    /** The actual JDBC connection object. */
    private Connection connection;

    // ─── Private Constructor (Singleton) ───────────────────────────────

    /**
     * Private constructor prevents external instantiation.
     * Establishes the SQLite connection and creates tables if they don't exist.
     */
    private DatabaseConnection() {
        try {
            // Load the SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
            // Establish connection to the database file
            this.connection = DriverManager.getConnection(DB_URL);
            // Enable foreign key support in SQLite
            Statement stmt = connection.createStatement();
            stmt.execute("PRAGMA foreign_keys = ON;");
            stmt.close();
            System.out.println("[DB] Connected to SQLite database successfully.");
        } catch (ClassNotFoundException e) {
            System.err.println("[DB ERROR] SQLite JDBC driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to connect to database: " + e.getMessage());
        }
    }

    // ─── Singleton Access Method ───────────────────────────────────────

    /**
     * Returns the single instance of DatabaseConnection.
     * Creates it on first call (lazy initialization).
     *
     * @return the singleton DatabaseConnection instance
     */
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    /**
     * Returns the underlying JDBC Connection object.
     * Reconnects if the connection was closed.
     *
     * @return active JDBC Connection
     */
    public Connection getConnection() {
        try {
            // Reconnect if the connection is closed
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL);
                Statement stmt = connection.createStatement();
                stmt.execute("PRAGMA foreign_keys = ON;");
                stmt.close();
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to reconnect: " + e.getMessage());
        }
        return connection;
    }

    // ─── Table Initialization ──────────────────────────────────────────

    /**
     * Creates all required database tables if they do not already exist.
     * Called once at application startup.
     */
    public void initializeTables() {
        try (Statement stmt = getConnection().createStatement()) {

            // Create patients table
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS patients (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER,
                    phone TEXT,
                    email TEXT,
                    blood_group TEXT,
                    medical_history TEXT
                )
            """);

            // Create doctors table
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS doctors (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER,
                    phone TEXT,
                    email TEXT,
                    specialization TEXT,
                    is_available INTEGER DEFAULT 1
                )
            """);

            // Create appointments table
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS appointments (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    doctor_id INTEGER,
                    appointment_date TEXT,
                    time_slot TEXT,
                    status TEXT DEFAULT 'SCHEDULED',
                    FOREIGN KEY(patient_id) REFERENCES patients(id),
                    FOREIGN KEY(doctor_id) REFERENCES doctors(id)
                )
            """);

            // Create bills table
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS bills (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    appointment_id INTEGER,
                    amount REAL,
                    is_paid INTEGER DEFAULT 0,
                    generated_date TEXT,
                    FOREIGN KEY(patient_id) REFERENCES patients(id),
                    FOREIGN KEY(appointment_id) REFERENCES appointments(id)
                )
            """);

            System.out.println("[DB] All tables initialized successfully.");

        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to initialize tables: " + e.getMessage());
        }
    }

    // ─── Seed Data ─────────────────────────────────────────────────────

    /**
     * Seeds the database with sample data if the tables are empty.
     * This ensures the app has demo data on first run.
     */
    public void seedDataIfEmpty() {
        try (Statement stmt = getConnection().createStatement()) {

            // Check if doctors table is empty
            var rs = stmt.executeQuery("SELECT COUNT(*) FROM doctors");
            if (rs.next() && rs.getInt(1) == 0) {
                // Seed 3 doctors
                stmt.execute("""
                    INSERT INTO doctors (name, age, phone, email, specialization, is_available) VALUES
                    ('Dr. Aisha Sharma', 45, '9876543210', 'aisha.sharma@hospital.com', 'Cardiologist', 1)
                """);
                stmt.execute("""
                    INSERT INTO doctors (name, age, phone, email, specialization, is_available) VALUES
                    ('Dr. Rohan Mehta', 38, '9876543211', 'rohan.mehta@hospital.com', 'Neurologist', 1)
                """);
                stmt.execute("""
                    INSERT INTO doctors (name, age, phone, email, specialization, is_available) VALUES
                    ('Dr. Priya Nair', 35, '9876543212', 'priya.nair@hospital.com', 'General Physician', 1)
                """);
                System.out.println("[DB] Seeded 3 sample doctors.");
            }

            // Check if patients table is empty
            rs = stmt.executeQuery("SELECT COUNT(*) FROM patients");
            if (rs.next() && rs.getInt(1) == 0) {
                // Seed 2 patients
                stmt.execute("""
                    INSERT INTO patients (name, age, phone, email, blood_group, medical_history) VALUES
                    ('Aaryan Singh', 22, '9123456780', 'aaryan.singh@email.com', 'O+', 'No known allergies')
                """);
                stmt.execute("""
                    INSERT INTO patients (name, age, phone, email, blood_group, medical_history) VALUES
                    ('Meera Kapoor', 28, '9123456781', 'meera.kapoor@email.com', 'A-', 'Mild asthma')
                """);
                System.out.println("[DB] Seeded 2 sample patients.");
            }

            rs.close();

        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to seed data: " + e.getMessage());
        }
    }

    // ─── Close Connection ──────────────────────────────────────────────

    /**
     * Closes the database connection gracefully.
     * Should be called when the application shuts down.
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to close connection: " + e.getMessage());
        }
    }
}
