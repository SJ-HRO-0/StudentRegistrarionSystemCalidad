package edu.udla.calidad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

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

        studentManager.addStudent("Ana Perez", 95.5);

        List<Student> students = studentManager.listStudents();
        assertEquals(1, students.size());
        assertEquals("Ana Perez", students.get(0).getName());
        assertEquals(95.5, students.get(0).getGrade());
    }

    @Test
    void shouldFindStudentByName() {
        StudentManager studentManager = new StudentManager();
        studentManager.addStudent("Ana Perez", 95.5);

        Optional<Student> student = studentManager.getStudentByName("ana perez");

        assertTrue(student.isPresent());
        assertEquals("Ana Perez", student.get().getName());
    }

    @Test
    void shouldReturnEmptyWhenStudentNameIsInvalid() {
        StudentManager studentManager = new StudentManager();

        Optional<Student> student = studentManager.getStudentByName(" ");

        assertTrue(student.isEmpty());
    }

    @Test
    void shouldRemoveStudentByName() {
        StudentManager studentManager = new StudentManager();
        studentManager.addStudent("Ana Perez", 95.5);

        boolean removed = studentManager.removeStudent("Ana Perez");

        assertTrue(removed);
        assertEquals(0, studentManager.getStudentCount());
    }

    @Test
    void shouldReturnFalseWhenRemovingInvalidStudentName() {
        StudentManager studentManager = new StudentManager();

        boolean removed = studentManager.removeStudent(" ");

        assertFalse(removed);
    }

    @Test
    void shouldCalculateAverageGrade() {
        StudentManager studentManager = new StudentManager();
        studentManager.addStudent("Ana Perez", 90.0);
        studentManager.addStudent("Luis Mora", 80.0);

        double averageGrade = studentManager.calculateAverageGrade();

        assertEquals(85.0, averageGrade);
    }

    @Test
    void shouldReturnZeroAverageWhenThereAreNoStudents() {
        StudentManager studentManager = new StudentManager();

        double averageGrade = studentManager.calculateAverageGrade();

        assertEquals(0.0, averageGrade);
    }

    @Test
    void shouldRejectInvalidStudentName() {
        StudentManager studentManager = new StudentManager();

        assertThrows(IllegalArgumentException.class, () -> studentManager.addStudent(" ", 80.0));
    }

    @Test
    void shouldRejectInvalidGrade() {
        StudentManager studentManager = new StudentManager();

        assertThrows(IllegalArgumentException.class, () -> studentManager.addStudent("Ana Perez", 101.0));
    }
}