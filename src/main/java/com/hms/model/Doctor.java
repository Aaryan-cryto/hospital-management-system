package com.hms.model;

/**
 * Represents a Doctor in the hospital system.
 *
 * OOP Concepts Demonstrated:
 * - INHERITANCE: Doctor extends the abstract Person class, adding
 *   doctor-specific fields like specialization and availability.
 * - POLYMORPHISM: Overrides getRole() and toString() from Person.
 * - ENCAPSULATION: Private fields with public getters/setters.
 * - STATIC MEMBERS: Static counter tracks total doctors created.
 *
 * @author HMS Team
 */
public class Doctor extends Person {

    // ─── Doctor-Specific Fields (Encapsulation) ────────────────────────
    private String specialization;
    private boolean available;

    // ─── Static Member: Doctor Counter ─────────────────────────────────
    /** Tracks total doctors created in this session (Static Members demo). */
    private static int doctorCount = 0;

    // ─── Constructors ──────────────────────────────────────────────────

    /**
     * Default constructor — doctor is available by default.
     */
    public Doctor() {
        super();
        this.available = true;
        doctorCount++;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id             unique doctor ID (from DB)
     * @param name           doctor's full name
     * @param age            doctor's age
     * @param phone          contact phone number
     * @param email          email address
     * @param specialization medical specialization (e.g., "Cardiologist")
     * @param available      whether the doctor is currently available
     */
    public Doctor(int id, String name, int age, String phone, String email,
                  String specialization, boolean available) {
        super(id, name, age, phone, email);  // Call parent constructor (Inheritance)
        this.specialization = specialization;
        this.available = available;
        doctorCount++;
    }

    // ─── Polymorphism: Override abstract method from Person ────────────

    /**
     * Returns the role of this person — "Doctor".
     * This overrides the abstract method in Person (Polymorphism).
     */
    @Override
    public String getRole() {
        return "Doctor";
    }

    // ─── Getters and Setters ───────────────────────────────────────────

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Toggles the doctor's availability status.
     * If available, becomes unavailable — and vice versa.
     */
    public void toggleAvailability() {
        this.available = !this.available;
    }

    // ─── Static Method (Static Members) ────────────────────────────────

    /**
     * Returns the total number of Doctor objects created in this session.
     *
     * @return total doctor count
     */
    public static int getDoctorCount() {
        return doctorCount;
    }

    // ─── toString Override (Polymorphism) ───────────────────────────────

    /**
     * Provides a detailed string representation including doctor-specific fields.
     */
    @Override
    public String toString() {
        String status = available ? "Available" : "Unavailable";
        return super.toString() +
                String.format(" | Specialization: %s | Status: %s", specialization, status);
    }
}
