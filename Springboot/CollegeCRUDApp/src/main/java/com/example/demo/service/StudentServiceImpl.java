package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.StudentRequest;
import com.example.demo.exception.InvalidEmailId;
import com.example.demo.exception.InvalidId;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements  StudentService {
	
	@Autowired
	private StudentRepository sr;

	@Override
	public void add(StudentRequest student) {
		// TODO Auto-generated method stub
	Integer roll = student.getRoll();
	if(roll <= 0) {
		throw new InvalidId("Invalid Roll !!");
	}
	List<StudentRequest> list = sr.findAll();
	for(StudentRequest x : list) {
		if(roll.equals(x.getRoll())) {
			
			throw new InvalidId(" Already exists Roll no !!");
			
		}
	}
	
	String email = student.getEmail();
	List<StudentRequest> list1= sr.findAll();
	for(StudentRequest x : list1) {
		if(email.equals(x.getEmail())) {
			throw new InvalidEmailId("Email Already Exists !!");
		}
	}
		sr.save(student);
		
		
	}

	@Override
	public List<StudentRequest> display() {
		// TODO Auto-generated method stub
		return sr.findAll();
	}

	@Override
	public StudentRequest delete(Integer roll) {
		// TODO Auto-generated method stub
		if(sr.findById(roll).isPresent()) {
			
			StudentRequest temp = sr.findById(roll).get();
			sr.deleteById(roll);
			return temp;
			
		}
		return null;
	}

	@Override
	public StudentRequest update(StudentRequest student, Integer roll) {
		// TODO Auto-generated method stub
		return sr.save(student);
	}

	@Override
	public StudentRequest search(Integer roll) {
		// TODO Auto-generated method stub
		if(sr.findById(roll).isPresent()) {
			
			StudentRequest temp = sr.findById(roll).get();
			
			return temp;
		}
		return null;
	}

	@Override
	public void addAll(List<StudentRequest> list) {
		// TODO Auto-generated method stub
		sr.saveAll(list);
		
	}

}
