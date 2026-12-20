package com.example.StudentManagement.mapper;

import com.example.StudentManagement.dto.StudentRequestDto;
import com.example.StudentManagement.dto.StudentResponseDto;
import com.example.StudentManagement.dto.StudentUpdateDto;
import com.example.StudentManagement.entity.Student;

public class StudentMapper {
    public static Student toEntity(StudentRequestDto dto)
    {
        Student student=new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
        student.setAge(dto.getAge());
        return student;
    }



    public static StudentResponseDto toResponseDto(Student student) {

        StudentResponseDto dto = new StudentResponseDto();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setPhone(student.getPhone());
        dto.setAge(student.getAge());

        return dto;
    }


    public static void updateEntity(Student student, StudentUpdateDto dto)
    {
          student.setName(dto.getName());
          student.setEmail(dto.getEmail());
          student.setPhone(dto.getPhone());
          student.setAge(dto.getAge());
    }

}
