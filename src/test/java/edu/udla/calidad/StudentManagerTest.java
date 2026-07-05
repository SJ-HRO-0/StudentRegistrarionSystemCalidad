package edu.udla.calidad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class StudentManagerTest {
    @Test
    void shouldCreateStudentManager() {
        StudentManager studentManager = new StudentManager();
        assertNotNull(studentManager);
    }

    @Test
    void shouldAddStudent() {
        StudentManager studentManager = new StudentManager();
        studentManager.addStudent("Alice", 90.0);
        assertEquals(1, studentManager.getStudentCount());
    }

    @Test
    void shouldAddMultipleStudents() {
        StudentManager studentManager = new StudentManager();
        studentManager.addStudent("Alice", 90.0);
        studentManager.addStudent("Bob", 85.0);
        assertEquals(2, studentManager.getStudentCount());
    }
}
