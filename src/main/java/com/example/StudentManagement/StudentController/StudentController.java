
package com.example.StudentManagement.StudentController;

import com.example.StudentManagement.Service.StudentService;
import com.example.StudentManagement.dto.StudentRequestDto;
import com.example.StudentManagement.dto.StudentResponseDto;
import com.example.StudentManagement.dto.StudentUpdateDto;
import com.example.StudentManagement.entity.Student;
import com.example.StudentManagement.mapper.StudentMapper;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE
    @PostMapping("/save")
    public ResponseEntity<StudentResponseDto> saveStudent(
            @Valid @RequestBody StudentRequestDto studentRequestDto) {

        log.info("Saving student");

        Student student = StudentMapper.toEntity(studentRequestDto);
        Student savedStudent = studentService.saveStudent(student);

        log.info("Student saved successfully with ID: {}", savedStudent.getId());

        StudentResponseDto responseDto =
                StudentMapper.toResponseDto(savedStudent);

        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping("/getall")
    public ResponseEntity<List<StudentResponseDto>> getAllStudent() {

        log.info("Fetching all students");

        List<Student> students = studentService.getAllStudent();

        List<StudentResponseDto> response = students.stream()
                .map(StudentMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }

    // PAGINATION AND SORTING
    @GetMapping("/page")
    public ResponseEntity<Page<StudentResponseDto>> getStudentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Student> students = studentService.getAllStudent(pageable);

        Page<StudentResponseDto> response = students.map(
                StudentMapper::toResponseDto
        );

        return ResponseEntity.ok(response);
    }

    // GET BY ID
    @GetMapping("/get/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(
            @PathVariable long id) {

        log.info("Fetching student with ID: {}", id);

        Student student = studentService.getStudentById(id);

        StudentResponseDto responseDto =
                StudentMapper.toResponseDto(student);

        return ResponseEntity.ok(responseDto);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(
            @PathVariable long id,
            @Valid @RequestBody StudentUpdateDto dto) {

        log.info("Updating student with ID: {}", id);

        Student student = studentService.getStudentById(id);

        StudentMapper.updateEntity(student, dto);

        Student updatedStudent = studentService.saveStudent(student);

        StudentResponseDto response =
                StudentMapper.toResponseDto(updatedStudent);

        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable long id) {

        log.info("Deleting student with ID: {}", id);

        studentService.deleteStudent(id);

        log.info("Student deleted successfully with ID: {}", id);

        return ResponseEntity.ok("Student deleted successfully");
    }


    // SEARCH BY NAME
    @GetMapping("/search/name")
    public ResponseEntity<List<StudentResponseDto>> searchByName(
            @RequestParam String name) {

        log.info("Searching students by name: {}", name);

        List<Student> students = studentService.searchByName(name);

        List<StudentResponseDto> response = students.stream()
                .map(StudentMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }

    // SEARCH BY EMAIL
    @GetMapping("/search/email")
    public ResponseEntity<List<StudentResponseDto>> searchByEmail(
            @RequestParam String email) {

        log.info("Searching students by email: {}", email);

        List<Student> students = studentService.searchByEmail(email);

        List<StudentResponseDto> response = students.stream()
                .map(StudentMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }
}
