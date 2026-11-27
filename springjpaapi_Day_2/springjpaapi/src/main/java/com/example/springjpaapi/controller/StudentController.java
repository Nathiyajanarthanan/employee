package com.example.springjpaapi.controller;

import com.example.springjpaapi.model.Student;
import com.example.springjpaapi.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService service;

    // GET ALL
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // GET BY ROLL NUMBER
    @GetMapping("/{rno}")
    public Optional<Student> getStudent(@PathVariable int rno) {
        return service.getStudent(rno);
    }

    // POST
    @PostMapping
    public Student addStudent(@RequestBody Student s) {
        return service.addStudent(s);
    }

    // PUT
    @PutMapping
    public Student updateStudent(@RequestBody Student s) {
        return service.updateStudent(s);
    }

    // DELETE
    @DeleteMapping("/{rno}")
    public String deleteStudent(@PathVariable int rno) {
        service.deleteStudent(rno);
        return "Student deleted successfully";
    }
}