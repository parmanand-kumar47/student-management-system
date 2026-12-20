package com.example.StudentManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq")
    @SequenceGenerator( sequenceName = "student_sequence", allocationSize = 1,initialValue = 1,name = "student_seq")
    private long id;
    @NotBlank(message = "student name cannot be blank")
    @Size(min = 3,max = 50,message ="Name must be between 3 and 50 charecter" )
    private String name;

    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 60, message = "Age must not exceed 60")
    private Integer age;

    @Email(message = "please enter valid email")
    private String email;
    @NotBlank(message = "phone number is required")
   @Pattern(regexp = "^[0-9]{10}$",message = "phone number must be contain exactly 10 digit only ")
    private String phone;


}
