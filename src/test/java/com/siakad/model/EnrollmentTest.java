package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk class Enrollment (Model).
 * Menguji Constructor dan semua Getters/Setters.
 */
class EnrollmentTest {

    private Enrollment enrollment;
    private static final String ENROLLMENT_ID = "E2024001";
    private static final String STUDENT_ID = "S001";
    private static final String COURSE_CODE = "MK01";
    private static final LocalDateTime ENROLLMENT_DATE = LocalDateTime.of(2025, 8, 28, 10, 0);
    private static final String STATUS = "APPROVED";

    @BeforeEach
    void setUp() {
        // Inisialisasi Enrollment menggunakan constructor 5 parameter
        enrollment = new Enrollment(ENROLLMENT_ID, STUDENT_ID, COURSE_CODE, ENROLLMENT_DATE, STATUS);
    }

    // =================================================================
    // 1. Test Case untuk Constructors
    // =================================================================

    @Test
    void enrollment_01_ConstructorFull_InitializationCheck() {
        // Memastikan semua field terinisialisasi dengan benar
        assertEquals(ENROLLMENT_ID, enrollment.getEnrollmentId());
        assertEquals(STUDENT_ID, enrollment.getStudentId());
        assertEquals(COURSE_CODE, enrollment.getCourseCode());
        assertEquals(ENROLLMENT_DATE, enrollment.getEnrollmentDate());
        assertEquals(STATUS, enrollment.getStatus());
    }

    @Test
    void enrollment_02_ConstructorNoArg_InitializationCheck() {
        Enrollment emptyEnrollment = new Enrollment();
        // Memastikan objek terbuat dan field String/Object bernilai null
        assertNotNull(emptyEnrollment);
        assertNull(emptyEnrollment.getEnrollmentId());
    }

    // =================================================================
    // 2. Test Case untuk Getters dan Setters
    // =================================================================

    @Test
    void enrollment_03_SetEnrollmentId_ShouldUpdateValue() {
        String newId = "E2024999";
        enrollment.setEnrollmentId(newId);
        assertEquals(newId, enrollment.getEnrollmentId());
    }

    @Test
    void enrollment_04_SetStudentIdAndCourseCode_ShouldUpdateValues() {
        String newStudentId = "S999";
        String newCourseCode = "MK99";

        enrollment.setStudentId(newStudentId);
        enrollment.setCourseCode(newCourseCode);

        assertEquals(newStudentId, enrollment.getStudentId());
        assertEquals(newCourseCode, enrollment.getCourseCode());
    }

    @Test
    void enrollment_05_SetEnrollmentDate_ShouldUpdateValue() {
        LocalDateTime newDate = LocalDateTime.of(2026, 1, 1, 12, 30);
        enrollment.setEnrollmentDate(newDate);
        assertEquals(newDate, enrollment.getEnrollmentDate());
    }

    @Test
    void enrollment_06_SetStatus_ShouldUpdateValue() {
        String newStatus = "REJECTED";
        enrollment.setStatus(newStatus);
        assertEquals(newStatus, enrollment.getStatus());
    }
}