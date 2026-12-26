package com.training.student.config;

import com.training.student.repository.StudentRepository;
import com.training.student.repository.StudentRepositoryImpl;
import com.training.student.service.StudentService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public StudentRepository studentRepository() {
        return new StudentRepositoryImpl();
    }

    @Bean
    public StudentService studentService(StudentRepository studentRepository) {
        return new StudentService(studentRepository);
    }
}
