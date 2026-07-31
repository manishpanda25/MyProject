package com.manish.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRequest {

	@Schema(description="Employee Name")
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid Email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    @Schema(description="Employee Salary")
    @NotNull(message = "Salary is required")
    @Min(value = 5000, message = "Salary should be minimum 5000")
    private Double salary;

}