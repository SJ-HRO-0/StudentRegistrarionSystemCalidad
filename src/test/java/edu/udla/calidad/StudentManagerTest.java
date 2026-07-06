package edu.udla.calidad;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StudentManagerTest {
    private StudentManager studentManager;

    @BeforeEach
    void setUp() {
        studentManager = new StudentManager();
    }

    @Test
    void shouldCreateStudentManager() {
        assertNotNull(studentManager);
    }

    @Test
    void shouldAddStudent() {
        studentManager.addStudent("Alice", 90.0);
        assertEquals(1, studentManager.getStudentCount());
    }

    @Test
    void shouldAddMultipleStudents() {
        studentManager.addStudent("Alice", 90.0);
        studentManager.addStudent("Bob", 85.0);
        assertEquals(2, studentManager.getStudentCount());
    }

    @Test
    void shouldNotAddNullName() {
        assertThrows(IllegalArgumentException.class, () -> {
            studentManager.addStudent(null, 90.0);
        });
    }

    @Test
    void shouldNotAddEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> {
            studentManager.addStudent("   ", 90.0);
        });
    }

    @Test
    void shouldNotAddNegativeGrade() {
        assertThrows(IllegalArgumentException.class, () -> {
            studentManager.addStudent("Charlie", -5.0);
        });
    }

    @Test
    void shouldNotAddGradeGreaterThan100() {
        assertThrows(IllegalArgumentException.class, () -> {
            studentManager.addStudent("Diana", 105.0);
        });
    }

    @Test
    void shouldListStudents() {
        studentManager.addStudent("Alice", 90.0);
        studentManager.addStudent("Bob", 85.0);
        
        List<Student> students = studentManager.listStudents();
        
        assertNotNull(students);
        assertEquals(2, students.size());
        assertEquals("Alice", students.get(0).getName());
        assertEquals("Bob", students.get(1).getName());
    }

    @Test
    void shouldGetStudentByName() {
        studentManager.addStudent("Alice", 90.0);
        
        Optional<Student> student = studentManager.getStudentByName("Alice");
        
        assertTrue(student.isPresent());
        assertEquals("Alice", student.get().getName());
        assertEquals(90.0, student.get().getGrade());
    }

    @Test
    void shouldGetStudentByNameCaseInsensitive() {
        studentManager.addStudent("Alice", 90.0);
        
        Optional<Student> student = studentManager.getStudentByName("alice");
        
        assertTrue(student.isPresent());
        assertEquals("Alice", student.get().getName());
    }

    @Test
    void shouldReturnEmptyWhenStudentNotFound() {
        studentManager.addStudent("Alice", 90.0);
        
        Optional<Student> student = studentManager.getStudentByName("Bob");
        
        assertFalse(student.isPresent());
    }

    @Test
    void shouldRemoveStudent() {
        studentManager.addStudent("Alice", 90.0);
        studentManager.addStudent("Bob", 85.0);
        
        boolean removed = studentManager.removeStudent("Alice");
        
        assertTrue(removed);
        assertEquals(1, studentManager.getStudentCount());
        assertFalse(studentManager.getStudentByName("Alice").isPresent());
    }

    @Test
    void shouldReturnFalseWhenRemovingNonExistentStudent() {
        studentManager.addStudent("Alice", 90.0);
        
        boolean removed = studentManager.removeStudent("Bob");
        
        assertFalse(removed);
        assertEquals(1, studentManager.getStudentCount());
    }

    @Test
    void shouldCalculateAverageGrade() {
        studentManager.addStudent("Alice", 90.0);
        studentManager.addStudent("Bob", 80.0);
        studentManager.addStudent("Charlie", 100.0);
        
        double average = studentManager.calculateAverageGrade();
        
        assertEquals(90.0, average);
    }

    @Test
    void shouldReturnZeroAverageWhenNoStudents() {
        double average = studentManager.calculateAverageGrade();
        
        assertEquals(0.0, average);
    }

    @Test
    void shouldReturnEmptyListWhenNoStudents() {
        List<Student> students = studentManager.listStudents();
        
        assertNotNull(students);
        assertTrue(students.isEmpty());
    }

    @Test
    void shouldAcceptGradeAtBoundary0() {
        studentManager.addStudent("Alice", 0.0);
        assertEquals(1, studentManager.getStudentCount());
    }

    @Test
    void shouldAcceptGradeAtBoundary100() {
        studentManager.addStudent("Bob", 100.0);
        assertEquals(1, studentManager.getStudentCount());
    }
}
