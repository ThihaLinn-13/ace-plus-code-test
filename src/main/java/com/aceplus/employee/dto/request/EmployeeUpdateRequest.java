package com.aceplus.employee.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record EmployeeUpdateRequest(
        @NotBlank(message = "Name is required") @Size(min = 2, message = "Name must be at least 2 characters") String name,
        @NotBlank(message = "Email is required") @Email(message = "Email must be a valid email address") String email,
        @NotBlank(message = "Position is required") @Size(min = 2, message = "Position must be at least 2 characters") String position,
        @NotNull(message = "Salary is required") @Positive(message = "Salary must be a positive number") @Digits(message = "Salary must be a number", integer = 19, fraction = 2)
        BigDecimal salary) {}
