package com.example.StudentManagement.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"id", "name", "email", "phone", "age"})
public class StudentResponseDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private Integer age;

}
