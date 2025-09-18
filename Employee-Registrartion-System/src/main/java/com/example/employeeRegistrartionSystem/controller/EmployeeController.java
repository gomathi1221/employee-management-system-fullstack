package com.example.employeeRegistrartionSystem.controller;

import com.example.employeeRegistrartionSystem.model.Employee;
import com.example.employeeRegistrartionSystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class EmployeeController {


    @Autowired
    EmployeeService employeeService;


    @GetMapping("roles/employees")
    public List<Employee> getRegisteredEmployee()
    {
        return employeeService.getAllEmployee();
    }


//    @PostMapping("roles/employees")
//    public String setNewEmployee(@RequestBody Employee employee)
//    {
//           employeeService.addEmployee(employee);
//            return "Conrats!!" + employee.getFirstName() + " "+ employee.getLastName() + " Sucessfully registered for "+ employee.getRole() +" role.";
//    }


    @PostMapping("roles/employees")
    public String setNewEmployee(@RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName, @RequestParam("email") String email, @RequestParam("role") String role)
    {
        employeeService.addEmployee(firstName,lastName,email,role);
        return "Congrats!!" + firstName + " "+ lastName + " Sucessfully registered for "+ role +" role.";
    }


    @PutMapping("roles/employees/{employeeId}")
    public String updateEmployee(@PathVariable int employeeId, @RequestBody Employee uEmployee) {
        Employee existingEmployee = employeeService.getEmployeeById(employeeId);

        if (existingEmployee != null) {
            existingEmployee.setFirstName(uEmployee.getFirstName());
            existingEmployee.setLastName(uEmployee.getLastName());
            existingEmployee.setEmail(uEmployee.getEmail());
            existingEmployee.setRole(uEmployee.getRole());

            employeeService.updateEmployee(existingEmployee);
            return "Updated Successfully!";
        }
        else {
            return "Employee Not Found!";
        }
    }


    @DeleteMapping("roles/employees/{employeeId}")
    public void  DeleteMapping(@PathVariable("employeeId") int employeeId){
        employeeService.deleteEmployee(employeeId);
    }



}
