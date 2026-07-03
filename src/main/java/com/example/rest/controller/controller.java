package com.example.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.rest.model.Employees;
import com.example.rest.services.service;

@RestController
@RequestMapping("/employee")
public class controller {

    @Autowired
    private service serve;

    @GetMapping
    public List<Employees> getEmployees() {
        return serve.getEmployees();
    }

    @GetMapping("/{id}")
    public Employees getEmployee(@PathVariable Long id) {
        return serve.getEmployee(id);
    }

    @PostMapping
    public Employees saveEmployee(@RequestBody Employees emp) {
        return serve.saveEmployee(emp);
    }

    @PutMapping("/{id}")
    public Employees updateEmployee(@PathVariable Long id, @RequestBody Employees emp) {
        return serve.updateEmployee(id, emp);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        serve.deleteEmployee(id);
        return "Employee Deleted Successfully";
    }
}