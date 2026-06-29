package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.StudentNotFoundException;

@RestController
public class Controller {

	@Autowired
	private StudentRepository repository;

	@GetMapping("/student/{id}")
	public Student getStudentById(@PathVariable int id) {

	    return repository.findById(id)
	            .orElseThrow(() ->
	                new StudentNotFoundException(
	                    "Student Not Found with id " + id));
	}
	@PostMapping("/student")
	public Student addStudent(@RequestBody Student student) {
		return repository.save(student);
	}
}