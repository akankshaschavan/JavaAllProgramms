
	
	package com.example.demo.service;

	import java.util.List;

import com.example.demo.dto.TeacherRequest;

	public interface TeacherService {
		
		void add(TeacherRequest teacher);
		
		List<TeacherRequest>  display();
		
		TeacherRequest delete(Integer id);
		
		TeacherRequest update(TeacherRequest teacher,Integer id);
		
		TeacherRequest search(Integer id);
		
		void addAll(List<TeacherRequest> list);
		

	}



