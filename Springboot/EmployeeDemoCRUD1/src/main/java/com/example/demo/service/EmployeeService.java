package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Employee;

public interface EmployeeService {
	
	void add(Employee emp);
	
	List<Employee> display();
	
	public Employee search(Integer Id);
	
	Employee delete(Integer id);
	
	public void update(Employee emp ,Integer id);

}
