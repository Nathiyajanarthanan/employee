package com.example.springjpaapi.service;

import com.example.springjpaapi.model.Student;
import com.example.springjpaapi.repo.StudentRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo repo;

    // GET ALL STUDENTS
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // ADD STUDENT
    public Student addStudent(Student s) {
        s.setRno(0);
        return repo.save(s);
    }

    // GET STUDENT BY ROLL NUMBER
    public Optional<Student> getStudent(int rno) {
        return repo.findById(rno);
    }

    // UPDATE STUDENT
    public Student updateStudent(Student s) {
        return repo.save(s);
    }

    // DELETE STUDENT
    public void deleteStudent(int rno) {
        repo.deleteById(rno);
    }
}