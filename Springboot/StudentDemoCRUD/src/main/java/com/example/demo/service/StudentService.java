package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Student;

public interface StudentService {
	
	void add(Student s);
	
	List<Student> display();
	
	public Student search(Integer roll);
	
	List<Student> searchByClassTeacherName(String classTeacherName);
	
	List<Student>searchByDivision(String div);
	
	Student delete(Integer roll);
	
	public void update(Student s,Integer roll);
	
	
	

}
