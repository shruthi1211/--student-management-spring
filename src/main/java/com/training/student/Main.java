package com.training.student;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        StudentService service = context.getBean(StudentService.class);

        try {

            System.out.println("----- ADD STUDENTS -----");

            Student s1 = new Student(
                    1, "Rahul Kumar", "rahul@gmail.com", "Java", 22);

            Student s2 = new Student(
                    2, "Priya Sharma", "priya@gmail.com", "Angular", 23);

            service.addStudent(s1);
            service.addStudent(s2);

            System.out.println("\n----- ALL STUDENTS -----");

            for (Student student : service.getAllStudents()) {
                System.out.println(student);
            }

            System.out.println("\n----- SEARCH STUDENT -----");

            System.out.println(service.getStudentById(1));

            System.out.println("\n----- TEST INVALID STUDENT ID -----");

            try {
                service.getStudentById(99);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n----- UPDATE STUDENT -----");

            Student updatedStudent = new Student(
                    1, "Rahul Singh", "rahul@gmail.com", "Spring", 23);

            service.updateStudent(updatedStudent);

            System.out.println(service.getStudentById(1));

            System.out.println("\n----- DELETE STUDENT -----");

            service.deleteStudent(2);

            System.out.println("\n----- REMAINING STUDENTS -----");

            for (Student student : service.getAllStudents()) {
                System.out.println(student);
            }

            System.out.println("\n----- TEST INVALID STUDENT -----");

            try {
                Student invalidStudent = new Student(
                        3, "Arun Kumar", "arun@gmail.com", "Java", 12);

                service.addStudent(invalidStudent);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            context.close();
        }
    }
}
