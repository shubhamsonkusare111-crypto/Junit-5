package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    // Constructor Injection
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // API 1: Create Employee
    public Employee createEmployee(Employee employee) {

        return repository.save(employee);
    }

    // API 2: Get Employee By ID
    public Employee getEmployee(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));
    }
}
