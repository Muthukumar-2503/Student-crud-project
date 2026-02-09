package com.student.Student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.student.Student.Entity.StudentClass;
import com.student.Student.Repository.studentRepo;

@Service
public class studentService {
	@Autowired
	studentRepo repo;
	
	public List<StudentClass> getAllStudent() {
		return repo.findAll();
	}
	
	public void createStudent(StudentClass s) {
		repo.save(s);
	}
	
	public void updateStudentById(Integer studentId,StudentClass s) {
		s.setStudentId(studentId);
		repo.save(s);
	}
	
	public void deleteAllStudent() {
		repo.deleteAll();
	}
	
	public StudentClass getStudentById(Integer studentId) {
		return repo.findById(studentId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found"));
	}
	
	public void deleteStudentById(Integer studentId) {
		repo.deleteById(studentId);
	}
	
	public StudentClass getByName(String name) {
		return repo.findByName(name).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));
	}
	


}
