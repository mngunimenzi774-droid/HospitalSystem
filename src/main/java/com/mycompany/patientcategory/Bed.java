/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientcategory;

/**
 *
 * @author Bonginkosi Mnguni
 */
public class Bed {

    private String bedId;
    private Patient patient;

    public Bed(String bedId) {
        this.bedId = bedId;
        this.patient = null;
    }

    public String getBedId() {
        return bedId;
    }

    public Patient getPatient() {
        return patient;
    }

    public boolean isAvailable() {
        return patient == null;
    }

    public void allocateBed(Patient patient) {
        this.patient = patient;
    }

    public void releaseBed() {
        this.patient = null;
    }

    @Override
    public String toString() {

        if (isAvailable()) {
            return bedId + " - Available";
        }

        return bedId + " - Occupied by "
                + patient.getFirstName() + " "
                + patient.getLastName()
                + " (" + patient.getPatientId() + ")";
    }
} 
    

