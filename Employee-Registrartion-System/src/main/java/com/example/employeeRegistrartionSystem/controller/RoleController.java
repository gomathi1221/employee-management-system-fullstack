package com.example.employeeRegistrartionSystem.controller;


import com.example.employeeRegistrartionSystem.model.Employee;
import com.example.employeeRegistrartionSystem.model.Role;
import com.example.employeeRegistrartionSystem.service.RoleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class RoleController {

    @Autowired
    RoleService roleService;




    @GetMapping("/roles")
    public List<Role> getAllRolls()
    {
          return roleService.getAllRoles();
    }



}
