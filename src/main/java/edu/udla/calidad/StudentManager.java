package edu.udla.calidad;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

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

    public Optional<Student> getStudentByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return Optional.empty();
        }
        return students.stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public boolean removeStudent(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return students.removeIf(s -> s.getName().equalsIgnoreCase(name));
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

    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        sm.addStudent("John Doe", 85.5);
        List<Student> allStudents = sm.listStudents();
        for (Student student : allStudents) {
            System.out.println("Student: " + student.getName() + ", Grade: " + student.getGrade());
        }
    }
}
