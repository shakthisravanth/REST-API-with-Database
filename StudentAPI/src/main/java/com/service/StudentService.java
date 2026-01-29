package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.model.Student;
import com.repository.StudentRepository;

@Service
public class StudentService {

		private final StudentRepository studentRepository;

		public StudentService(StudentRepository studentRepository) {
				this.studentRepository = studentRepository;
		}

		public List<Student> getAllStudents() {
				return studentRepository.findAll();
		}

		public Student addStudent(Student student) {
				return studentRepository.save(student);
		}

		public Student getStudentById(int id) {
				Optional<Student> student = studentRepository.findById(id);
				return student.orElse(null);
		}
}