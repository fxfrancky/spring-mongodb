package com.example.springmongodb.controller;

import com.example.springmongodb.entity.Student;
import com.example.springmongodb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping("/getByID/{id}")
    public Student getStudentByID(@PathVariable String id) {
    return studentService.getStudentByID(id);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents(){
        return studentService.findAllStudents();
    }

    @PutMapping("/update")
    public Student updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudentByID(@PathVariable String id) {
        return studentService.deleteStudent(id);
    }

    @GetMapping("/studentsByName/{name}")
    public List<Student> getStudentsByName(@PathVariable String name) {
        return studentService.getStudentsByName(name);
    }

    @GetMapping("/studentsByNameAndEmail")
    public Student getStudentByNameAndEmail(@RequestParam String name, @RequestParam String email){
        return studentService.getStudentsByNameAndEmail(name, email);
    }

    @GetMapping("/studentsByNameOrEmail")
    public List<Student> getStudentByNameOrEmail(@RequestParam String name, @RequestParam String email){
        return studentService.getStudentsByNameOrEmail(name, email);
    }

    @GetMapping("/allWithPagination")
    public List<Student>  getAllStudentWithPagination(@RequestParam int pageNo,@RequestParam int pageSize){
        return studentService.getAllStudentWithPagination(pageNo, pageSize);
    }

    @GetMapping("/allWithSorting")
    public List<Student>  allWithPagination(){
        return studentService.getAllStudentsWithSorting();
    }

    @GetMapping("/byDepartmentName")
    public List<Student> getStudentsByDepartmentName(@RequestParam String departmentName){
        return studentService.findByDepartmentDepartmentName(departmentName);
    }

    @GetMapping("/bySubjectName")
    public List<Student> getStudentsBySubjectsSubjectName(@RequestParam String subjectName){
        return studentService.bySubjectName(subjectName);
    }

    @GetMapping("/emailLike")
    public List<Student> getStudentsByEmailLike(@RequestParam String email){
        return studentService.emailLike(email);
    }

    @GetMapping("/nameStartsWith")
    public List<Student> nameStartsWith(@RequestParam String name){
        return studentService.nameStartsWith(name);
    }

    @GetMapping("/byDepartmentId")
    public List<Student> byDepartmentId(@RequestParam String departmentId){
        return studentService.findByDepartmentId(departmentId);
    }
}
