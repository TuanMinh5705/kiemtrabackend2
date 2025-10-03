package com.example.kiemtrabackend2.service;

import com.example.kiemtrabackend2.model.Employee;
import com.example.kiemtrabackend2.repository.EmployeeRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee save(Employee e) {
        return repo.save(e);
    }

    public Employee getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Employee> getAllSortedByAgeAsc() {
        return repo.findAll(Sort.by(Sort.Direction.ASC, "age"));
    }

    public List<Employee> getAllSortedByAgeDesc() {
        return repo.findAll(Sort.by(Sort.Direction.DESC, "age"));
    }
}
