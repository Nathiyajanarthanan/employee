package com.example.EmployeeProject.controller;

import com.example.EmployeeProject.model.Employee;
import com.example.EmployeeProject.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService s;


    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return s.getAllEmployees();
    }


    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return s.getEmployee(id);
    }


    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee) {
        s.addEmployee(employee);
        return "Employee added successfully";
    }


    @PutMapping("/employee")
    public String updateEmployee(@RequestBody Employee employee) {
        return s.updateEmployee(employee);
    }


    @DeleteMapping("/employee/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return s.deleteEmployee(id);
    }
}
