package com.example.employeemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.dto.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employees under a manager
    List<Employee> findByManagerId(Long managerId);

    // Check if employees exist in a department
    boolean existsByDepartmentId(Long departmentId);

    // JOIN query: Employee + Department + Manager
    @Query("""
        SELECT new com.example.employeemanagement.dto.EmployeeResponseDTO(
            e.id,
            e.firstName,
            e.lastName,
            e.email,
            d.name,
            CONCAT(m.firstName, ' ', m.lastName)
        )
        FROM Employee e
        LEFT JOIN e.department d
        LEFT JOIN e.manager m
    """)
    List<EmployeeResponseDTO> findAllEmployeeDetails();
}
