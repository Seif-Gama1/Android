package com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a single course and its grade
 */
class CourseGrade {
    private String courseName;
    private double grade;

    public CourseGrade(String courseName, double grade) {
        this.courseName = courseName;
        this.grade = grade;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return courseName + ": " + grade;
    }
}

/**
 * Student class
 */
class Student {
    private String name;
    private int id;
    private ArrayList<CourseGrade> courses;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public void addCourseGrade(String courseName, double grade) {
        courses.add(new CourseGrade(courseName, grade));
    }

    public double calculateGPA() {
        if (courses.isEmpty()) return 0.0;

        double sum = 0;
        for (CourseGrade cg : courses) {
            sum += cg.getGrade();
        }
        return sum / courses.size();
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public ArrayList<CourseGrade> getCourses() {
        return courses;
    }

    public void printReport() {
        System.out.println("Student: " + name + " (ID: " + id + ")");
        for (CourseGrade cg : courses) {
            System.out.println("  " + cg);
        }
        System.out.println("  GPA: " + calculateGPA());
    }
}

/**
 * Main system class that stores multiple students
 */
public class StudentGradeSystem {

    private ArrayList<Student> students;

    public StudentGradeSystem() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void printAllStudents() {
        for (Student s : students) {
            s.printReport();
            System.out.println("-------------------");
        }
    }

    public static void main(String[] args) {

        StudentGradeSystem system = new StudentGradeSystem();

        Student s1 = new Student("Seif", 101);
        s1.addCourseGrade("Math", 95);
        s1.addCourseGrade("Physics", 90);
        s1.addCourseGrade("CS", 98);

        Student s2 = new Student("Ali", 102);
        s2.addCourseGrade("Math", 70);
        s2.addCourseGrade("Physics", 75);
        s2.addCourseGrade("CS", 80);

        system.addStudent(s1);
        system.addStudent(s2);

        system.printAllStudents();
    }
}