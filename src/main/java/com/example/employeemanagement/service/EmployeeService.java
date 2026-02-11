package com.example.employeemanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.dto.EmployeeResponseDTO;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Deletes an employee.
     * Business Rule:
     * If the employee is a manager, set manager_id = NULL for subordinates.
     */
    public void deleteEmployee(Long employeeId) {

        // Step 1: Find employees reporting to this manager
        List<Employee> subordinates = employeeRepository.findByManagerId(employeeId);

        // Step 2: Remove manager reference
        for (Employee employee : subordinates) {
            employee.setManager(null);
            employeeRepository.save(employee);
        }

        // Step 3: Delete the employee
        employeeRepository.deleteById(employeeId);
    }

    // ✅ ADD THIS METHOD
    public List<EmployeeResponseDTO> getAllEmployeeDetails() {
        return employeeRepository.findAllEmployeeDetails();
    }
}
