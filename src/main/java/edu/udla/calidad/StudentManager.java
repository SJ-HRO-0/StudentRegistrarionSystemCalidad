package edu.udla.calidad;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(String name, double grade) {
        Student student = new Student(name, grade);
        students.add(student);
        System.out.println("Student added.");
    }

    public void listStudents() {
        for (Student student : students) {
            System.out.println("Student: " + student.getName() + ", Grade: " + student.getGrade());
        }
    }

    public int getStudentCount() {
        return students.size();
    }

    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        sm.addStudent("John Doe", 85.5);
        sm.listStudents();
    }
}
