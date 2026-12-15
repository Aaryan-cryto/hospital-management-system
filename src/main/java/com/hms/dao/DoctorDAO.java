package com.hms.dao;

import com.hms.model.Doctor;
import com.hms.util.HospitalException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Doctor entities.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Encapsulates all database operations for doctors.
 * - EXCEPTION HANDLING: Wraps SQL exceptions in custom HospitalException.
 * - COLLECTIONS: Returns ArrayList of Doctor objects.
 *
 * @author HMS Team
 */
public class DoctorDAO {

    private final Connection connection;

    public DoctorDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /** Inserts a new doctor into the database. Returns generated ID. */
    public int insert(Doctor doctor) throws HospitalException {
        String sql = "INSERT INTO doctors (name, age, phone, email, specialization, is_available) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, doctor.getName());
            ps.setInt(2, doctor.getAge());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            ps.setString(5, doctor.getSpecialization());
            ps.setInt(6, doctor.isAvailable() ? 1 : 0);
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
            return -1;
        } catch (SQLException e) {
            throw new HospitalException("Failed to insert doctor: " + e.getMessage(), e);
        }
    }

    /** Finds a doctor by their unique ID. */
    public Doctor findById(int id) throws HospitalException {
        String sql = "SELECT * FROM doctors WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
            return null;
        } catch (SQLException e) {
            throw new HospitalException("Failed to find doctor #" + id + ": " + e.getMessage(), e);
        }
    }

    /** Retrieves all doctors from the database. */
    public List<Doctor> findAll() throws HospitalException {
        String sql = "SELECT * FROM doctors ORDER BY id";
        List<Doctor> doctors = new ArrayList<>();
        try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) doctors.add(mapRow(rs));
            return doctors;
        } catch (SQLException e) {
            throw new HospitalException("Failed to retrieve doctors: " + e.getMessage(), e);
        }
    }

    /** Finds doctors by specialization (case-insensitive partial match). */
    public List<Doctor> findBySpecialization(String specialization) throws HospitalException {
        String sql = "SELECT * FROM doctors WHERE LOWER(specialization) LIKE LOWER(?) ORDER BY id";
        List<Doctor> doctors = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + specialization + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) doctors.add(mapRow(rs));
            return doctors;
        } catch (SQLException e) {
            throw new HospitalException("Failed to search doctors: " + e.getMessage(), e);
        }
    }

    /** Updates an existing doctor's information. */
    public void update(Doctor doctor) throws HospitalException {
        String sql = "UPDATE doctors SET name=?, age=?, phone=?, email=?, specialization=?, is_available=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, doctor.getName());
            ps.setInt(2, doctor.getAge());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getEmail());
            ps.setString(5, doctor.getSpecialization());
            ps.setInt(6, doctor.isAvailable() ? 1 : 0);
            ps.setInt(7, doctor.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) throw new HospitalException("No doctor found with ID " + doctor.getId());
        } catch (SQLException e) {
            throw new HospitalException("Failed to update doctor: " + e.getMessage(), e);
        }
    }

    /** Deletes a doctor by ID. */
    public void delete(int id) throws HospitalException {
        String sql = "DELETE FROM doctors WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) throw new HospitalException("No doctor found with ID " + id);
        } catch (SQLException e) {
            throw new HospitalException("Failed to delete doctor: " + e.getMessage(), e);
        }
    }

    /** Maps a ResultSet row to a Doctor object. */
    private Doctor mapRow(ResultSet rs) throws SQLException {
        return new Doctor(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getString("phone"),
                rs.getString("email"),
                rs.getString("specialization"),
                rs.getInt("is_available") == 1
        );
    }
}
