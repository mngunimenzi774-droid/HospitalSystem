/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.patientcategory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private HospitalManager manager;

    @BeforeEach
    public void setUp() {
        manager = new HospitalManager();
    }

    private Patient createInpatient(String id, String surname) {
        return new Inpatient(id, "Test", surname, 30, "Male", "Flu","2025-01-01");
    }

    // 1. Register a patient
    @Test
    public void testRegisterPatient() {
        assertTrue(manager.registerPatient(createInpatient("P001", "Doe")));
        assertEquals(1, manager.getPatients().size());
    }

    // 2. Search for a patient
    @Test
    public void testSearchPatient() {
        manager.registerPatient(createInpatient("P001", "Doe"));
        Patient found = manager.findPatient("P001");
        assertNotNull(found);
        assertEquals("P001", found.getPatientId());
    }

    // 3. Delete a patient
    @Test
    public void testDeletePatient() {
        manager.registerPatient(createInpatient("P001", "Doe"));
        assertTrue(manager.deletePatient("P001"));
        assertNull(manager.findPatient("P001"));
    }

    // 4. Prevent duplicate Patient IDs [5 MARKS]
    @Test
    public void testPreventDuplicateIDs() {
        Patient p1 = createInpatient("P001", "Doe");
        Patient p2 = createInpatient("P001", "Smith");
        assertTrue(manager.registerPatient(p1));
        assertFalse(manager.registerPatient(p2));
        assertEquals(1, manager.getPatients().size());
    }

    // 5. Allocate a bed
    @Test
    public void testAllocateBed() {
        manager.registerPatient(createInpatient("P001", "Doe"));
        assertTrue(manager.allocateBed("P001"));
        assertNotNull(manager.getBedForPatient("P001"));
    }

    // 6. Release a bed
    @Test
    public void testReleaseBed() {
        manager.registerPatient(createInpatient("P001", "Doe"));
        manager.allocateBed("P001");
        assertTrue(manager.releaseBed("P001"));
        assertNull(manager.getBedForPatient("P001"));
    }

    // 7. Prevent allocating an occupied bed (allocate same patient twice)
    @Test
    public void testPreventAllocatingOccupiedBed() {
        manager.registerPatient(createInpatient("P001", "Doe"));
        manager.allocateBed("P001");
        assertFalse(manager.allocateBed("P001"), "Patient already has a bed");
    }

    // 8. Prevent bed allocation when all beds occupied
    @Test
    public void testPreventAllocationWhenFull() {
        for (int i = 1; i <= 20; i++) {
            String id = String.format("P%03d", i);
            manager.registerPatient(createInpatient(id, "Last" + i));
            manager.allocateBed(id);
        }
        manager.registerPatient(createInpatient("P021", "Extra"));
        assertFalse(manager.allocateBed("P021"), "Ward is full, should not allocate");
    }

    // 9. Sort patients by surname
    @Test
    public void testSortBySurname() {
        manager.registerPatient(createInpatient("P002", "Zebra"));
        manager.registerPatient(createInpatient("P001", "Apple"));
        manager.sortPatientsBySurname();
        assertEquals("Apple", manager.getPatients().get(0).getLastName());
    }

    // 10. Sort patients by ID
    @Test
    public void testSortById() {
        manager.registerPatient(createInpatient("P002", "Muzi"));
        manager.registerPatient(createInpatient("P001", "Menzi"));
        manager.sortPatientsById();
        assertEquals("P001", manager.getPatients().get(0).getPatientId());
    }
}