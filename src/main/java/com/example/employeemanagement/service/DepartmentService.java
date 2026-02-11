package com.example.employeemanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Deletes a department only if no employees are mapped to it.
     * Business Rule:
     * Deleting a department is NOT allowed if employees exist.
     */
    public void deleteDepartment(Long departmentId) {

        boolean hasEmployees = employeeRepository.existsByDepartmentId(departmentId);

        if (hasEmployees) {
            throw new RuntimeException("Cannot delete department. Employees are mapped to this department.");
        }

        departmentRepository.deleteById(departmentId);
    }
}
