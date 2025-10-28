package com.siakad.service;

import com.siakad.model.CourseGrade; // <-- HARUS MENGIMPOR MODEL INI
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk GradeCalculator.
 * CATATAN: Menggunakan com.siakad.model.CourseGrade.
 */
class GradeCalculatorTest {

    private GradeCalculator calculator;

    // KODE NESTED CLASS CourseGrade YANG LAMA (private static class CourseGrade {...})
    // TELAH DIHAPUS DI SINI UNTUK MENGHILANGKAN ERROR KOMPILASI

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    // --- calculateGPA Tests ---

    @Test
    void calculateGPA_01_SuccessCase_Rounding() {
        // KOREKSI: Menggunakan constructor 3 parameter dari com.siakad.model.CourseGrade: (Code, Credits, GradePoint)
        List<CourseGrade> grades = List.of(
                new CourseGrade("MK01", 1, 4.0),
                new CourseGrade("MK02", 1, 3.2)
        );
        assertEquals(3.60, calculator.calculateGPA(grades));
    }

    @Test
    void calculateGPA_02_NegativeCase_InvalidGradePoint_ThrowsException() {
        // KOREKSI: Menggunakan constructor 3 parameter
        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateGPA(List.of(new CourseGrade("MK99", 3, 4.01))));
    }

    @Test
    void calculateGPA_03_BoundaryCase_TotalCreditsZero() {
        // KOREKSI: Menggunakan constructor 3 parameter
        List<CourseGrade> grades = List.of(new CourseGrade("MK00", 0, 4.0));
        assertEquals(0.0, calculator.calculateGPA(grades));
    }


    // --- determineAcademicStatus Tests (Mencakup Semua Batas) ---

    @Test
    void determineStatus_04_Semester1_2_Boundary() {
        // ACTIVE vs PROBATION (Batas 2.0)
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.0, 2));
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.99, 1));
    }

    @Test
    void determineStatus_05_Semester3_4_Boundary() {
        // ACTIVE (>= 2.25), PROBATION (>= 2.0), SUSPENDED (< 2.0)
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.25, 4));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.24, 3));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 4));
    }

    @Test
    void determineStatus_06_Semester5Plus_Boundary() {
        // ACTIVE (>= 2.5), PROBATION (>= 2.0), SUSPENDED (< 2.0)
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 5));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.49, 6));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 7));
    }

    // --- calculateMaxCredits Tests (Mencakup Semua Batas) ---

    @Test
    void calculateMaxCredits_07_Boundary_GPA300_ShouldBe24() {
        // GPA >= 3.0
        assertEquals(24, calculator.calculateMaxCredits(3.0));
        assertEquals(24, calculator.calculateMaxCredits(4.0)); // Di atas batas
    }

    @Test
    void calculateMaxCredits_08_Boundary_GPA250_ShouldBe21() {
        // GPA 2.5 - 2.99
        assertEquals(21, calculator.calculateMaxCredits(2.5));
        assertEquals(21, calculator.calculateMaxCredits(2.99));
    }

    @Test
    void calculateMaxCredits_09_Boundary_GPA200_ShouldBe18() {
        // GPA 2.0 - 2.49
        assertEquals(18, calculator.calculateMaxCredits(2.49));
        assertEquals(18, calculator.calculateMaxCredits(2.0));
    }

    @Test
    void calculateMaxCredits_10_Boundary_GPALessThan200_ShouldBe15() {
        // GPA < 2.0
        assertEquals(15, calculator.calculateMaxCredits(1.99));
        assertEquals(15, calculator.calculateMaxCredits(0.0));
    }
}