
package com.example.StudentManagement.Service;

import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.exception.ResourceNotFoundException;
import com.example.StudentManagement.repository.StudentRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // READ ALL
    public List<Student> getAllStudent() {
        return repo.findAll();
    }

    // PAGINATION AND SORTING
    public Page<Student> getAllStudent(Pageable pageable) {
        return repo.findAll(pageable);
    }

    // GET BY ID
    public Student getStudentById(long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student Id not found: " + id
                        )
                );
    }

    // UPDATE
    public Student updateStudent(long id, Student student) {
        Student s = getStudentById(id);

        s.setName(student.getName());
        s.setEmail(student.getEmail());
        s.setPhone(student.getPhone());

        return repo.save(s);
    }

    // DELETE
    public String deleteStudent(long id) {
        Student student = getStudentById(id);
        repo.delete(student);

        return "Student deleted successfully";
    }

    // SEARCH BY NAME
    public List<Student> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    // SEARCH BY EMAIL
    public List<Student> searchByEmail(String email) {
        return repo.findByEmailContainingIgnoreCase(email);
    }
}
