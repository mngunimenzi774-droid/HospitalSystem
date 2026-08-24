/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

/**
 *
 * @author Bonginkosi Mnguni
 */
public class Inpatient extends Patient {

    private String admissionDate;

    // Constructor calling superclass constructor
    public Inpatient(String patientId, String firstName, String lastName,
                     int age, String gender, String medicalCondition,
                     String admissionDate) {

        super(patientId, firstName, lastName, age, gender,
                medicalCondition, PatientCategory.INPATIENT);

        this.admissionDate = admissionDate;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    // Method overriding
    @Override
    public String getPatientType() {
        return "Inpatient";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Admission Date: " + admissionDate;
    }
} 
    

