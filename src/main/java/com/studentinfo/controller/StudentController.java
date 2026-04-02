package com.studentinfo.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentinfo.model.Student;
import com.studentinfo.service.StudentService;

@RestController
@RequestMapping("/studentapi")
public class StudentController {

	@Autowired
	private StudentService studentservice;
	
	@GetMapping("/allstudents") 
	public List<Student> fetchAllStudents(){
		return studentservice.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public Optional<Student> fetchStudentById(@PathVariable int id){
		return Optional.ofNullable(studentservice.getProductById(id).orElseThrow());
	}
	
	@PostMapping("/addstudent")
	public Student savingStudent(@RequestBody Student student) {
		return studentservice.saveStudent(student);
	}
	
	@PutMapping("/updateproduct/{id}")
	public Student updateStudentById(@PathVariable int id, @RequestBody Student studentdata) {
		Student student = studentservice.getProductById(id).orElseThrow();
		
		student.setName(studentdata.getName());
		student.setDepartment(studentdata.getDepartment());
		student.setAge(studentdata.getAge());
		
		return studentservice.saveStudent(student);
	}
	
	@DeleteMapping("/deleteproduct/{id}")
	public void deleteById(@PathVariable int id) {
		studentservice.deleteStudentById(id);
	}	
}
