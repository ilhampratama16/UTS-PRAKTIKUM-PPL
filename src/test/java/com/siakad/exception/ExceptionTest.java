package com.siakad.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test untuk memastikan Coverage 100% pada semua Exception Class
 */
class ExceptionTest {
    private static final String MESSAGE = "Test Exception Message";
    private static final Throwable CAUSE = new Throwable("Test Exception Cause");

    @Test
    @DisplayName("Test 1.1: StudentNotFoundException - Test Semua Constructors")
    void testStudentNotFoundException() {
        StudentNotFoundException ex1 = new StudentNotFoundException(MESSAGE);
        assertEquals(MESSAGE, ex1.getMessage());

        StudentNotFoundException ex2 = new StudentNotFoundException(MESSAGE, CAUSE);
        assertEquals(MESSAGE, ex2.getMessage());
        assertEquals(CAUSE, ex2.getCause());
    }

    @Test
    @DisplayName("Test 1.2: CourseNotFoundException - Test Semua Constructors")
    void testCourseNotFoundException() {
        CourseNotFoundException ex1 = new CourseNotFoundException(MESSAGE);
        assertEquals(MESSAGE, ex1.getMessage());

        CourseNotFoundException ex2 = new CourseNotFoundException(MESSAGE, CAUSE);
        assertEquals(MESSAGE, ex2.getMessage());
        assertEquals(CAUSE, ex2.getCause());
    }

    @Test
    @DisplayName("Test 1.3: CourseFullException - Test Semua Constructors")
    void testCourseFullException() {
        CourseFullException ex1 = new CourseFullException(MESSAGE);
        assertEquals(MESSAGE, ex1.getMessage());

        CourseFullException ex2 = new CourseFullException(MESSAGE, CAUSE);
        assertEquals(MESSAGE, ex2.getMessage());
        assertEquals(CAUSE, ex2.getCause());
    }

    @Test
    @DisplayName("Test 1.4: PrerequisiteNotMetException - Test Semua Constructors")
    void testPrerequisiteNotMetException() {
        PrerequisiteNotMetException ex1 = new PrerequisiteNotMetException(MESSAGE);
        assertEquals(MESSAGE, ex1.getMessage());

        PrerequisiteNotMetException ex2 = new PrerequisiteNotMetException(MESSAGE, CAUSE);
        assertEquals(MESSAGE, ex2.getMessage());
        assertEquals(CAUSE, ex2.getCause());
    }

    @Test
    @DisplayName("Test 1.5: EnrollmentException - Test Semua Constructors")
    void testEnrollmentException() {
        EnrollmentException ex1 = new EnrollmentException(MESSAGE);
        assertEquals(MESSAGE, ex1.getMessage());

        EnrollmentException ex2 = new EnrollmentException(MESSAGE, CAUSE);
        assertEquals(MESSAGE, ex2.getMessage());
        assertEquals(CAUSE, ex2.getCause());
    }
}