package edu.udla.calidad;

public final class Student {
    private static final double MIN_GRADE = 0.0;
    private static final double MAX_GRADE = 100.0;

    private final String name;
    private final double grade;

    public Student(String name, double grade) {
        validateName(name);
        validateGrade(grade);
        this.name = name.trim();
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "Student{"
                + "name='" + name + '\''
                + ", grade=" + grade
                + '}';
    }

    private static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be null or empty");
        }
    }

    private static void validateGrade(double grade) {
        if (Double.isNaN(grade) || grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
    }
}