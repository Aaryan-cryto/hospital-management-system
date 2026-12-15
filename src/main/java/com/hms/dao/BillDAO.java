package com.hms.dao;

import com.hms.model.Bill;
import com.hms.util.HospitalException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Bill entities.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Encapsulates all DB operations for billing.
 * - EXCEPTION HANDLING: Wraps SQL exceptions in HospitalException.
 * - COLLECTIONS: Returns ArrayList of Bill objects.
 *
 * @author HMS Team
 */
public class BillDAO {

    private final Connection connection;

    public BillDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /** Inserts a new bill and returns its generated ID. */
    public int insert(Bill bill) throws HospitalException {
        String sql = "INSERT INTO bills (patient_id, appointment_id, amount, is_paid, generated_date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, bill.getPatientId());
            ps.setInt(2, bill.getAppointmentId());
            ps.setDouble(3, bill.getAmount());
            ps.setInt(4, bill.isPaid() ? 1 : 0);
            ps.setString(5, bill.getGeneratedDate());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
            return -1;
        } catch (SQLException e) {
            throw new HospitalException("Failed to insert bill: " + e.getMessage(), e);
        }
    }

    /** Finds a bill by its unique ID. */
    public Bill findById(int id) throws HospitalException {
        String sql = "SELECT b.*, p.name AS patient_name FROM bills b "
                + "LEFT JOIN patients p ON b.patient_id = p.id WHERE b.id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
            return null;
        } catch (SQLException e) {
            throw new HospitalException("Failed to find bill #" + id + ": " + e.getMessage(), e);
        }
    }

    /** Retrieves all bills. */
    public List<Bill> findAll() throws HospitalException {
        String sql = "SELECT b.*, p.name AS patient_name FROM bills b "
                + "LEFT JOIN patients p ON b.patient_id = p.id ORDER BY b.id";
        List<Bill> list = new ArrayList<>();
        try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new HospitalException("Failed to retrieve bills: " + e.getMessage(), e);
        }
    }

    /** Retrieves all unpaid bills. */
    public List<Bill> findPending() throws HospitalException {
        String sql = "SELECT b.*, p.name AS patient_name FROM bills b "
                + "LEFT JOIN patients p ON b.patient_id = p.id WHERE b.is_paid = 0 ORDER BY b.id";
        List<Bill> list = new ArrayList<>();
        try (Statement st = connection.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new HospitalException("Failed to retrieve pending bills: " + e.getMessage(), e);
        }
    }

    /** Marks a bill as paid. */
    public void markAsPaid(int id) throws HospitalException {
        String sql = "UPDATE bills SET is_paid = 1 WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) throw new HospitalException("No bill found with ID " + id);
        } catch (SQLException e) {
            throw new HospitalException("Failed to mark bill as paid: " + e.getMessage(), e);
        }
    }

    /** Checks if a bill already exists for a given appointment. */
    public boolean existsForAppointment(int appointmentId) throws HospitalException {
        String sql = "SELECT COUNT(*) FROM bills WHERE appointment_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        } catch (SQLException e) {
            throw new HospitalException("Failed to check bill existence: " + e.getMessage(), e);
        }
    }

    /** Maps a ResultSet row to a Bill object. */
    private Bill mapRow(ResultSet rs) throws SQLException {
        Bill b = new Bill(
                rs.getInt("id"), rs.getInt("patient_id"), rs.getInt("appointment_id"),
                rs.getDouble("amount"), rs.getInt("is_paid") == 1, rs.getString("generated_date")
        );
        try { b.setPatientName(rs.getString("patient_name")); } catch (SQLException ignored) {}
        return b;
    }
}
