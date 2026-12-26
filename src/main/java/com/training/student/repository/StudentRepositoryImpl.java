package com.training.student.repository;

import com.training.student.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    private List<Student> students = new ArrayList<>();

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    @Override
    public boolean update(Student student) {
        Student existingStudent = findById(student.getId());

        if (existingStudent != null) {
            existingStudent.setFullName(student.getFullName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setCourse(student.getCourse());
            existingStudent.setAge(student.getAge());
            return true;
        }

        return false;
    }

    @Override
    public boolean deleteById(int id) {
        Student student = findById(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }
}
