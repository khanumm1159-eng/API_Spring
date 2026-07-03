package com.example.rest.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rest.model.Employees;
import com.example.rest.repository.EmployeeRepository;

@Service
public class service {

    @Autowired
    private EmployeeRepository res;

    // Get all employees
    public List<Employees> getEmployees() {
        return res.findAll();
    }

    // Get employee by ID
    public Employees getEmployee(Long id) {
        return res.findById(id).orElse(null);
    }

    // Save employee
    public Employees saveEmployee(Employees emp) {
        return res.save(emp);
    }

    // Update employee
    public Employees updateEmployee(Long id, Employees emp) {

        Employees employ = res.findById(id).orElse(null);

        if (employ != null) {

            employ.setName(emp.getName());
            employ.setDept(emp.getDept());
            employ.setSalary(emp.getSalary());

            return res.save(employ);
        }

        return null;
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        res.deleteById(id);
    }
}