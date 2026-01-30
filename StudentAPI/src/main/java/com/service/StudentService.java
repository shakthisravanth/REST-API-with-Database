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
		
		public Student updateStudent(int id, Student updatedStudent) {
			Student existingStudent = getStudentById(id);
		
			if (existingStudent == null) {
				return null;
			}
		
			existingStudent.setName(updatedStudent.getName());
			existingStudent.setAge(updatedStudent.getAge());
		
			return studentRepository.save(existingStudent);
		}	
		public boolean deleteStudent(int id) {
			Student existingStudent = getStudentById(id);

			if (existingStudent == null) {
					return false;
			}

			studentRepository.deleteById(id);
			return true;
		}

}