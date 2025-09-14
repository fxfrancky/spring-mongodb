package com.example.springmongodb.service;

import com.example.springmongodb.entity.Student;
import com.example.springmongodb.repository.DepartmentRepository;
import com.example.springmongodb.repository.StudentRepository;
import com.example.springmongodb.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private SubjectRepository subjectRepository;


    public Student createStudent(Student student) {
        if (student.getDepartment() != null) {
            departmentRepository.save(student.getDepartment());
        }
        if(student.getSubjects() != null && student.getSubjects().size() > 0) {
            subjectRepository.saveAll(student.getSubjects());
        }
        return studentRepository.save(student);
    }
    
    public Student getStudentByID(String id) {
        return studentRepository.findById(id).orElse(null);
    }

    public List<Student> findAllStudents(){
        return studentRepository.findAll();
    }

    public  Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    public String deleteStudent(String id) {
         studentRepository.deleteById(id);
         return "Successfully deleted student with id: " + id;
    }

    public List<Student> getStudentsByName(String name){
        return studentRepository.findByName(name);
    }

    public Student getStudentsByNameAndEmail(String name, String email){
        return studentRepository.findByNameAndEmail(name, email);
    }

    public List<Student> getStudentsByNameOrEmail(String name, String email){
        return studentRepository.findByNameOrEmail(name, email);
    }

    public List<Student> getAllStudentWithPagination(int pageNo, int pageSize){

        PageRequest pageRequest = PageRequest.of(pageNo-1, pageSize);
        return studentRepository.findAll(pageRequest).getContent();
    }

    public List<Student> getAllStudentsWithSorting(){

        Sort sort = Sort.by(Sort.Direction.ASC, "name","email");
        return studentRepository.findAll(sort);
    }

    public List<Student> findByDepartmentDepartmentName(String departmentName){

        return studentRepository.findByDepartmentDepartmentName(departmentName);
    }


    public List<Student> bySubjectName(String subjectName){

        return studentRepository.findBySubjectsSubjectName(subjectName);
    }

    public List<Student> emailLike(String email){

        return studentRepository.findByEmailIsLike(email);
    }

    public List<Student> nameStartsWith(String name){
        return studentRepository.findByNameStartsWith(name);
    }

    public List<Student> findByDepartmentId(String deptId){
        return studentRepository.findByDepartmentId(deptId);
    }
}
