package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk class Course (Model).
 * Menguji Constructor, Getters, Setters, dan method spesifik (addPrerequisite).
 */
class CourseTest {

    private Course course;
    private static final String COURSE_CODE = "MK01";
    private static final String COURSE_NAME = "Pemrograman Java";
    private static final int CREDITS = 3;
    private static final int CAPACITY = 50;
    private static final int ENROLLED_COUNT = 45;
    private static final String LECTURER = "Dr. Andi";

    @BeforeEach
    void setUp() {
        // Menginisialisasi Course menggunakan constructor 6 parameter
        course = new Course(COURSE_CODE, COURSE_NAME, CREDITS, CAPACITY, ENROLLED_COUNT, LECTURER);
    }

    // =================================================================
    // 1. Test Case untuk Constructors
    // =================================================================

    @Test
    void course_01_ConstructorFull_InitializationCheck() {
        // Memastikan semua field terinisialisasi
        assertEquals(COURSE_CODE, course.getCourseCode());
        assertEquals(LECTURER, course.getLecturer());
        assertNotNull(course.getPrerequisites(), "Prerequisites list tidak boleh null");
        assertTrue(course.getPrerequisites().isEmpty(), "Prerequisites harus kosong");
    }

    @Test
    void course_02_ConstructorNoArg_InitializationCheck() {
        Course emptyCourse = new Course();
        // Memastikan list prerequisites terinisialisasi
        assertNotNull(emptyCourse.getPrerequisites());
    }

    // =================================================================
    // 2. Test Case untuk Getters dan Setters
    // =================================================================

    @Test
    void course_03_SettersAndGetters_ShouldWorkCorrectly() {
        // Test semua setters dan getters
        String newCode = "MK02";
        course.setCourseCode(newCode);
        assertEquals(newCode, course.getCourseCode());

        int newCredits = 4;
        course.setCredits(newCredits);
        assertEquals(newCredits, course.getCredits());

        String newLecturer = "Prof. Budi";
        course.setLecturer(newLecturer);
        assertEquals(newLecturer, course.getLecturer());
    }

    // =================================================================
    // 3. Test Case untuk Prasyarat
    // =================================================================

    @Test
    void course_04_AddPrerequisite_ShouldAddToList() {
        String prereq1 = "MK_PRASYARAT";
        course.addPrerequisite(prereq1);

        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains(prereq1));
    }

    @Test
    void course_05_SetPrerequisites_ShouldReplaceList() {
        List<String> newPrereqs = List.of("MK_A", "MK_B");
        course.setPrerequisites(newPrereqs);

        assertEquals(2, course.getPrerequisites().size());
        assertEquals("MK_A", course.getPrerequisites().get(0));
    }

    @Test
    void course_06_AddPrerequisite_ToNullList_ShouldInitializeAndAdd() {
        // Menguji robustness: Jika list diset null (menguji if (this.prerequisites == null))
        course.setPrerequisites(null);
        String prereq = "MK_ROBUST";

        course.addPrerequisite(prereq);

        assertNotNull(course.getPrerequisites(), "List harus diinisialisasi lagi jika null");
        assertEquals(1, course.getPrerequisites().size());
    }
}