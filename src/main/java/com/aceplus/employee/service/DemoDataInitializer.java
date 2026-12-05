package com.aceplus.employee.service;

import com.aceplus.employee.dao.EmployeeDao;
import com.aceplus.employee.entity.Employee;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DemoDataInitializer implements CommandLineRunner {

    private final EmployeeDao employeeDao;

    @Value("${timezone:Asia/Yangon}")
    private ZoneId timeZone;

    @Override
    public void run(String... args) {

        if (employeeDao.count() > 0) {
            return;
        }

        String[][] demoEmployees = {
                {"Aung Bo Bo", "aungbobobo@example.com", "Software Engineer", "1500000.00"},
                {"Hla Hla Thiha", "hlahlaththa@example.com", "Software Engineer", "1500000.00"},
                {"Aung Ko", "aungko@example.com", "Software Engineer", "1500000.00"},
                {"Thiri Khaing", "thirikhahing@example.com", "Software Engineer", "1500000.00"},
                {"Kyaw Zin", "kyawzin@example.com", "Software Engineer", "1500000.00"}
        };

        for (String[] demo : demoEmployees) {
            Employee employee = new Employee();
            employee.setName(demo[0]);
            employee.setEmail(demo[1]);
            employee.setPosition(demo[2]);
            employee.setSalary(new BigDecimal(demo[3]));
            employee.setCreatedAt(LocalDateTime.now(timeZone));
            employee.setUpdatedAt(LocalDateTime.now(timeZone));
            employeeDao.save(employee);
        }
    }
}
