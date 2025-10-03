package com.example.kiemtrabackend2.controller;

import com.example.kiemtrabackend2.model.Employee;
import com.example.kiemtrabackend2.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("")
    public String listEmployees(Model model) {
        model.addAttribute("employees", service.getAll());
        return "index";
    }

    @GetMapping("/add")
    public String addEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "add";
    }

    @PostMapping("/add")
    public String saveEmployee(@ModelAttribute Employee employee) {
        service.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String editEmployeeForm(@PathVariable Long id, Model model) {
        model.addAttribute("employee", service.getById(id));
        return "edit";
    }

    @PostMapping("/edit/{id}")
    public String updateEmployee(@PathVariable Long id, @ModelAttribute Employee employee) {
        employee.setId(id);
        service.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/employees";
    }

    @GetMapping("/sort/age/asc")
    public String sortByAgeAsc(Model model) {
        model.addAttribute("employees", service.getAllSortedByAgeAsc());
        return "index";
    }

    @GetMapping("/sort/age/desc")
    public String sortByAgeDesc(Model model) {
        model.addAttribute("employees", service.getAllSortedByAgeDesc());
        return "index";
    }
}
