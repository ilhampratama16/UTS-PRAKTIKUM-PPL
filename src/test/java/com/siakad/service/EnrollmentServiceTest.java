package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock private StudentRepository studentRepository;
    @Mock private CourseRepository courseRepository;
    @Mock private NotificationService notificationService;
    @Mock private GradeCalculator gradeCalculator;

    @InjectMocks private EnrollmentService enrollmentService;

    private static final String STUDENT_ID = "S001";
    private static final String COURSE_CODE = "MK01";
    private Student validStudent;
    private Course validCourse;

    @BeforeEach
    void setUp() {
        // HARUS 7 PARAMETER UNTUK Student
        validStudent = new Student(STUDENT_ID, "Budi", "budi@mail.com", "Informatika", 5, 3.5, "ACTIVE");

        // HARUS 6 PARAMETER UNTUK Course
        validCourse = new Course(COURSE_CODE, "Pemrograman Lanjut", 3, 50, 49, "Dr. Andi");
    }

    // --- enrollCourse Tests (Mencakup Semua Exceptions dan Success Path) ---

    @Test
    void enrollCourse_01_Success_ShouldIncrementCountAndSendEmail() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(courseRepository.findByCourseCode(COURSE_CODE)).thenReturn(validCourse);
        when(courseRepository.isPrerequisiteMet(STUDENT_ID, COURSE_CODE)).thenReturn(true);

        enrollmentService.enrollCourse(STUDENT_ID, COURSE_CODE);

        // Verifikasi bahwa update dan notifikasi dipanggil
        verify(courseRepository, times(1)).update(validCourse);
        verify(notificationService, times(1)).sendEmail(anyString(), anyString(), anyString());
    }

    @Test
    void enrollCourse_02_MahasiswaTidakDitemukan_ThrowStudentNotFoundException() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () -> enrollmentService.enrollCourse(STUDENT_ID, COURSE_CODE));
    }

    @Test
    void enrollCourse_03_MahasiswaDiSuspend_ThrowEnrollmentException() {
        validStudent.setAcademicStatus("SUSPENDED");
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        assertThrows(EnrollmentException.class, () -> enrollmentService.enrollCourse(STUDENT_ID, COURSE_CODE));
    }

    @Test
    void enrollCourse_04_MataKuliahTidakDitemukan_ThrowCourseNotFoundException() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(courseRepository.findByCourseCode(COURSE_CODE)).thenReturn(null);
        assertThrows(CourseNotFoundException.class, () -> enrollmentService.enrollCourse(STUDENT_ID, COURSE_CODE));
    }

    @Test
    void enrollCourse_05_MataKuliahPenuh_ThrowCourseFullException() {
        validCourse.setEnrolledCount(validCourse.getCapacity()); // Membuat Matkul penuh
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(courseRepository.findByCourseCode(COURSE_CODE)).thenReturn(validCourse);
        assertThrows(CourseFullException.class, () -> enrollmentService.enrollCourse(STUDENT_ID, COURSE_CODE));
    }

    @Test
    void enrollCourse_06_PrasyaratBelumTerpenuhi_ThrowPrerequisiteNotMetException() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(courseRepository.findByCourseCode(COURSE_CODE)).thenReturn(validCourse);
        when(courseRepository.isPrerequisiteMet(STUDENT_ID, COURSE_CODE)).thenReturn(false);
        assertThrows(PrerequisiteNotMetException.class, () -> enrollmentService.enrollCourse(STUDENT_ID, COURSE_CODE));
    }

    // --- dropCourse Tests (Mencakup Semua Exceptions dan Success Path) ---

    @Test
    void dropCourse_07_MahasiswaTidakDitemukan_ThrowStudentNotFoundException() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () -> enrollmentService.dropCourse(STUDENT_ID, COURSE_CODE));
    }

    @Test
    void dropCourse_08_MataKuliahTidakDitemukan_ThrowCourseNotFoundException() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(courseRepository.findByCourseCode(COURSE_CODE)).thenReturn(null);
        assertThrows(CourseNotFoundException.class, () -> enrollmentService.dropCourse(STUDENT_ID, COURSE_CODE));
    }

    @Test
    void dropCourse_09_Sukses_ShouldReduceCountAndSendEmail() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(courseRepository.findByCourseCode(COURSE_CODE)).thenReturn(validCourse);

        enrollmentService.dropCourse(STUDENT_ID, COURSE_CODE);

        // Memverifikasi pengurangan count dan pemanggilan update/notifikasi
        verify(courseRepository, times(1)).update(validCourse);
        verify(notificationService, times(1)).sendEmail(anyString(), anyString(), anyString());
    }

    // --- validateCreditLimit Tests ---

    @Test
    void validateCreditLimit_10_SKSSamaDenganBatas_ShouldBeTrue() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(gradeCalculator.calculateMaxCredits(validStudent.getGpa())).thenReturn(24);
        assertTrue(enrollmentService.validateCreditLimit(STUDENT_ID, 24)); // Batas pas
    }

    @Test
    void validateCreditLimit_11_SKSMelebihiBatas_ShouldBeFalse() {
        when(studentRepository.findById(STUDENT_ID)).thenReturn(validStudent);
        when(gradeCalculator.calculateMaxCredits(validStudent.getGpa())).thenReturn(20);
        assertFalse(enrollmentService.validateCreditLimit(STUDENT_ID, 21)); // Melebihi batas
    }
}