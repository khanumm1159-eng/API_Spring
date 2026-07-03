package com.example.rest.controller;

import com.example.rest.model.Employees;
import com.example.rest.services.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeViewController {

    @Autowired
    private service serve;

    // Display Employees
    @GetMapping("/employees")
    public String showEmployees(Model model) {
        model.addAttribute("employees", serve.getEmployees());
        return "employees";
    }

    // Open Add Page
    @GetMapping("/employees/add")
    public String addPage() {
        return "add-employee";
    }

    // Save Employee
    @PostMapping("/employees/save")
    public String saveEmployee(Employees emp) {
        serve.saveEmployee(emp);
        return "redirect:/employees";
    }

    // Open Update Page
    @GetMapping("/employees/update")
    public String updatePage() {
        return "update-employee";
    }

    // Update Employee
    @PostMapping("/employees/update")
    public String updateEmployee(Employees emp) {
        serve.updateEmployee(emp.getId(), emp);
        return "redirect:/employees";
    }

    // Open Delete Page
    @GetMapping("/employees/delete")
    public String deletePage() {
        return "delete-employee";
    }

    // Delete Employee
    @PostMapping("/employees/delete")
    public String deleteEmployee(@RequestParam Long id) {
        serve.deleteEmployee(id);
        return "redirect:/employees";
    }
}