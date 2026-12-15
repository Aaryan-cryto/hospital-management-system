package com.hms.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Patient in the hospital system.
 *
 * OOP Concepts Demonstrated:
 * - INHERITANCE: Patient extends the abstract Person class, inheriting
 *   common fields (name, age, phone, email) and adding patient-specific ones.
 * - POLYMORPHISM: Overrides getRole() and toString() from Person.
 * - ENCAPSULATION: Private fields with controlled access via getters/setters.
 * - COLLECTIONS: Uses ArrayList to store medical history entries.
 *
 * @author HMS Team
 */
public class Patient extends Person {

    // ─── Patient-Specific Fields (Encapsulation) ───────────────────────
    private String bloodGroup;
    private List<String> medicalHistory;  // Collections: ArrayList usage

    // ─── Static Member: Patient Counter ────────────────────────────────
    /** Tracks total patients created in this session (Static Members demo). */
    private static int patientCount = 0;

    // ─── Constructors ──────────────────────────────────────────────────

    /**
     * Default constructor — initializes an empty medical history list.
     */
    public Patient() {
        super();
        this.medicalHistory = new ArrayList<>();
        patientCount++;  // Increment static counter
    }

    /**
     * Full parameterized constructor.
     *
     * @param id             unique patient ID (from DB)
     * @param name           patient's full name
     * @param age            patient's age
     * @param phone          contact phone number
     * @param email          email address
     * @param bloodGroup     blood group (e.g., "O+", "A-")
     * @param medicalHistory list of past medical conditions/notes
     */
    public Patient(int id, String name, int age, String phone, String email,
                   String bloodGroup, List<String> medicalHistory) {
        super(id, name, age, phone, email);  // Call parent constructor (Inheritance)
        this.bloodGroup = bloodGroup;
        this.medicalHistory = (medicalHistory != null) ? medicalHistory : new ArrayList<>();
        patientCount++;
    }

    // ─── Polymorphism: Override abstract method from Person ────────────

    /**
     * Returns the role of this person — "Patient".
     * This overrides the abstract method in Person (Polymorphism).
     */
    @Override
    public String getRole() {
        return "Patient";
    }

    // ─── Getters and Setters ───────────────────────────────────────────

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public List<String> getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(List<String> medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    /**
     * Adds a single entry to the patient's medical history.
     *
     * @param entry medical condition or note to add
     */
    public void addMedicalHistory(String entry) {
        this.medicalHistory.add(entry);
    }

    // ─── Static Method (Static Members) ────────────────────────────────

    /**
     * Returns the total number of Patient objects created in this session.
     * Demonstrates the use of static members.
     *
     * @return total patient count
     */
    public static int getPatientCount() {
        return patientCount;
    }

    // ─── toString Override (Polymorphism) ───────────────────────────────

    /**
     * Provides a detailed string representation including patient-specific fields.
     */
    @Override
    public String toString() {
        return super.toString() +
                String.format(" | Blood Group: %s | History: %s", bloodGroup, medicalHistory);
    }
}
