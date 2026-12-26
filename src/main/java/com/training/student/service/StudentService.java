package com.training.student.service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Add Student
    public void addStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (student.getId() <= 0) {
            throw new IllegalArgumentException("Student ID must be positive");
        }

        if (student.getFullName() == null ||
                student.getFullName().trim().length() < 3) {
            throw new IllegalArgumentException("Name must contain at least 3 characters");
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        if (student.getCourse() == null || student.getCourse().isBlank()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }

        if (studentRepository.findById(student.getId()) != null) {
            throw new IllegalArgumentException("Student ID already exists");
        }

        studentRepository.save(student);
        System.out.println("Student added successfully!");
    }

    // View All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Search Student
    public Student getStudentById(int id) {
        Student student = studentRepository.findById(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found with ID: " + id);
        }

        return student;
    }

    // Update Student
    public void updateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        getStudentById(student.getId());

        if (student.getFullName() == null ||
                student.getFullName().trim().length() < 3) {
            throw new IllegalArgumentException("Invalid student name");
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        if (student.getCourse() == null || student.getCourse().isBlank()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }

        studentRepository.update(student);
        System.out.println("Student updated successfully!");
    }

    // Delete Student
    public void deleteStudent(int id) {
        getStudentById(id);
        studentRepository.deleteById(id);
        System.out.println("Student deleted successfully!");
    }
}
