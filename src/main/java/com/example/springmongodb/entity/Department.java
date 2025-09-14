package com.example.springmongodb.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@Document( collection = "department")
public class Department implements Serializable {

    @Id
    private String id;

    @Field(name = "department_name")
    private String departmentName;

    @Field(name = "location")
    private String location;

    public Department(String departmentName, String location) {
        this.departmentName = departmentName;
        this.location = location;
    }
}
