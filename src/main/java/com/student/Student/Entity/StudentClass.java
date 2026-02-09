package com.student.Student.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class StudentClass {
	@Id
	Integer studentId;
	String name;
	Integer age;
	String className;
	String section;
	

}
