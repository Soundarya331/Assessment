package com.digitalhealthcare;

public class Doctor extends User {
    private String specialization;
    private String phone;

    public Doctor(String doctorId, String name, String email, String specialization, String phone) {
        super(doctorId, name, email);
        this.specialization = specialization;
        this.phone = phone;
    }

    public String getDoctorId() { return getId(); }
    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }

    @Override
    public void displayDashboard() {
        System.out.println("\n========== DOCTOR DASHBOARD ==========");
        System.out.println("Doctor ID: " + getDoctorId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Specialization: " + specialization);
        System.out.println("Phone: " + phone);
        System.out.println("======================================");
    }

    @Override
    public String toString() {
        return "Doctor{id='" + getDoctorId() + "', name='" + getName() + 
               "', email='" + getEmail() + "', specialization='" + specialization + 
               "', phone='" + phone + "'}";
    }
}