package com.hms.model;

/**
 * Represents an Appointment between a Patient and a Doctor.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: A standalone class with well-defined attributes.
 * - ENCAPSULATION: Private fields with getters/setters.
 * - POLYMORPHISM: Overrides toString() for formatted output.
 * - STATIC MEMBERS: Constants for appointment status values.
 *
 * @author HMS Team
 */
public class Appointment {

    // ─── Status Constants (Static Members) ─────────────────────────────
    /** Appointment has been scheduled and is upcoming. */
    public static final String STATUS_SCHEDULED = "SCHEDULED";
    /** Appointment has been completed successfully. */
    public static final String STATUS_COMPLETED = "COMPLETED";
    /** Appointment has been cancelled. */
    public static final String STATUS_CANCELLED = "CANCELLED";

    // ─── Private Fields (Encapsulation) ────────────────────────────────
    private int id;
    private int patientId;
    private int doctorId;
    private String appointmentDate;   // Format: YYYY-MM-DD
    private String timeSlot;          // Format: HH:MM (e.g., "10:30")
    private String status;

    // ─── Transient display fields (not stored in DB, populated for display) ──
    private String patientName;
    private String doctorName;

    // ─── Constructors ──────────────────────────────────────────────────

    /**
     * Default constructor — status defaults to SCHEDULED.
     */
    public Appointment() {
        this.status = STATUS_SCHEDULED;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id              unique appointment ID (from DB)
     * @param patientId       ID of the patient
     * @param doctorId        ID of the doctor
     * @param appointmentDate date of the appointment (YYYY-MM-DD)
     * @param timeSlot        time slot (e.g., "10:30")
     * @param status          current status (SCHEDULED, COMPLETED, CANCELLED)
     */
    public Appointment(int id, int patientId, int doctorId,
                       String appointmentDate, String timeSlot, String status) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.timeSlot = timeSlot;
        this.status = status;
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

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    // ─── toString Override (Polymorphism) ───────────────────────────────

    /**
     * Returns a human-readable string representation of this appointment.
     */
    @Override
    public String toString() {
        String patientInfo = (patientName != null) ? patientName : "Patient#" + patientId;
        String doctorInfo = (doctorName != null) ? doctorName : "Doctor#" + doctorId;
        return String.format("Appointment #%d | %s with %s | Date: %s | Time: %s | Status: %s",
                id, patientInfo, doctorInfo, appointmentDate, timeSlot, status);
    }
}
