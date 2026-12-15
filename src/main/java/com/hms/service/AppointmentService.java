package com.hms.service;

import com.hms.dao.AppointmentDAO;
import com.hms.dao.DoctorDAO;
import com.hms.dao.PatientDAO;
import com.hms.model.Appointment;
import com.hms.model.Doctor;
import com.hms.model.Patient;
import com.hms.util.HospitalException;

import java.util.List;

/**
 * Business logic layer for Appointment operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Coordinates between multiple DAOs for scheduling logic.
 * - EXCEPTION HANDLING: Validates patient/doctor existence and availability.
 * - COLLECTIONS: Works with List of Appointment objects.
 *
 * @author HMS Team
 */
public class AppointmentService {

    private final AppointmentDAO appointmentDAO;
    private final PatientDAO patientDAO;
    private final DoctorDAO doctorDAO;

    public AppointmentService() {
        this.appointmentDAO = new AppointmentDAO();
        this.patientDAO = new PatientDAO();
        this.doctorDAO = new DoctorDAO();
    }

    /** Schedules a new appointment after validating patient, doctor, and availability. */
    public int scheduleAppointment(int patientId, int doctorId,
                                   String date, String timeSlot) throws HospitalException {
        // Verify patient exists
        Patient patient = patientDAO.findById(patientId);
        if (patient == null) {
            throw new HospitalException("Patient with ID " + patientId + " not found.");
        }
        // Verify doctor exists
        Doctor doctor = doctorDAO.findById(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId + " not found.");
        }
        // Check doctor availability
        if (!doctor.isAvailable()) {
            throw new HospitalException("Dr. " + doctor.getName() + " is currently unavailable.");
        }
        // Create and insert the appointment
        Appointment appt = new Appointment();
        appt.setPatientId(patientId);
        appt.setDoctorId(doctorId);
        appt.setAppointmentDate(date);
        appt.setTimeSlot(timeSlot);
        appt.setStatus(Appointment.STATUS_SCHEDULED);
        return appointmentDAO.insert(appt);
    }

    /** Returns all appointments. */
    public List<Appointment> getAllAppointments() throws HospitalException {
        return appointmentDAO.findAll();
    }

    /** Returns appointments for a specific patient. */
    public List<Appointment> getAppointmentsByPatient(int patientId) throws HospitalException {
        return appointmentDAO.findByPatientId(patientId);
    }

    /** Cancels a scheduled appointment. */
    public void cancelAppointment(int appointmentId) throws HospitalException {
        Appointment appt = appointmentDAO.findById(appointmentId);
        if (appt == null) {
            throw new HospitalException("Appointment #" + appointmentId + " not found.");
        }
        if (Appointment.STATUS_CANCELLED.equals(appt.getStatus())) {
            throw new HospitalException("Appointment #" + appointmentId + " is already cancelled.");
        }
        appointmentDAO.updateStatus(appointmentId, Appointment.STATUS_CANCELLED);
    }

    /** Marks an appointment as completed. */
    public void completeAppointment(int appointmentId) throws HospitalException {
        Appointment appt = appointmentDAO.findById(appointmentId);
        if (appt == null) {
            throw new HospitalException("Appointment #" + appointmentId + " not found.");
        }
        if (!Appointment.STATUS_SCHEDULED.equals(appt.getStatus())) {
            throw new HospitalException("Only SCHEDULED appointments can be completed. Current: " + appt.getStatus());
        }
        appointmentDAO.updateStatus(appointmentId, Appointment.STATUS_COMPLETED);
    }

    /** Finds an appointment by ID. */
    public Appointment findById(int id) throws HospitalException {
        Appointment appt = appointmentDAO.findById(id);
        if (appt == null) {
            throw new HospitalException("Appointment #" + id + " not found.");
        }
        return appt;
    }
}
