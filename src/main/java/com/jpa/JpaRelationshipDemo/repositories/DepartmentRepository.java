package com.jpa.JpaRelationshipDemo.repositories;


import com.jpa.JpaRelationshipDemo.entities.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {

    @PersistenceContext
    EntityManager entityManager;

    public void createDepartment(Department department){
        entityManager.persist(department);
    }

    public Department getDepartmentById(String id){
        return entityManager.find(Department.class, id);
    }

    public Department getDepartmentByName(String name) {

        String jpql = "SELECT d FROM Department d WHERE d.name = :name";

        return entityManager.createQuery(jpql, Department.class)
                .setParameter("name", name)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
}
