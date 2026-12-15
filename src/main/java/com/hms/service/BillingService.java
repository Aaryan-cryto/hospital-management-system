package com.hms.service;

import com.hms.dao.AppointmentDAO;
import com.hms.dao.BillDAO;
import com.hms.model.Appointment;
import com.hms.model.Bill;
import com.hms.util.DateUtils;
import com.hms.util.HospitalException;

import java.util.List;

/**
 * Business logic layer for Billing operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Coordinates between BillDAO and AppointmentDAO.
 * - EXCEPTION HANDLING: Validates appointment status and duplicate bills.
 * - COLLECTIONS: Works with List of Bill objects.
 *
 * @author HMS Team
 */
public class BillingService {

    private final BillDAO billDAO;
    private final AppointmentDAO appointmentDAO;

    public BillingService() {
        this.billDAO = new BillDAO();
        this.appointmentDAO = new AppointmentDAO();
    }

    /** Generates a bill for a completed appointment. */
    public int generateBill(int appointmentId, double amount) throws HospitalException {
        // Verify the appointment exists
        Appointment appt = appointmentDAO.findById(appointmentId);
        if (appt == null) {
            throw new HospitalException("Appointment #" + appointmentId + " not found.");
        }
        // Only completed appointments can be billed
        if (!Appointment.STATUS_COMPLETED.equals(appt.getStatus())) {
            throw new HospitalException("Can only generate bills for COMPLETED appointments. Current status: " + appt.getStatus());
        }
        // Check for duplicate bill
        if (billDAO.existsForAppointment(appointmentId)) {
            throw new HospitalException("A bill already exists for appointment #" + appointmentId + ".");
        }
        // Validate amount
        if (amount <= 0) {
            throw new HospitalException("Bill amount must be greater than zero.");
        }
        // Create and insert the bill
        Bill bill = new Bill();
        bill.setPatientId(appt.getPatientId());
        bill.setAppointmentId(appointmentId);
        bill.setAmount(amount);
        bill.setPaid(false);
        bill.setGeneratedDate(DateUtils.getTodayDate());
        return billDAO.insert(bill);
    }

    /** Returns all bills. */
    public List<Bill> getAllBills() throws HospitalException {
        return billDAO.findAll();
    }

    /** Returns all unpaid bills. */
    public List<Bill> getPendingBills() throws HospitalException {
        return billDAO.findPending();
    }

    /** Marks a bill as paid. */
    public void payBill(int billId) throws HospitalException {
        Bill bill = billDAO.findById(billId);
        if (bill == null) {
            throw new HospitalException("Bill #" + billId + " not found.");
        }
        if (bill.isPaid()) {
            throw new HospitalException("Bill #" + billId + " is already paid.");
        }
        billDAO.markAsPaid(billId);
    }
}
