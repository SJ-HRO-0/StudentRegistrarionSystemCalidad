package edu.udla.calidad;

import java.util.List;

public class StudentReportFormatter {
    public String formatStudents(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return "No hay estudiantes registrados.";
        }

        StringBuilder report = new StringBuilder();

        for (Student student : students) {
            report.append(formatStudent(student));
            report.append(System.lineSeparator());
        }

        return report.toString().trim();
    }

    private String formatStudent(Student student) {
        return "Student: " + student.getName() + ", Grade: " + student.getGrade();
    }
}