package com.digitalhealthcare;

import java.time.LocalDate;

public class Prescription {
    private String prescriptionId;
    private String patientId;
    private String doctorId;
    private LocalDate issuedDate;
    private String medicines;

    public Prescription(String prescriptionId, String patientId, 
                        String doctorId, String medicines) {
        this.prescriptionId = prescriptionId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.medicines = medicines;
        this.issuedDate = LocalDate.now();
    }

    public String getPrescriptionId() { return prescriptionId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public LocalDate getIssuedDate() { return issuedDate; }
    public String getMedicines() { return medicines; }

    @Override
    public String toString() {
        return "Prescription{id='" + prescriptionId + "', patient='" + patientId +
               "', medicines='" + medicines + "', date=" + issuedDate + "}";
    }
}