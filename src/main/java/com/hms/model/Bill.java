package com.hms.model;

/**
 * Represents a Bill generated for a completed appointment.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: A well-defined entity class for billing data.
 * - ENCAPSULATION: All fields are private with controlled access.
 * - POLYMORPHISM: Overrides toString() for formatted display.
 *
 * @author HMS Team
 */
public class Bill {

    // ─── Private Fields (Encapsulation) ────────────────────────────────
    private int id;
    private int patientId;
    private int appointmentId;
    private double amount;
    private boolean paid;
    private String generatedDate;   // Format: YYYY-MM-DD

    // ─── Transient display fields ──────────────────────────────────────
    private String patientName;

    // ─── Constructors ──────────────────────────────────────────────────

    /**
     * Default constructor — bill starts as unpaid.
     */
    public Bill() {
        this.paid = false;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id            unique bill ID (from DB)
     * @param patientId     ID of the billed patient
     * @param appointmentId ID of the related appointment
     * @param amount        bill amount in currency units
     * @param paid          whether the bill has been paid
     * @param generatedDate date the bill was generated (YYYY-MM-DD)
     */
    public Bill(int id, int patientId, int appointmentId,
                double amount, boolean paid, String generatedDate) {
        this.id = id;
        this.patientId = patientId;
        this.appointmentId = appointmentId;
        this.amount = amount;
        this.paid = paid;
        this.generatedDate = generatedDate;
    }

    // ─── Getters and Setters ───────────────────────────────────────────

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(String generatedDate) {
        this.generatedDate = generatedDate;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    // ─── toString Override (Polymorphism) ───────────────────────────────

    /**
     * Returns a formatted string representation of this bill.
     */
    @Override
    public String toString() {
        String paymentStatus = paid ? "PAID" : "UNPAID";
        String patientInfo = (patientName != null) ? patientName : "Patient#" + patientId;
        return String.format("Bill #%d | %s | Appointment #%d | Amount: ₹%.2f | %s | Date: %s",
                id, patientInfo, appointmentId, amount, paymentStatus, generatedDate);
    }
}
