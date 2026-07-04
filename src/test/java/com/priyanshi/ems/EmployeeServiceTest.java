package com.priyanshi.ems;

import com.priyanshi.ems.exception.ResourceNotFoundException;
import com.priyanshi.ems.model.Employee;
import com.priyanshi.ems.repository.EmployeeRepository;
import com.priyanshi.ems.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setUp() {
        employeeRepository.deleteAll();
    }

    @Test
    void createEmployee_savesAndReturnsEmployee() {
        Employee employee = new Employee("Priya", "Sharma", "priya.sharma@example.com", "SDE-1", null);

        Employee saved = employeeService.createEmployee(employee);

        assertNotNull(saved.getId());
        assertEquals("Priya", saved.getFirstName());
    }

    @Test
    void getEmployeeById_throwsWhenNotFound() {
        assertThrows(ResourceNotFoundException.class, () -> employeeService.getEmployeeById(999L));
    }

    @Test
    void updateEmployee_updatesFields() {
        Employee employee = employeeService.createEmployee(
                new Employee("Rahul", "Verma", "rahul.verma@example.com", "SDE-1", null));

        Employee updates = new Employee("Rahul", "Verma", "rahul.verma@example.com", "SDE-2", null);
        Employee updated = employeeService.updateEmployee(employee.getId(), updates);

        assertEquals("SDE-2", updated.getDesignation());
    }

    @Test
    void deleteEmployee_removesEmployee() {
        Employee employee = employeeService.createEmployee(
                new Employee("Anita", "Rao", "anita.rao@example.com", "SDE-1", null));

        employeeService.deleteEmployee(employee.getId());

        assertThrows(ResourceNotFoundException.class, () -> employeeService.getEmployeeById(employee.getId()));
    }
}
