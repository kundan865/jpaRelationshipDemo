package com.jpa.JpaRelationshipDemo.service;

import com.jpa.JpaRelationshipDemo.entities.Department;
import com.jpa.JpaRelationshipDemo.repositories.DepartmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;


    @Transactional
    public void createDepartment(Department department){
        departmentRepository.createDepartment(department);
    }

    @Transactional
    public Department getDepartmentById(String id){
        return departmentRepository.getDepartmentById(id);
    }


}
