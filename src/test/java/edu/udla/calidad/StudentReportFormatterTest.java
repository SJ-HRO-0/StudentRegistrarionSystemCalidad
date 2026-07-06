package edu.udla.calidad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StudentReportFormatterTest {
    @Test
    void shouldFormatStudentList() {
        StudentManager studentManager = new StudentManager();
        StudentReportFormatter formatter = new StudentReportFormatter();

        studentManager.addStudent("Ana Perez", 95.5);

        String report = formatter.formatStudents(studentManager.listStudents());

        assertTrue(report.contains("Ana Perez"));
        assertTrue(report.contains("95.5"));
    }

    @Test
    void shouldShowMessageWhenThereAreNoStudents() {
        StudentReportFormatter formatter = new StudentReportFormatter();

        String report = formatter.formatStudents(null);

        assertEquals("No hay estudiantes registrados.", report);
    }
}