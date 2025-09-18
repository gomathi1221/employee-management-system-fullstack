package com.example.employeeRegistrartionSystem.service;

import com.example.employeeRegistrartionSystem.dao.EmployeeRepository;
import com.example.employeeRegistrartionSystem.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }


    public void addEmployee(Employee employee) {
        employeeRepository.save(employee);
    }


    public void updateEmployee(Employee employee) {
        employeeRepository.save(employee);
    }


    public void deleteEmployee(int employeeId) {
        employeeRepository.deleteById(employeeId);
    }


    public Employee getEmployeeById(int employeeId) {
        return employeeRepository.getReferenceById(employeeId);
    }


    public void addEmployee(String firstName, String lastName, String email, String role) {
        Employee employee = new Employee(firstName,lastName,email,role);
        employeeRepository.save(employee);
    }
}
