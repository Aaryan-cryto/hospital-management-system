package com.hms.service;

import com.hms.dao.DoctorDAO;
import com.hms.model.Doctor;
import com.hms.util.HospitalException;

import java.util.List;

/**
 * Business logic layer for Doctor operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Separates business logic from data access.
 * - EXCEPTION HANDLING: Validates inputs and propagates meaningful errors.
 * - COLLECTIONS: Works with List of Doctor objects.
 *
 * @author HMS Team
 */
public class DoctorService {

    private final DoctorDAO doctorDAO;

    public DoctorService() {
        this.doctorDAO = new DoctorDAO();
    }

    /** Adds a new doctor after validation. Returns the generated ID. */
    public int addDoctor(Doctor doctor) throws HospitalException {
        if (doctor.getName() == null || doctor.getName().trim().isEmpty()) {
            throw new HospitalException("Doctor name cannot be empty.");
        }
        if (doctor.getSpecialization() == null || doctor.getSpecialization().trim().isEmpty()) {
            throw new HospitalException("Doctor specialization cannot be empty.");
        }
        return doctorDAO.insert(doctor);
    }

    /** Finds a doctor by ID. Throws if not found. */
    public Doctor findDoctorById(int id) throws HospitalException {
        Doctor doctor = doctorDAO.findById(id);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + id + " not found.");
        }
        return doctor;
    }

    /** Returns all doctors. */
    public List<Doctor> getAllDoctors() throws HospitalException {
        return doctorDAO.findAll();
    }

    /** Searches doctors by specialization (partial, case-insensitive). */
    public List<Doctor> findBySpecialization(String specialization) throws HospitalException {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new HospitalException("Specialization search term cannot be empty.");
        }
        return doctorDAO.findBySpecialization(specialization);
    }

    /** Toggles a doctor's availability and persists the change. */
    public void toggleAvailability(int doctorId) throws HospitalException {
        Doctor doctor = findDoctorById(doctorId);
        doctor.toggleAvailability();
        doctorDAO.update(doctor);
    }
}
