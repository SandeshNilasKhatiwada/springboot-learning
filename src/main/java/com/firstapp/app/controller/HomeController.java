package com.firstapp.app.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.firstapp.app.model.Student;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class HomeController {
    List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return students;
    }

    @PostMapping("/students")
    public String postMethodName(@RequestBody Student student) {
        addStudent(student);
        return "Added student: " + student.getName() + ", Phone: " + student.getPhone();
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable int id) {
        if (id < 0 || id >= students.size()) {
            return null; // or throw an exception
        }
        return students.get(id);
    }

}
