package com.techflow.employee;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    // TEST 1: Register employee
    @Test
    void shouldRegisterEmployeeSuccessfully() {

        Employee employee = new Employee(0, "John", "john@gmail.com");

        when(employeeRepository.save(employee)).thenReturn(
                new Employee(101, "John", "john@gmail.com")
        );

        Employee savedEmployee = employeeService.registerEmployee(employee);

        assertEquals(101, savedEmployee.getId());
        assertEquals("John", savedEmployee.getName());

        verify(employeeRepository).save(employee);
    }

    // TEST 2: Retrieve employee
    @Test
    void shouldRetrieveEmployeeById() {

        Employee employee = new Employee(101, "John", "john@gmail.com");

        when(employeeRepository.findById(101))
                .thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployee(101);

        assertNotNull(result);
        assertEquals("John", result.getName());

        verify(employeeRepository).findById(101);
    }

    // TEST 3: Reject employee with empty name
    @Test
    void shouldRejectEmployeeWithEmptyName() {

        Employee employee = new Employee(0, "", "john@gmail.com");

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.registerEmployee(employee)
        );

        verify(employeeRepository, never()).save(any(Employee.class));
    }
}