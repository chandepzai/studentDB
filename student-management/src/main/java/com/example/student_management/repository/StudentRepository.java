package com.example.student_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.student_management.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {

    // Tìm kiếm theo tên - Tìm gần đúng
    List<Student> findByNameContaining(String name);

    // 1. Tìm kiếm theo tên (Yêu cầu 3 & 10) - Tìm gần đúng, không phân biệt hoa thường
    List<Student> findByNameContainingIgnoreCase(String name);

    // 2. Tìm kiếm theo ngành học (Nâng cao)
    List<Student> findByMajorContainingIgnoreCase(String major);

    // 3. Tìm kiếm chính xác theo số CCCD (Để kiểm tra trùng lặp)
    Student findByCccd(String cccd);

    // 4. Tìm kiếm chính xác theo Email
    Student findByEmail(String email);
}