package com.training.student.repository;

import com.training.student.model.Student;
import java.util.List;

public interface StudentRepository {

    void save(Student student);

    List<Student> findAll();

    Student findById(int id);

    boolean update(Student student);

    boolean deleteById(int id);
}
