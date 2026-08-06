package com.jpa.JpaRelationshipDemo.service;

import com.jpa.JpaRelationshipDemo.dtos.CreateStudentRequest;
import com.jpa.JpaRelationshipDemo.entities.Department;
import com.jpa.JpaRelationshipDemo.entities.Student;
import com.jpa.JpaRelationshipDemo.repositories.DepartmentRepository;
import com.jpa.JpaRelationshipDemo.repositories.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public void createStudent(CreateStudentRequest request){
// 1
//        String departmentName = request.getDepartmentName().toUpperCase();
//
//        Department department = departmentRepository.findDepartmentByName(departmentName);
//
//        if(department == null){
//            throw new EntityNotFoundException(
//                    String.format("Department with name %s not found",departmentName));
//        }
//
//        Student student = Student.builder()
//                .name(request.getName())
//                .age(request.getAge())
//                .email(request.getEmail())
//                .department(department)
//                .build();
//
//        studentRepository.save(student);

        String departmentName = request.getDepartmentName().toUpperCase();

        Department department = departmentRepository.getDepartmentByName(departmentName);

        if(department == null){
            throw new EntityNotFoundException(
                    String.format("Department with name %s not found",departmentName));
        }

        Student student = Student.builder()
                .name(request.getName())
                .age(request.getAge())
                .email(request.getEmail())
                .department(department)
                .build();

        department.getStudents().add(student);

        studentRepository.save(student);

    }

    @Transactional
    public Student findStudentById(String id){
        Student student = studentRepository.getStudentById(id);

        if(student == null){
            throw new EntityNotFoundException(
                    String.format("Student with id %s not found",id));
        }

        return student;
    }
}
