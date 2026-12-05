package com.aceplus.employee.mapper;

import com.aceplus.employee.dto.request.EmployeeCreateRequest;
import com.aceplus.employee.dto.response.EmployeeResponse;
import com.aceplus.employee.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "recordStatus", constant = "1")
    Employee toEntity(EmployeeCreateRequest request);


    EmployeeResponse toResponse(Employee employee);
}
