package com.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.model.Student;
import com.service.StudentService;

@RestController
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping("/students")
	public List<Student> getAllStudents() {
		return studentService.getAllStudents();
	}

	@PostMapping("/students")
	public Student addStudent(@RequestBody Student student) {
		return studentService.addStudent(student);
	}

	@GetMapping("/students/{id}")
	public Student getStudentById(@PathVariable int id) {
		return studentService.getStudentById(id);
	}

	@PutMapping("/students/{id}")
	public Student updateStudent(@PathVariable int id,@RequestBody Student student) {

		return studentService.updateStudent(id, student);
	}

	@DeleteMapping("/students/{id}")
	public String deleteStudent(@PathVariable int id) {
		boolean deleted = studentService.deleteStudent(id);

		if (deleted) {
			return "Student deleted successfully";
		} else {
			return "Student not found";
		}
	}
}