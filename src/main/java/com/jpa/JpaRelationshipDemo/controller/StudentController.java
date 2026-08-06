package com.jpa.JpaRelationshipDemo.controller;

import com.jpa.JpaRelationshipDemo.dtos.CreateStudentRequest;
import com.jpa.JpaRelationshipDemo.entities.Student;
import com.jpa.JpaRelationshipDemo.repositories.StudentRepository;
import com.jpa.JpaRelationshipDemo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<String> createStudentHandler(
            @RequestBody CreateStudentRequest request){

        studentService.createStudent(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Done");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentByIdHandler(@PathVariable String id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.findStudentById(id));
    }
}
