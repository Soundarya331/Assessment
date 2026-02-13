package com.digitalhealthcare;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DigitalHealthCareSystem {
    private final Map<String, Admin> admins = new HashMap<>();
    
    private final Map<String, Patient> patients = new HashMap<>();
    
    private final Map<String, Doctor> doctors = new HashMap<>();
    
    private final List<Appointment> appointments = new ArrayList<>();
    
    private final List<Prescription> prescriptions = new ArrayList<>();

   
    public void registerAdmin(Admin admin) {
        if (admins.containsKey(admin.getAdminId())) {
            throw new InvalidUserException("Admin already exists: " + admin.getAdminId());
        }
        admins.put(admin.getAdminId(), admin);
    }

    public Admin getAdminByIdAndEmail(String adminId, String email) {
        Admin admin = admins.get(adminId);
        if (admin == null) {
            throw new InvalidUserException("Admin not found: " + adminId);
        }
        if (!admin.getEmail().equalsIgnoreCase(email)) {
            throw new InvalidUserException("Invalid email for Admin");
        }
        return admin;
    }

   
    public void registerPatient(Patient patient) {
        if (patients.containsKey(patient.getPatientId())) {
            throw new InvalidUserException("Patient already exists: " + patient.getPatientId());
        }
        patients.put(patient.getPatientId(), patient);
    }

    public Patient getPatient(String patientId) {
        Patient patient = patients.get(patientId);
        if (patient == null) {
            throw new InvalidUserException("Patient not found: " + patientId);
        }
        return patient;
    }

    public Patient getPatientByIdAndEmail(String patientId, String email) {
        Patient patient = patients.get(patientId);
        if (patient == null) {
            throw new InvalidUserException("Patient not found: " + patientId);
        }
        if (!patient.getEmail().equalsIgnoreCase(email)) {
            throw new InvalidUserException("Invalid email for Patient");
        }
        return patient;
    }

    public void addDoctor(Doctor doctor) {
        if (doctors.containsKey(doctor.getDoctorId())) {
            throw new InvalidUserException("Doctor already exists: " + doctor.getDoctorId());
        }
        doctors.put(doctor.getDoctorId(), doctor);
    }

    public void removeDoctor(String doctorId) {
        if (!doctors.containsKey(doctorId)) {
            throw new InvalidUserException("Doctor not found: " + doctorId);
        }
        doctors.remove(doctorId);
    }

    public Doctor getDoctor(String doctorId) {
        Doctor doctor = doctors.get(doctorId);
        if (doctor == null) {
            throw new InvalidUserException("Doctor not found: " + doctorId);
        }
        return doctor;
    }

    public Doctor getDoctorByIdAndEmail(String doctorId, String email) {
        Doctor doctor = doctors.get(doctorId);
        if (doctor == null) {
            throw new InvalidUserException("Doctor not found: " + doctorId);
        }
        if (!doctor.getEmail().equalsIgnoreCase(email)) {
            throw new InvalidUserException("Invalid email for Doctor");
        }
        return doctor;
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors.values());
    }

   
    public void bookAppointment(Appointment appointment) {
        
        getPatient(appointment.getPatientId());
        getDoctor(appointment.getDoctorId());
        
       
        if (appointment.getAppointmentDateTime().isBefore(LocalDateTime.now())) {
            throw new AppointmentNotFoundException("Cannot book appointment in the past");
        }
        
        boolean slotTaken = appointments.stream()
        	    .filter(a->a.getDoctorId().equals(appointment.getDoctorId()))
        	    .filter(a->a.getStatus().equals("SCHEDULED"))
        	    .filter(a->a.getAppointmentDateTime().equals(appointment.getAppointmentDateTime()))
        	    .findAny()
        	    .isPresent();
        if (slotTaken) {
            throw new DoctorNotAvailableException("Doctor is not available at " + 
                    appointment.getAppointmentDateTime() + ". Please choose a different time slot.");
        }
        
        appointments.add(appointment);
    }

    public void cancelAppointment(String appointmentId, String patientId) {
        for (Appointment apt : appointments) {
            if (apt.getAppointmentId().equals(appointmentId)) {
                if (!apt.getPatientId().equals(patientId)) {
                    throw new AppointmentNotFoundException("Unauthorized to cancel this appointment");
                }
                apt.setStatus("CANCELLED");
                return;
            }
        }
        throw new AppointmentNotFoundException("Appointment not found: " + appointmentId);
    }

    public List<Appointment> getPatientAppointments(String patientId) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment apt : appointments) {
            if (apt.getPatientId().equals(patientId) && 
                apt.getStatus().equals("SCHEDULED")) {
                result.add(apt);
            }
        }
        return result;
    }

    public List<Appointment> getDoctorAppointments(String doctorId) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment apt : appointments) {
            if (apt.getDoctorId().equals(doctorId) && 
                apt.getStatus().equals("SCHEDULED")) {
                result.add(apt);
            }
        }
        return result;
    }

 
    public void addPrescription(Prescription prescription) {
       
        getPatient(prescription.getPatientId());
        getDoctor(prescription.getDoctorId());
        
        prescriptions.add(prescription);
    }

    public List<Prescription> getPatientPrescriptions(String patientId) {
        List<Prescription> result = new ArrayList<>();
        for (Prescription rx : prescriptions) {
            if (rx.getPatientId().equals(patientId)) {
                result.add(rx);
            }
        }
        return result;
    }
}