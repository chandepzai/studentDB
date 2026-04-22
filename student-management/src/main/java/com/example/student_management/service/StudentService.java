package com.example.student_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student_management.entity.Student;
import com.example.student_management.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Student save(Student s) {
        return repository.save(s);
    }

    // THÊM HÀM NÀY: Để sửa lỗi "cannot find symbol findByName"
    public List<Student> findByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    // THÊM HÀM NÀY: Để sửa lỗi "cannot find symbol delete"
    public void delete(String id) {
        repository.deleteById(id);
    }
}