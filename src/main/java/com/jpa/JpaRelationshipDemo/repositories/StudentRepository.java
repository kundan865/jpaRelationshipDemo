package com.jpa.JpaRelationshipDemo.repositories;

import com.jpa.JpaRelationshipDemo.entities.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @PersistenceContext
    EntityManager entityManager;

    public void save(Student student){
        entityManager.persist(student);
    }

    public Student getStudentById(String id){
        return entityManager.find(Student.class, id);
    }
}
