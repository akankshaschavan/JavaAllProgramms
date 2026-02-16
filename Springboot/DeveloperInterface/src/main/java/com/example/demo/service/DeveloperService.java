package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Developer;

public interface DeveloperService {
	
	void add(Developer developer);
	
	List<Developer> display();
	
	Developer delete(Integer id);
	
	Developer update(Integer id,Developer developer);
	
	Developer search(Integer id);

}
