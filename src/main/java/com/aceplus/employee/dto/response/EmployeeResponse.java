package com.aceplus.employee.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record EmployeeResponse(
        UUID id,
        String name,
        String email,
        String position,
        BigDecimal salary
) {}
