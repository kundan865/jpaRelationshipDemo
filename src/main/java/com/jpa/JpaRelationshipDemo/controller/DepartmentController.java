package com.jpa.JpaRelationshipDemo.controller;

import com.jpa.JpaRelationshipDemo.entities.Department;
import com.jpa.JpaRelationshipDemo.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<String> createDepartmentHandler(@RequestBody Department department){

        departmentService.createDepartment(department);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("DONE");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentByIdHandler(@PathVariable String id){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(departmentService.getDepartmentById(id));
    }
}
