
package com.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.model.Student;
import com.repository.StudentRepository;

@RestController
public class StudentController {

	private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	@GetMapping("/students")
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}
}