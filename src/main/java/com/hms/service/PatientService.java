package com.hms.service;

import com.hms.dao.PatientDAO;
import com.hms.model.Patient;
import com.hms.util.HospitalException;

import java.util.List;

/**
 * Business logic layer for Patient operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Separates business logic from data access (layered architecture).
 * - EXCEPTION HANDLING: Validates inputs and throws HospitalException with clear messages.
 * - COLLECTIONS: Works with List of Patient objects.
 *
 * @author HMS Team
 */
public class PatientService {

    private final PatientDAO patientDAO;

    public PatientService() {
        this.patientDAO = new PatientDAO();
    }

    /** Registers a new patient after validation. Returns the generated ID. */
    public int addPatient(Patient patient) throws HospitalException {
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            throw new HospitalException("Patient name cannot be empty.");
        }
        return patientDAO.insert(patient);
    }

    /** Finds a patient by their unique ID. Throws if not found. */
    public Patient findPatientById(int id) throws HospitalException {
        Patient patient = patientDAO.findById(id);
        if (patient == null) {
            throw new HospitalException("Patient with ID " + id + " not found.");
        }
        return patient;
    }

    /** Returns all patients from the database. */
    public List<Patient> getAllPatients() throws HospitalException {
        return patientDAO.findAll();
    }

    /** Updates an existing patient's information. */
    public void updatePatient(Patient patient) throws HospitalException {
        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            throw new HospitalException("Patient name cannot be empty.");
        }
        patientDAO.update(patient);
    }

    /** Removes a patient by their ID. */
    public void removePatient(int id) throws HospitalException {
        // Verify patient exists before deleting
        findPatientById(id);
        patientDAO.delete(id);
    }
}
