package com.student.Student.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.Student.Entity.StudentClass;

@Repository
public interface studentRepo extends JpaRepository<StudentClass,Integer>{
	
	public Optional<StudentClass> findByName(String name);

}
