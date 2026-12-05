
package com.aceplus.employee.impl;

import com.aceplus.employee.entity.Employee;
import com.aceplus.employee.dto.request.EmployeeCreateRequest;
import com.aceplus.employee.dto.request.EmployeeUpdateRequest;
import com.aceplus.employee.dto.response.EmployeeResponse;
import com.aceplus.employee.exception.EmailAlreadyExistsException;
import com.aceplus.employee.exception.EmployeeNotFoundException;
import com.aceplus.employee.mapper.EmployeeMapper;
import com.aceplus.employee.service.EmployeeService;
import com.aceplus.config.response.ApiResponse;
import com.aceplus.config.response.PageResponse;
import com.aceplus.employee.dao.EmployeeDao;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao employeeDao;
    private final EmployeeMapper employeeMapper;

    @Value("${timezone:Asia/Yangon}")
    private ZoneId timeZone;

    @Transactional(readOnly = true)
    @Override
    public ApiResponse<PageResponse<EmployeeResponse>> findAll(int page, int pageSize) {

        PageRequest pageRequest = PageRequest.of(page, pageSize,Sort.by(Sort.Direction.DESC,Employee::getId));

        Page<Employee> employeePage = employeeDao.findByRecordStatus(1, pageRequest);

        List<EmployeeResponse> employeeResponses = employeePage.getContent()
                .stream()
                .map(employeeMapper::toResponse)    
                .toList();

        PageResponse<EmployeeResponse> pageResponse = new PageResponse<>(
                employeeResponses,
                employeePage.getTotalElements(),
                employeePage.isFirst(),
                employeePage.isLast());

        ApiResponse<PageResponse<EmployeeResponse>> apiResponse = ApiResponse.success(200,
                "Employees fetched successfully", pageResponse, timeZone);

        return apiResponse;
    }

    @Transactional(readOnly = true)
    @Override
    public ApiResponse<EmployeeResponse> findById(UUID id) {

        Employee employee = employeeDao.findByIdAndRecordStatus(id, 1)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "No employee found with ID: " + id));

        EmployeeResponse employeeResponse = employeeMapper.toResponse(employee);

        ApiResponse<EmployeeResponse> apiResponse = ApiResponse.success(200, "Employee fetched successfully",
                employeeResponse, timeZone);

        return apiResponse;
    }

    @Transactional
    @Override
    public ApiResponse<UUID> create(EmployeeCreateRequest request) {

        if (employeeDao.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(
                    "Email already exists: " + request.email());
        }

        LocalDateTime currentDateTime = LocalDateTime.now(timeZone);

        Employee employee = employeeMapper.toEntity(request);

        employee.setCreatedAt(currentDateTime);
        employee.setRecordStatus(1);

        Employee savedEmployee = employeeDao.save(employee);

        UUID employeeId = savedEmployee.getId();

        ApiResponse<UUID> apiResponse = ApiResponse.success(201, "Employee created successfully", employeeId, timeZone);


        return apiResponse;
    }

    @Transactional
    @Override
    public ApiResponse<EmployeeResponse> update(UUID id, EmployeeUpdateRequest request) {

        Employee employee = employeeDao.findByIdAndRecordStatus(id, 1)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "No employee found with ID: " + id));

        if (employeeDao.existsByEmailAndIdNot(request.email(), id)) {

            throw new EmailAlreadyExistsException(
                    "Email already exists: " + request.email());
        }

        employee.setName(request.name());
        employee.setEmail(request.email());
        employee.setPosition(request.position());
        employee.setSalary(request.salary());

        LocalDateTime updatedDateTime = LocalDateTime.now(timeZone);

        employee.setUpdatedAt(updatedDateTime);

        Employee updatedEmployee = employeeDao.save(employee);

        EmployeeResponse employeeResponse = employeeMapper.toResponse(updatedEmployee);

        ApiResponse<EmployeeResponse> apiResponse = ApiResponse.success(200, "Employee updated successfully",
                employeeResponse, timeZone);

        return apiResponse;
    }

    @Transactional
    @Override
    public ApiResponse<UUID> delete(UUID id) {

        Employee employee = employeeDao.findByIdAndRecordStatus(id, 1)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "No employee found with ID: " + id));

        employee.setRecordStatus(4);

        employeeDao.save(employee);

        ApiResponse<UUID> apiResponse = ApiResponse.success(200, "Employee deleted successfully", id, timeZone);

        return apiResponse;
    }

}
