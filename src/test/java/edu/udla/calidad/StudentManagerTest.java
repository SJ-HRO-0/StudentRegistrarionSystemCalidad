package edu.udla.calidad;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class StudentManagerTest {
    @Test
    void shouldCreateStudentManager() {
        StudentManager studentManager = new StudentManager();
        assertNotNull(studentManager);
    }
}
