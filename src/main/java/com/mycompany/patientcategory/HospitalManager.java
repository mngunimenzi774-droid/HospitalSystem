/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;
import java.util.ArrayList;

public class HospitalManager {

    private ArrayList<Patient> patients;
    private Bed[][] beds;

    private static final int ROWS = 4;
    private static final int COLUMNS = 5;

    public HospitalManager() {

        patients = new ArrayList<>();
        beds = new Bed[ROWS][COLUMNS];

        int bedNumber = 1;

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                String bedId = String.format("B%02d", bedNumber);

                beds[row][column] = new Bed(bedId);

                bedNumber++;
            }
        }
    }

    // =========================
    // PATIENT MANAGEMENT
    // =========================

    public boolean registerPatient(Patient patient) {

        if (findPatient(patient.getPatientId()) != null) {
            return false;
        }

        patients.add(patient);

        return true;
    }

    public Patient findPatient(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }

        return null;
    }

    public boolean deletePatient(String patientId) {

        Patient patient = findPatient(patientId);

        if (patient == null) {
            return false;
        }

        // Release any bed occupied by the patient
        releaseBed(patientId);

        patients.remove(patient);

        return true;
    }

    public boolean updatePatient(String patientId,
                                 String firstName,
                                 String lastName,
                                 int age,
                                 String gender,
                                 String medicalCondition,
                                 PatientCategory category) {

        Patient patient = findPatient(patientId);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);
        patient.setCategory(category);

        return true;
    }

    public void displayAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        System.out.println("\n========== REGISTERED PATIENTS ==========");

        for (Patient patient : patients) {
            System.out.println(patient);
        }

        System.out.println("=========================================");
    }

    // =========================
    // BED MANAGEMENT
    // =========================

    public boolean allocateBed(String patientId) {

        Patient patient = findPatient(patientId);

        if (patient == null) {
            System.out.println("Patient not found.");
            return false;
        }

        // Only inpatients can receive a bed
        if (patient.getCategory() != PatientCategory.INPATIENT) {
            System.out.println("Only inpatients may be allocated a bed.");
            return false;
        }

        // Check if patient already has a bed
        if (getBedForPatient(patientId) != null) {
            System.out.println("Patient already has a bed.");
            return false;
        }

        // Find available bed
        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                if (beds[row][column].isAvailable()) {

                    beds[row][column].allocateBed(patient);

                    System.out.println(
                            "Bed " + beds[row][column].getBedId()
                                    + " allocated to "
                                    + patient.getFirstName()
                                    + " " + patient.getLastName()
                    );

                    return true;
                }
            }
        }

        System.out.println("No beds are available.");

        return false;
    }

    public boolean releaseBed(String patientId) {

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                Bed bed = beds[row][column];

                if (!bed.isAvailable()
                        && bed.getPatient().getPatientId()
                        .equalsIgnoreCase(patientId)) {

                    bed.releaseBed();

                    System.out.println("Bed released successfully.");

                    return true;
                }
            }
        }

        return false;
    }

    public Bed getBedForPatient(String patientId) {

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                Bed bed = beds[row][column];

                if (!bed.isAvailable()
                        && bed.getPatient().getPatientId()
                        .equalsIgnoreCase(patientId)) {

                    return bed;
                }
            }
        }

        return null;
    }

    // =========================
    // BED REPORTS
    // =========================

    public void displayWardLayout() {

        System.out.println("\n========== WARD LAYOUT ==========");

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                Bed bed = beds[row][column];

                if (bed.isAvailable()) {
                    System.out.print(
                            "[" + bed.getBedId() + " Available] "
                    );
                } else {
                    System.out.print(
                            "[" + bed.getBedId() + " Occupied] "
                    );
                }
            }

            System.out.println();
        }

        System.out.println("=================================");
    }

    public void displayAvailableBeds() {

        System.out.println("\n========== AVAILABLE BEDS ==========");

        boolean found = false;

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                if (beds[row][column].isAvailable()) {

                    System.out.println(
                            beds[row][column].getBedId()
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No available beds.");
        }
    }

    public void displayOccupiedBeds() {

        System.out.println("\n========== OCCUPIED BEDS ==========");

        boolean found = false;

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                Bed bed = beds[row][column];

                if (!bed.isAvailable()) {

                    System.out.println(
                            bed.getBedId()
                                    + " - "
                                    + bed.getPatient().getFirstName()
                                    + " "
                                    + bed.getPatient().getLastName()
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No occupied beds.");
        }
    }

    // =========================
    // REPORTS
    // =========================

    public int getTotalPatients() {
        return patients.size();
    }

    public int getOccupiedBeds() {

        int count = 0;

        for (int row = 0; row < ROWS; row++) {

            for (int column = 0; column < COLUMNS; column++) {

                if (!beds[row][column].isAvailable()) {
                    count++;
                }
            }
        }

        return count;
    }

    public int getAvailableBeds() {
        return 20 - getOccupiedBeds();
    }

    public double getOccupancyPercentage() {

        return (getOccupiedBeds() / 20.0) * 100;
    }

    public void displayReport() {

        System.out.println("\n========== WARD REPORT ==========");

        System.out.println(
                "Total registered patients: "
                        + getTotalPatients()
        );

        System.out.println(
                "Total occupied beds: "
                        + getOccupiedBeds()
        );

        System.out.println(
                "Total available beds: "
                        + getAvailableBeds()
        );

        System.out.println(
                "Ward occupancy: "
                        + String.format("%.2f",
                        getOccupancyPercentage())
                        + "%"
        );

        System.out.println("=================================");
    }
    public void displayMenu() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int choice;
        do {
            System.out.println("\n========== HOSPITAL MENU ==========");
            System.out.println("1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Display Ward Layout");
            System.out.println("4. Display Available Beds");
            System.out.println("5. Display Occupied Beds");
            System.out.println("6. Allocate Bed");
            System.out.println("7. Release Bed");
            System.out.println("8. Delete Patient");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Patient ID: ");
                    String id = scanner.nextLine();
                    System.out.print("First Name: ");
                    String fn = scanner.nextLine();
                    System.out.print("Last Name: ");
                    String ln = scanner.nextLine();
                    System.out.print("Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Gender: ");
                    String gender = scanner.nextLine();
                    System.out.print("Medical Condition: ");
                    String cond = scanner.nextLine();
                    System.out.print("Category (INPATIENT/OUTPATIENT/EMERGENCY): ");
                    String catStr = scanner.nextLine();
                    PatientCategory cat = PatientCategory.valueOf(catStr.toUpperCase());
                    
                    Patient p;
                    if (cat == PatientCategory.INPATIENT) {
                        p = new Inpatient(id, fn, ln, age, gender, cond, cat.toString());
                    } else {
                        p = new Patient(id, fn, ln, age, gender, cond, cat);
                    }
                    if (registerPatient(p)) System.out.println("Patient registered.");
                    else System.out.println("Patient ID already exists!");
                    break;
                case 2: displayAllPatients(); break;
                case 3: displayWardLayout(); break;
                case 4: displayAvailableBeds(); break;
                case 5: displayOccupiedBeds(); break;
                case 6:
                    System.out.print("Enter Patient ID to allocate: ");
                    allocateBed(scanner.nextLine());
                    break;
                case 7:
                    System.out.print("Enter Patient ID to release: ");
                    releaseBed(scanner.nextLine());
                    break;
                case 8:
                    System.out.print("Enter Patient ID to delete: ");
                    deletePatient(scanner.nextLine());
                    break;
                case 9: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice");
            }
        } while (choice != 9);
        scanner.close();
    }
    public java.util.ArrayList<Patient> getPatients() {
        return patients;
    }

    public void sortPatientsBySurname() {
        patients.sort((p1, p2) -> p1.getLastName().compareToIgnoreCase(p2.getLastName()));
    }

    public void sortPatientsById() {
        patients.sort((p1, p2) -> p1.getPatientId().compareToIgnoreCase(p2.getPatientId()));
    }
}

