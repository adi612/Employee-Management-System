package com.example.EmployeeManagement.service;

import com.example.EmployeeManagement.exception.EmployeeAlreadyExistsException;
import com.example.EmployeeManagement.exception.EmployeeNotFoundException;
import com.example.EmployeeManagement.exception.InvalidSalaryException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.EmployeeManagement.entity.Employee;
import com.example.EmployeeManagement.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll(); 
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found"));
    }
    // Updated method to return the saved Employee object
    public Employee saveEmployee(Employee employee) {
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new EmployeeAlreadyExistsException("Employee with email " + employee.getEmail() + " already exists");
        }

        if (employee.getSalary() < 0) {
            throw new InvalidSalaryException("Salary cannot be negative");
        }

        return employeeRepository.save(employee);
    }


    public void deleteEmployee(Long id){
       if(!employeeRepository.existsById(id)){
           throw new EmployeeNotFoundException("Employee with ID " + id + " not found");
       }
        employeeRepository.deleteById(id);
    }
}
