
package com.example.StudentManagement.repository;

import com.example.StudentManagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Search by name (case-insensitive)
    List<Student> findByNameContainingIgnoreCase(String name);

    // Search by email (case-insensitive)
    List<Student> findByEmailContainingIgnoreCase(String email);
}
