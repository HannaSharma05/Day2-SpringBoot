package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.repo.MyRepo;

import java.util.List;

@RestController
public class MyController {

    public final MyRepo repository;

    MyController(MyRepo repository) {
        this.repository = repository;
    }

    // Add a new employee
    @PostMapping("/addEmployee")
    public String addEmployee(@RequestBody Employee employee) {
        repository.save(employee);
        return "Employee added successfully";
    }

    // Delete an employee by ID
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Employee deleted successfully";
        } else {
            return "Employee not found";
        }
    }

    // View all employees (returns JSON)
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Health‑check endpoint to verify database connectivity
    @GetMapping("/dbstatus")
    public String checkDb() {
        try {
            repository.count(); // simple query to test connection
            return "✅ Database connection is healthy!";
        } catch (Exception e) {
            return "❌ Database connection failed: " + e.getMessage();
        }
    }
}