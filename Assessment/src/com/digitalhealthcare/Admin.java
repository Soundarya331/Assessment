package com.digitalhealthcare;

public class Admin extends User {

    public Admin(String adminId, String name, String email) {
        super(adminId, name, email);
    }

    public String getAdminId() { 
        return getId(); 
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n========== ADMIN DASHBOARD ==========");
        System.out.println("Admin ID: " + getAdminId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("=====================================");
    }

    @Override
    public String toString() {
        return "Admin{id='" + getAdminId() + "', name='" + getName() + 
               "', email='" + getEmail() + "'}";
    }
}