package edu.udla.calidad;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(String name, double grade) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
        }
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("La calificación debe estar entre 0 y 100.");
        }

        Student student = new Student(name, grade);
        students.add(student);
    }

    public List<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> getStudentByName(String studentName) {
        if (isInvalidName(studentName)) {
            return Optional.empty();
        }

        String normalizedName = studentName.trim();

        return students.stream()
                .filter(student -> student.getName().equalsIgnoreCase(normalizedName))
                .findFirst();
    }

    public boolean removeStudent(String studentName) {
        if (isInvalidName(studentName)) {
            return false;
        }

        String normalizedName = studentName.trim();

        return students.removeIf(student -> student.getName().equalsIgnoreCase(normalizedName));
    }

    public double calculateAverageGrade() {
        if (students.isEmpty()) {
            return 0.0;
        }

        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    public int getStudentCount() {
        return students.size();
    }

    private boolean isInvalidName(String studentName) {
        return studentName == null || studentName.trim().isEmpty();
    }
}