package com.aceplus.employee.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record EmployeeUpdateRequest(
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "Email is required") @Email(message = "Email must be a valid email address") String email,
        @NotBlank(message = "Position is required") String position,
        @NotNull(message = "Salary is required") @Positive(message = "Salary must be a positive number") @Digits(message = "Salary must be a number", integer = 19, fraction = 2)
        BigDecimal salary) {}
