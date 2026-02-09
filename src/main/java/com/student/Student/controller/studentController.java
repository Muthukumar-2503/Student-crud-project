package com.student.Student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.student.Student.Entity.StudentClass;
import com.student.Student.service.studentService;

@RestController
public class studentController {
	@Autowired
	studentService service;
	@GetMapping("/getAllStudents")
	public List<StudentClass>getAllStudents() {
		return service.getAllStudent();
	}
	@GetMapping("/getStudent/{studentId}")
	public StudentClass getStudentById(@PathVariable Integer studentId) {
		return service.getStudentById(studentId);
	}
	@DeleteMapping("/deleteAllStudent")
	public void deleteAllStudent() {
		service.deleteAllStudent();
	}
	@PutMapping("/update/{studentId}")
	public void updateStudentById(@PathVariable Integer studentId,@RequestBody StudentClass s) {
		service.updateStudentById(studentId, s);
	}
	@PostMapping("/createStudent")
	public void createStudent(@RequestBody StudentClass s) {
		service.createStudent(s);
	}
	@DeleteMapping("/delete/{studentId}")
	public void deleteStudentById(@PathVariable Integer studentId) {
		service.deleteStudentById(studentId);
	}
	@GetMapping("/getByName/{name}")
	public StudentClass getByName(@PathVariable String name) {
		return service.getByName(name);
	}

}
