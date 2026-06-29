package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.Student;
import com.example.demo.excption.StudentNotFoundException;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    private List<Student> students = new ArrayList<>();

    public RestController() {
        students.add(new Student(1, "ANdds"));
        students.add(new Student(2, "vsbs"));
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        throw new StudentNotFoundException(
                "Student Not Found with id " + id);
    }
}