package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.StudentRequest;


public interface StudentService {
	
	void add(StudentRequest student);
	
	List<StudentRequest>  display();
	
	StudentRequest delete(Integer roll);
	
	StudentRequest update(StudentRequest student,Integer roll);
	
	StudentRequest search(Integer roll);
	
	void addAll(List<StudentRequest> list);
	

}
