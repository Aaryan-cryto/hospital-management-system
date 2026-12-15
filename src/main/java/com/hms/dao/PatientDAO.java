package com.hms.dao;

import com.hms.model.Patient;
import com.hms.util.HospitalException;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Data Access Object for Patient entities.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Encapsulates all database operations for patients.
 * - EXCEPTION HANDLING: Wraps SQL exceptions in custom HospitalException.
 * - COLLECTIONS: Returns ArrayList of Patient objects.
 *
 * @author HMS Team
 */
public class PatientDAO {

    // ─── Database connection reference ─────────────────────────────────
    private final Connection connection;

    /**
     * Constructor — obtains the database connection from the Singleton.
     */
    public PatientDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    // ─── CREATE ────────────────────────────────────────────────────────

    /**
     * Inserts a new patient into the database.
     *
     * @param patient the Patient object to insert
     * @return the auto-generated ID of the new patient
     * @throws HospitalException if the insert operation fails
     */
    public int insert(Patient patient) throws HospitalException {
        String sql = "INSERT INTO patients (name, age, phone, email, blood_group, medical_history) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // Set parameters from the Patient object
            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getPhone());
            pstmt.setString(4, patient.getEmail());
            pstmt.setString(5, patient.getBloodGroup());
            // Convert medical history list to a semicolon-separated string for storage
            pstmt.setString(6, String.join(";", patient.getMedicalHistory()));

            pstmt.executeUpdate();

            // Retrieve the auto-generated ID
            ResultSet keys = pstmt.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            }
            return -1;

        } catch (SQLException e) {
            throw new HospitalException("Failed to insert patient: " + e.getMessage(), e);
        }
    }

    // ─── READ (by ID) ──────────────────────────────────────────────────

    /**
     * Finds a patient by their unique ID.
     *
     * @param id the patient ID to search for
     * @return the Patient object, or null if not found
     * @throws HospitalException if the query fails
     */
    public Patient findById(int id) throws HospitalException {
        String sql = "SELECT * FROM patients WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapRowToPatient(rs);  // Convert DB row to Patient object
            }
            return null;  // Patient not found

        } catch (SQLException e) {
            throw new HospitalException("Failed to find patient with ID " + id + ": " + e.getMessage(), e);
        }
    }

    // ─── READ (all) ────────────────────────────────────────────────────

    /**
     * Retrieves all patients from the database.
     *
     * @return list of all Patient objects
     * @throws HospitalException if the query fails
     */
    public List<Patient> findAll() throws HospitalException {
        String sql = "SELECT * FROM patients ORDER BY id";
        List<Patient> patients = new ArrayList<>();  // Collections: ArrayList

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                patients.add(mapRowToPatient(rs));
            }
            return patients;

        } catch (SQLException e) {
            throw new HospitalException("Failed to retrieve patients: " + e.getMessage(), e);
        }
    }

    // ─── UPDATE ────────────────────────────────────────────────────────

    /**
     * Updates an existing patient's information in the database.
     *
     * @param patient the Patient object with updated fields
     * @throws HospitalException if the update operation fails
     */
    public void update(Patient patient) throws HospitalException {
        String sql = "UPDATE patients SET name = ?, age = ?, phone = ?, email = ?, blood_group = ?, medical_history = ? WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getPhone());
            pstmt.setString(4, patient.getEmail());
            pstmt.setString(5, patient.getBloodGroup());
            pstmt.setString(6, String.join(";", patient.getMedicalHistory()));
            pstmt.setInt(7, patient.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new HospitalException("No patient found with ID " + patient.getId() + " to update.");
            }

        } catch (SQLException e) {
            throw new HospitalException("Failed to update patient: " + e.getMessage(), e);
        }
    }

    // ─── DELETE ────────────────────────────────────────────────────────

    /**
     * Deletes a patient from the database by ID.
     *
     * @param id the ID of the patient to delete
     * @throws HospitalException if the delete operation fails
     */
    public void delete(int id) throws HospitalException {
        String sql = "DELETE FROM patients WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new HospitalException("No patient found with ID " + id + " to delete.");
            }

        } catch (SQLException e) {
            throw new HospitalException("Failed to delete patient: " + e.getMessage(), e);
        }
    }

    // ─── Helper: Map ResultSet Row to Patient Object ───────────────────

    /**
     * Converts a database row (ResultSet) into a Patient object.
     * Handles parsing the semicolon-separated medical history string back into a List.
     *
     * @param rs the ResultSet positioned at the current row
     * @return a fully populated Patient object
     * @throws SQLException if column access fails
     */
    private Patient mapRowToPatient(ResultSet rs) throws SQLException {
        // Parse the medical history from semicolon-separated string to List
        String historyStr = rs.getString("medical_history");
        List<String> history = new ArrayList<>();
        if (historyStr != null && !historyStr.trim().isEmpty()) {
            history = new ArrayList<>(Arrays.asList(historyStr.split(";")));
        }

        return new Patient(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getString("phone"),
                rs.getString("email"),
                rs.getString("blood_group"),
                history
        );
    }
}
