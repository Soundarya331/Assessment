package com.digitalhealthcare;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class DriverClass {
    static Scanner scanner = new Scanner(System.in);
    
    
    static DigitalHealthCareSystem system = new DigitalHealthCareSystem();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== HEALTHCARE SYSTEM ===");
            System.out.println("1. Login as Admin");
            System.out.println("2. Login as Doctor");
            System.out.println("3. Login as Patient");
            System.out.println("4. Register Patient");
            System.out.println("5. Register Admin");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1: adminLogin(); break;
                    case 2: doctorLogin(); break;
                    case 3: patientLogin(); break;
                    case 4: registerPatient(); break;
                    case 5: registerAdmin(); break;
                    case 6: running = false; System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    static String readNonEmptyString(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    static String readValidName(String prompt) {
        String name;
        while (true) {
            System.out.print(prompt);
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please try again.");
            } else if (!name.matches("[A-Za-z ]+")) {
                System.out.println("Name should contain only letters and spaces. Please try again.");
            } else if (name.length() < 2) {
                System.out.println("Name must be at least 2 characters long. Please try again.");
            } else {
                return name;
            }
        }
    }

    static String readValidEmail(String prompt) {
        String email;
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        while (true) {
            System.out.print(prompt);
            email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                System.out.println("Email cannot be empty. Please try again.");
            } else if (!email.matches(emailRegex)) {
                System.out.println("Invalid email format. Please use format: user@example.com");
            } else {
                return email;
            }
        }
    }

    static String readValidPhone(String prompt) {
        String phone;
        while (true) {
            System.out.print(prompt);
            phone = scanner.nextLine().trim();
            if (phone.isEmpty()) {
                System.out.println("Phone number cannot be empty. Please try again.");
            } else if (!phone.matches("[0-9]+")) {
                System.out.println("Phone number should contain only digits. Please try again.");
            } else if (phone.length() != 10) {
                System.out.println("Phone number must be exactly 10 digits. Please try again.");
            } else {
                return phone;
            }
        }
    }

    static int readValidAge(String prompt) {
        int age;
        while (true) {
            try {
                System.out.print(prompt);
                age = Integer.parseInt(scanner.nextLine().trim());
                if (age < 1 || age > 120) {
                    System.out.println("Age must be between 1 and 120. Please try again.");
                } else {
                    return age;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid age.");
            }
        }
    }

    static LocalDateTime readValidDateTime(String prompt) {
        LocalDateTime dateTime;
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("Date & Time cannot be empty. Please try again.");
                    continue;
                }
                dateTime = LocalDateTime.parse(input, formatter);
                return dateTime;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid format. Please use: yyyy-MM-dd HH:mm (e.g., 2025-12-25 14:30)");
            }
        }
    }

    static String readValidId(String prompt, String idType) {
        String id;
        while (true) {
            System.out.print(prompt);
            id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println(idType + " ID cannot be empty. Please try again.");
            } else if (!id.matches("[A-Za-z0-9]+")) {
                System.out.println(idType + " ID should contain only letters and numbers. Please try again.");
            } else if (id.length() < 2) {
                System.out.println(idType + " ID must be at least 2 characters long. Please try again.");
            } else {
                return id;
            }
        }
    }

    static void adminLogin() {
        System.out.println("\n--- Admin Login ---");
        String id = readValidId("Enter Admin ID: ", "Admin");
        String email = readValidEmail("Enter Email: ");
        
        try {
            Admin admin = system.getAdminByIdAndEmail(id, email);
            admin.displayDashboard();
            adminMenu(admin);
        } catch (InvalidUserException e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    static void doctorLogin() {
        System.out.println("\n--- Doctor Login ---");
        String id = readValidId("Enter Doctor ID: ", "Doctor");
        String email = readValidEmail("Enter Email: ");
        
        try {
            Doctor doctor = system.getDoctorByIdAndEmail(id, email);
            doctor.displayDashboard();
            doctorMenu(doctor);
        } catch (InvalidUserException e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    static void patientLogin() {
        System.out.println("\n--- Patient Login ---");
        String id = readValidId("Enter Patient ID: ", "Patient");
        String email = readValidEmail("Enter Email: ");
        
        try {
            Patient patient = system.getPatientByIdAndEmail(id, email);
            patient.displayDashboard();
            patientMenu(patient);
        } catch (InvalidUserException e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    static void registerAdmin() {
        System.out.println("\n--- Register Admin ---");
        String id = readValidId("Enter Admin ID: ", "Admin");
        String name = readValidName("Enter Name: ");
        String email = readValidEmail("Enter Email: ");
        
        try {
            Admin admin = new Admin(id, name, email);
            system.registerAdmin(admin);
            admin.displayDashboard();
            System.out.println("Admin registered successfully!");
        } catch (InvalidUserException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    static void registerPatient() {
        System.out.println("\n--- Register Patient ---");
        String id = readValidId("Enter Patient ID: ", "Patient");
        String name = readValidName("Enter Name: ");
        String email = readValidEmail("Enter Email: ");
        int age = readValidAge("Enter Age: ");
        String phone = readValidPhone("Enter Phone Number: ");
        
        try {
            Patient patient = new Patient(id, name, email, age, phone);
            system.registerPatient(patient);
            patient.displayDashboard();
            System.out.println("Patient registered successfully!");
        } catch (InvalidUserException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    static void registerDoctor() {
        System.out.println("\n--- Register Doctor ---");
        String id = readValidId("Enter Doctor ID: ", "Doctor");
        String name = readValidName("Enter Name: ");
        String email = readValidEmail("Enter Email: ");
        String spec = readNonEmptyString("Enter Specialization: ");
        String phone = readValidPhone("Enter Phone Number: ");
        
        try {
            Doctor doctor = new Doctor(id, name, email, spec, phone);
            system.addDoctor(doctor);
            doctor.displayDashboard();
            System.out.println("Doctor registered successfully!");
        } catch (InvalidUserException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    static void adminMenu(Admin admin) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. View All Doctors");
            System.out.println("2. Register Doctor");
            System.out.println("3. Remove Doctor");
            System.out.println("4. Logout");
            System.out.print("Choice: ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1: viewAllDoctors(); break;
                    case 2: registerDoctor(); break;
                    case 3: removeDoctor(); break;
                    case 4: loggedIn = false; System.out.println("Logged out!"); break;
                    default: System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number");
            } catch (InvalidUserException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void doctorMenu(Doctor doctor) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n=== DOCTOR MENU ===");
            System.out.println("1. View My Appointments");
            System.out.println("2. Add Prescription");
            System.out.println("3. Logout");
            System.out.print("Choice: ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1: viewDoctorAppointments(doctor.getDoctorId()); break;
                    case 2: addPrescription(); break;
                    case 3: loggedIn = false; System.out.println("Logged out!"); break;
                    default: System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number");
            } catch (InvalidUserException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void patientMenu(Patient patient) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n=== PATIENT MENU ===");
            System.out.println("1. Book Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. View My Appointments");
            System.out.println("4. View My Prescriptions");
            System.out.println("5. View All Doctors");
            System.out.println("6. Logout");
            System.out.print("Choice: ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1: bookAppointment(patient.getPatientId()); break;
                    case 2: cancelAppointment(patient.getPatientId()); break;
                    case 3: viewPatientAppointments(patient.getPatientId()); break;
                    case 4: viewPrescriptions(patient.getPatientId()); break;
                    case 5: viewAllDoctors(); break;
                    case 6: loggedIn = false; System.out.println("Logged out!"); break;
                    default: System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number");
            } catch (AppointmentNotFoundException | DoctorNotAvailableException | InvalidUserException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void viewAllDoctors() {
        System.out.println("\n--- All Doctors ---");
        List<Doctor> doctors = system.getAllDoctors();
        if (doctors.isEmpty()) {
            System.out.println("No doctors registered.");
        } else {
            doctors.forEach(System.out::println);
        }
    }

    static void removeDoctor() {
        String id = readValidId("Enter Doctor ID to remove: ", "Doctor");
        try {
            system.removeDoctor(id);
            System.out.println("Doctor removed successfully!");
        } catch (InvalidUserException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void bookAppointment(String patientId) {
        System.out.println("\n--- Book Appointment ---");
        String id = readValidId("Enter Appointment ID: ", "Appointment");
        String doctorId = readValidId("Enter Doctor ID: ", "Doctor");
        LocalDateTime dateTime = readValidDateTime("Enter Date & Time (yyyy-MM-dd HH:mm): ");
        
        try {
            Appointment apt = new Appointment(id, patientId, doctorId, dateTime);
            system.bookAppointment(apt);
            System.out.println("Appointment booked successfully!");
        } catch (AppointmentNotFoundException e) {
            System.out.println( e.getMessage());
        } catch (DoctorNotAvailableException e) {
            System.out.println( e.getMessage());
        } catch (InvalidUserException e) {
            System.out.println(e.getMessage());
        }
    }

    static void cancelAppointment(String patientId) {
        String id = readValidId("Enter Appointment ID to cancel: ", "Appointment");
        try {
            system.cancelAppointment(id, patientId);
            System.out.println("Appointment cancelled successfully!");
        } catch (AppointmentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    static void viewPatientAppointments(String patientId) {
        System.out.println("\n--- My Appointments ---");
        List<Appointment> appointments = system.getPatientAppointments(patientId);
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            appointments.forEach(System.out::println);
        }
    }

    static void viewDoctorAppointments(String doctorId) {
        System.out.println("\n--- My Appointments ---");
        List<Appointment> appointments = system.getDoctorAppointments(doctorId);
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            appointments.forEach(System.out::println);
        }
    }

    static void addPrescription() {
        System.out.println("\n--- Add Prescription ---");
        String id = readValidId("Enter Prescription ID: ", "Prescription");
        String patientId = readValidId("Enter Patient ID: ", "Patient");
        String doctorId = readValidId("Enter Doctor ID: ", "Doctor");
        String medicines = readNonEmptyString("Enter Medicines: ");
        
        try {
            Prescription rx = new Prescription(id, patientId, doctorId, medicines);
            system.addPrescription(rx);
            System.out.println("Prescription added successfully!");
        } catch (InvalidUserException e) {
            System.out.println(e.getMessage());
        }
    }

    static void viewPrescriptions(String patientId) {
        System.out.println("\n--- My Prescriptions ---");
        List<Prescription> prescriptions = system.getPatientPrescriptions(patientId);
        if (prescriptions.isEmpty()) {
            System.out.println("No prescriptions found.");
        } else {
            prescriptions.forEach(System.out::println);
        }
    }
}