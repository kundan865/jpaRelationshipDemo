package com.jpa.JpaRelationshipDemo.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateStudentRequest {
    private String name;
    private String email;
    private Integer age;
    private String departmentName;
}
