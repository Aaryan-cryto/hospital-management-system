package com.hms.dao;

import com.hms.model.Appointment;
import com.hms.util.HospitalException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Appointment entities.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Encapsulates all DB operations for appointments.
 * - EXCEPTION HANDLING: Wraps SQL exceptions in HospitalException.
 * - COLLECTIONS: Returns ArrayList of Appointment objects.
 *
 * @author HMS Team
 */
public class AppointmentDAO {

    private final Connection connection;

    public AppointmentDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /** Inserts a new appointment and returns its generated ID. */
    public int insert(Appointment appt) throws HospitalException {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, time_slot, status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, appt.getPatientId());
            ps.setInt(2, appt.getDoctorId());
            ps.setString(3, appt.getAppointmentDate());
            ps.setString(4, appt.getTimeSlot());
            ps.setString(5, appt.getStatus());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
            return -1;
        } catch (SQLException e) {
            throw new HospitalException("Failed to insert appointment: " + e.getMessage(), e);
        }
    }

    /** Finds an appointment by its unique ID. */
    public Appointment findById(int id) throws HospitalException {
        String sql = "SELECT a.*, p.name AS patient_name, d.name AS doctor_name FROM appointments a "
                + "LEFT JOIN patients p ON a.patient_id = p.id "
                + "LEFT JOIN doctors d ON a.doctor_id = d.id WHERE a.id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
            return null;
        } catch (SQLException e) {
            throw new HospitalException("Failed to find appointment #" + id + ": " + e.getMessage(), e);
        }
    }

    /** Retrieves all appointments with patient/doctor names. */
    public List<Appointment> findAll() throws HospitalException {
        String sql = "SELECT a.*, p.name AS patient_name, d.name AS doctor_name FROM appointments a "
                + "LEFT JOIN patients p ON a.patient_id = p.id "
                + "LEFT JOIN doctors d ON a.doctor_id = d.id ORDER BY a.id";
        List<Appointment> list = new ArrayList<>();
        try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new HospitalException("Failed to retrieve appointments: " + e.getMessage(), e);
        }
    }

    /** Finds all appointments for a specific patient. */
    public List<Appointment> findByPatientId(int patientId) throws HospitalException {
        String sql = "SELECT a.*, p.name AS patient_name, d.name AS doctor_name FROM appointments a "
                + "LEFT JOIN patients p ON a.patient_id = p.id "
                + "LEFT JOIN doctors d ON a.doctor_id = d.id WHERE a.patient_id = ? ORDER BY a.id";
        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new HospitalException("Failed to find appointments for patient #" + patientId + ": " + e.getMessage(), e);
        }
    }

    /** Updates the status of an appointment (e.g., CANCELLED, COMPLETED). */
    public void updateStatus(int id, String status) throws HospitalException {
        String sql = "UPDATE appointments SET status = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows == 0) throw new HospitalException("No appointment found with ID " + id);
        } catch (SQLException e) {
            throw new HospitalException("Failed to update appointment status: " + e.getMessage(), e);
        }
    }

    /** Maps a ResultSet row to an Appointment object. */
    private Appointment mapRow(ResultSet rs) throws SQLException {
        Appointment a = new Appointment(
                rs.getInt("id"), rs.getInt("patient_id"), rs.getInt("doctor_id"),
                rs.getString("appointment_date"), rs.getString("time_slot"), rs.getString("status")
        );
        // Set display names if available from JOIN
        try { a.setPatientName(rs.getString("patient_name")); } catch (SQLException ignored) {}
        try { a.setDoctorName(rs.getString("doctor_name")); } catch (SQLException ignored) {}
        return a;
    }
}
