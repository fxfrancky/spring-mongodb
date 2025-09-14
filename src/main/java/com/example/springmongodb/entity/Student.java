package com.example.springmongodb.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@Document(collection = "student")
public class Student {

    @Id
    private String id;

    @Field(name = "name")
    private String name;

    @Field(name = "email")
    private String email;

    @DBRef
    private Department department;

    /**
     * by default lazy loading is false and we get all corresponding subject
     * when lazy is true we dont get the corresponding subjects by default. we need to write a query to get them
     */
    @DBRef
//    @DBRef(lazy = true)
    private List<Subject> subjects;

    @Transient
    private double percentage;

    public Student() {
    }

    public Student(String id, Department department) {
        this.id = id;
        this.department = department;
    }

    @PersistenceCreator
    public Student(String id, String name, String email, Department department, List<Subject> subjects) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.subjects = subjects;
    }

    public double getPercentage() {

        int total = 0;
        if (subjects != null && subjects.size() > 0) {
            for (Subject subject : subjects) {
                total += subject.getMarksObtained();
            }
            total = total / subjects.size();
//            return total/subjects.size();
        }
        return total;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
}
