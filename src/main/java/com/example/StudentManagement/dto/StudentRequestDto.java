
package com.example.StudentManagement.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRequestDto {

    @NotBlank(message = "Student name cannot be blank")
    @Size(min = 3, max = 50,
            message = "Name must be between 3 and 50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits")
    private String phone;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 60, message = "Age must not exceed 60")
    private Integer age;
}
