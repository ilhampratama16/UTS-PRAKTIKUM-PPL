package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk class Student (Model).
 * Menguji Constructor, Getters, dan Setters untuk memastikan inisialisasi dan manipulasi data benar.
 */
class StudentTest {

    private Student student;
    private static final String ID = "S001";
    private static final String NAME = "Anya Forger";
    private static final String EMAIL = "anya@siakad.ac.id";
    private static final String MAJOR = "Psikologi";
    private static final int SEMESTER = 3;
    private static final double GPA = 3.85;
    private static final String STATUS = "ACTIVE";

    @BeforeEach
    void setUp() {
        // Inisialisasi Student dengan constructor 7 parameter
        student = new Student(ID, NAME, EMAIL, MAJOR, SEMESTER, GPA, STATUS);
    }

    // =================================================================
    // 1. Test Case untuk Constructors
    // =================================================================

    @Test
    void student_01_ConstructorFull_InitializationCheck() {
        // Memastikan semua field terinisialisasi dengan benar
        assertEquals(ID, student.getStudentId());
        assertEquals(NAME, student.getName());
        assertEquals(EMAIL, student.getEmail());
        assertEquals(MAJOR, student.getMajor());
        assertEquals(SEMESTER, student.getSemester());
        assertEquals(GPA, student.getGpa());
        assertEquals(STATUS, student.getAcademicStatus());
    }

    @Test
    void student_02_ConstructorNoArg_InitializationCheck() {
        Student emptyStudent = new Student();
        // Memastikan objek terbuat tanpa melempar error (meskipun field akan null/zero)
        assertNotNull(emptyStudent);
        assertNull(emptyStudent.getStudentId());
        assertEquals(0.0, emptyStudent.getGpa()); // Default value untuk double
    }

    // =================================================================
    // 2. Test Case untuk Getters dan Setters
    // =================================================================

    @Test
    void student_03_SetStudentId_ShouldUpdateValue() {
        String newId = "S999";
        student.setStudentId(newId);
        assertEquals(newId, student.getStudentId());
    }

    @Test
    void student_04_SetNameAndEmail_ShouldUpdateValues() {
        String newName = "Loid Forger";
        String newEmail = "loid@siakad.ac.id";

        student.setName(newName);
        student.setEmail(newEmail);

        assertEquals(newName, student.getName());
        assertEquals(newEmail, student.getEmail());
    }

    @Test
    void student_05_SetMajorAndSemester_ShouldUpdateValues() {
        String newMajor = "Ilmu Politik";
        int newSemester = 7;

        student.setMajor(newMajor);
        student.setSemester(newSemester);

        assertEquals(newMajor, student.getMajor());
        assertEquals(newSemester, student.getSemester());
    }

    @Test
    void student_06_SetGpaAndStatus_ShouldUpdateValues() {
        double newGpa = 2.05;
        String newStatus = "PROBATION";

        student.setGpa(newGpa);
        student.setAcademicStatus(newStatus);

        assertEquals(newGpa, student.getGpa());
        assertEquals(newStatus, student.getAcademicStatus());
    }
}