package exercises;

import models.Student;

public class StudentRegistration {

    public Student registerStudent(String name, int age, double gpa) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be null or empty.");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Student age must be between 0 and 120.");
        }
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("Student GPA must be between 0.0 and 4.0.");
        }

        return new Student(name, age, gpa);
    }
}