package com.example.employeeRegistrartionSystem.service;

import com.example.employeeRegistrartionSystem.dao.RoleRepository;
import com.example.employeeRegistrartionSystem.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class RoleService {

    @Autowired
    RoleRepository roleRepository;


    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}
