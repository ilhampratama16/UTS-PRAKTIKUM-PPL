package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk class CourseGrade (Model).
 * Menguji Constructor, Getters, dan Setters.
 */
class CourseGradeTest {

    private CourseGrade courseGrade;
    private static final String COURSE_CODE = "MK01";
    private static final int CREDITS = 3;
    private static final double GRADE_POINT = 3.5; // Contoh nilai B+

    @BeforeEach
    void setUp() {
        // Inisialisasi CourseGrade menggunakan constructor 3 parameter
        courseGrade = new CourseGrade(COURSE_CODE, CREDITS, GRADE_POINT);
    }

    // =================================================================
    // 1. Test Case untuk Constructors
    // =================================================================

    @Test
    void courseGrade_01_ConstructorFull_InitializationCheck() {
        // Memastikan semua field terinisialisasi dengan benar
        assertEquals(COURSE_CODE, courseGrade.getCourseCode(), "Kode mata kuliah harus sesuai.");
        assertEquals(CREDITS, courseGrade.getCredits(), "Jumlah SKS harus sesuai.");
        assertEquals(GRADE_POINT, courseGrade.getGradePoint(), "Nilai poin harus sesuai.");
    }

    @Test
    void courseGrade_02_ConstructorNoArg_InitializationCheck() {
        CourseGrade emptyCourseGrade = new CourseGrade();
        // Memastikan objek terbuat dan nilai default (null/zero)
        assertNotNull(emptyCourseGrade, "Objek tidak boleh null.");
        assertNull(emptyCourseGrade.getCourseCode(), "Kode mata kuliah harus null.");
        assertEquals(0, emptyCourseGrade.getCredits(), "SKS harus 0 secara default.");
        assertEquals(0.0, emptyCourseGrade.getGradePoint(), "Nilai poin harus 0.0 secara default.");
    }

    // =================================================================
    // 2. Test Case untuk Getters dan Setters
    // =================================================================

    @Test
    void courseGrade_03_SetCourseCode_ShouldUpdateValue() {
        String newCode = "MK99";
        courseGrade.setCourseCode(newCode);
        assertEquals(newCode, courseGrade.getCourseCode());
    }

    @Test
    void courseGrade_04_SetCredits_ShouldUpdateValue() {
        int newCredits = 4;
        courseGrade.setCredits(newCredits);
        assertEquals(newCredits, courseGrade.getCredits());
    }

    @Test
    void courseGrade_05_SetGradePoint_ShouldUpdateValue() {
        double newGradePoint = 4.0; // Nilai A
        courseGrade.setGradePoint(newGradePoint);
        assertEquals(newGradePoint, courseGrade.getGradePoint());
    }
}