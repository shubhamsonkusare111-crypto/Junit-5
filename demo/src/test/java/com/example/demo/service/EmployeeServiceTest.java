package com.example.demo.service;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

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
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    // Test 1: Create Employee
    @Test
    void testCreateEmployee() {

        Employee employee = new Employee();
        employee.setName("Shubham");
        employee.setEmail("shubham@gmail.com");

        when(repository.save(employee)).thenReturn(employee);

        Employee result = service.createEmployee(employee);

        assertNotNull(result);
        assertEquals("Shubham", result.getName());
        assertEquals("shubham@gmail.com", result.getEmail());

        verify(repository, times(1)).save(employee);
    }

    // Test 2: Get Employee Successfully
    @Test
    void testGetEmployee() {

        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("Shubham");
        employee.setEmail("shubham@gmail.com");

        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee result = service.getEmployee(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Shubham", result.getName());

        verify(repository, times(1)).findById(1L);
    }

    // Test 3: Employee Not Found
    @Test
    void testGetEmployeeNotFound() {

        when(repository.findById(100L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.getEmployee(100L)
        );

        assertEquals("Employee not found", exception.getMessage());

        verify(repository, times(1)).findById(100L);
    }
}
