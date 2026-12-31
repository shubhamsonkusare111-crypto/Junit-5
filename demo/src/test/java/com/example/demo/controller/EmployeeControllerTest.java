package com.example.demo.controller;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService service;

    // Test Case 1: Create Employee Successfully
    @Test
    void testCreateEmployee() throws Exception {

        Employee employee = new Employee();

        employee.setId(1L);
        employee.setName("Shubham");
        employee.setEmail("shubham@gmail.com");

        when(service.createEmployee(any(Employee.class)))
                .thenReturn(employee);

        mockMvc.perform(post("/api/employees")
                        .contentType("application/json")
                        .content("""
                    {
                        "name": "Shubham",
                        "email": "shubham@gmail.com"
                    }
                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Shubham"))
                .andExpect(jsonPath("$.email").value("shubham@gmail.com"));
    }

    // Test Case 2: Get Employee Successfully
    @Test
    void testGetEmployee() throws Exception {

        Employee employee = new Employee();

        employee.setId(1L);
        employee.setName("Shubham");
        employee.setEmail("shubham@gmail.com");

        when(service.getEmployee(1L))
                .thenReturn(employee);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Shubham"))
                .andExpect(jsonPath("$.email").value("shubham@gmail.com"));
    }

    // Test Case 3: Employee Not Found
    @Test
    void testEmployeeNotFound() throws Exception {

        when(service.getEmployee(100L))
                .thenThrow(new RuntimeException("Employee not found"));

        mockMvc.perform(get("/api/employees/100"))
                .andExpect(status().is5xxServerError());
    }
}
