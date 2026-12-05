package com.aceplus.employee.service;

import com.aceplus.config.response.ApiResponse;
import com.aceplus.config.response.PageResponse;
import com.aceplus.employee.dto.request.EmployeeCreateRequest;
import com.aceplus.employee.dto.request.EmployeeUpdateRequest;
import com.aceplus.employee.dto.response.EmployeeResponse;

import java.util.UUID;

public interface EmployeeService {

    ApiResponse<PageResponse<EmployeeResponse>> findAll(int page, int pageSize);

    ApiResponse<EmployeeResponse> findById(UUID id);

    ApiResponse<UUID> create(EmployeeCreateRequest request);

    ApiResponse<EmployeeResponse> update(UUID id, EmployeeUpdateRequest request);

    ApiResponse<UUID> delete(UUID id);
}
