package com.example.EmployeeProject.service;

import com.example.EmployeeProject.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeService {

    List<Employee> list = new ArrayList<>(
            Arrays.asList(
                    new Employee(101, "Nathiya", "IT", 35000),
                    new Employee(102, "Priya", "HR", 30000),
                    new Employee(103, "Kavi", "Finance", 40000)
            )
    );


    public List<Employee> getAllEmployees() {
        return list;
    }


    public void addEmployee(Employee e) {
        list.add(e);
    }


    public Employee getEmployee(int id) {
        for (Employee e : list) {
            if (e.getEmpId() == id) {
                return e;
            }
        }
        return null;
    }


    public String updateEmployee(Employee e) {

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).getEmpId() == e.getEmpId()) {
                list.set(i, e);
                return "Employee updated successfully";
            }
        }

        return "Employee not found";
    }


    public String deleteEmployee(int id) {

        for (Employee e : list) {
            if (e.getEmpId() == id) {
                list.remove(e);
                return "Employee deleted successfully";
            }
        }

        return "Employee not found";
    }
}