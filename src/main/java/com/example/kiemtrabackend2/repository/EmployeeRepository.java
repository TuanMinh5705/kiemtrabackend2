package com.example.kiemtrabackend2.repository;

import com.example.kiemtrabackend2.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
