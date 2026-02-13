package com.digitalhealthcare;

public class Patient extends User {
    private int age;
    private String phone;

    public Patient(String patientId, String name, String email, int age, String phone) {
        super(patientId, name, email);
        this.age = age;
        this.phone = phone;
    }

    public String getPatientId() { return getId(); }
    public int getAge() { return age; }
    public String getPhone() { return phone; }

    @Override
    public void displayDashboard() {
        System.out.println("\n========== PATIENT DASHBOARD ==========");
        System.out.println("Patient ID: " + getPatientId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
        System.out.println("=======================================");
    }

    @Override
    public String toString() {
        return "Patient{id='" + getPatientId() + "', name='" + getName() + 
               "', email='" + getEmail() + "', age=" + age + ", phone='" + phone + "'}";
    }
}