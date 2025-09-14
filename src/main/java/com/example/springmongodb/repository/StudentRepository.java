package com.example.springmongodb.repository;

import com.example.springmongodb.entity.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {

    /**
     * Get Student by Name
     * @param name
     * @return
     */
    List<Student> findByName(String name);

    /**
     * Get Student by name and email
     * @param name
     * @param email
     * @return
     */
    Student findByNameAndEmail(String name, String email);

    /**
     * Get Students by name or email
     * @param name
     * @param email
     * @return
     */
    List<Student> findByNameOrEmail(String name, String email);


    /**
     * Get Students by department and department name
     * @param departmentName
     * @return
     */
    List<Student> findByDepartmentDepartmentName(String departmentName);


    /**
     * Find Subject by name
      * @param subjectName
     * @return
     */
    List<Student> findBySubjectsSubjectName(String subjectName);

    /**
     *  Find By Email is Like
     * @param email
     * @return
     */
    List<Student> findByEmailIsLike(String email);

    /**
     *  Find By Name Starts With
     * @param name
     * @return
     */
    List<Student> findByNameStartsWith(String name);

    /**
     * Find by department Id Ref
     * @param deptId
     * @return
     */
    List<Student> findByDepartmentId(String deptId);
}
