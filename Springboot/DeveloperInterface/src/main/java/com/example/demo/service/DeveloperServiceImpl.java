package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.model.Developer;
import com.example.demo.repository.DeveloperRepository;

@Service
public class DeveloperServiceImpl implements DeveloperService {
	
	@Autowired
	private DeveloperRepository dr;
	
	@Override
	public void add(Developer developer) {
		dr.save(developer);
	}
	
	@Override
	public List<Developer> display(){
		return dr.findAll();
		}
	
	@Override
	public Developer delete(Integer id) {
		if(dr.findById(id).isPresent()) {
			Developer temp = dr.findById(id).get();
			dr.deleteById(id);
			return temp;
		}
		return null;
	}
	
	@Override
	public Developer search(Integer id) {
		if(dr.findById(id).isPresent()) {
			Developer temp = dr.findById(id).get();
			return temp;
		}
		return null;
	}
	
	@Override
	public Developer update(Integer id,Developer developer) {
		Developer temp = dr.findById(id).get();
		return dr.save(temp);

	}
	
	
	
}
