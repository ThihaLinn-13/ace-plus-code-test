package com.aceplus.employee.controller;

import com.aceplus.config.response.ApiResponse;
import com.aceplus.config.response.PageResponse;
import com.aceplus.employee.dto.request.EmployeeCreateRequest;
import com.aceplus.employee.dto.request.EmployeeUpdateRequest;
import com.aceplus.employee.dto.response.EmployeeResponse;
import com.aceplus.employee.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@Tag(name = "Employee", description = "Employee Management APIs")
@Validated
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @Operation(summary = "Get All Employees", description = "Fetch all employee records")
    @GetMapping
    public ApiResponse<PageResponse<EmployeeResponse>> getAllEmployees(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10")  @Min(1) @Max(50)  int pageSize) {
        return employeeService.findAll(page, pageSize);
    }

    @Operation(summary = "Get Employee By ID", description = "Fetch an employee by ID")
    @GetMapping("/{id}")
    public ApiResponse<EmployeeResponse> getEmployeeById(@PathVariable UUID id) {
        return employeeService.findById(id);
    }

    @Operation(summary = "Create Employee", description = "Create a new employee")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UUID> createEmployee(@Valid @RequestBody EmployeeCreateRequest request) {
        return employeeService.create(request);
    }

    @Operation(summary = "Update Employee", description = "Update an employee by ID (full update)")
    @PutMapping("/{id}")
    public ApiResponse<EmployeeResponse> updateEmployee(@PathVariable UUID id, @Valid @RequestBody EmployeeUpdateRequest request) {
        return employeeService.update(id, request);
    }

    @Operation(summary = "Delete Employee", description = "Delete an employee by ID")
    @DeleteMapping("/{id}")
    public ApiResponse<UUID> deleteEmployee(@PathVariable UUID id) {
        return employeeService.delete(id);
    }
}
