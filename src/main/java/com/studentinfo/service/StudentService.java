package com.studentinfo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentinfo.model.Student;
import com.studentinfo.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentrepository;
	
	public List<Student> getAllStudents(){
		return studentrepository.findAll();
	}
	
	public Optional<Student> getProductById(int id) {
		return studentrepository.findById(id);
	}
	
	public Student saveStudent(Student student) {
		return studentrepository.save(student);
	}
	
	public void deleteStudentById(int id) {
		studentrepository.deleteById(id);
	}
}
