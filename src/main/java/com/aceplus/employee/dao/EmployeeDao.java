package com.aceplus.employee.dao;

import com.aceplus.employee.entity.Employee;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeDao extends JpaRepository<Employee, UUID> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, UUID id);

    Optional<Employee> findByIdAndRecordStatus(UUID id, int recordStatus);

    Page<Employee> findByRecordStatus(int recordStatus, Pageable pageable);
}
