package com.example.demo.service;

import java.util.ArrayList;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {
Integer id;
private List<Employee>employees = new ArrayList<>();

@Override
public void add(Employee emp) {
	// TODO Auto-generated method stub
	employees.add(emp);
	
}

@Override
public List<Employee> display() {
	// TODO Auto-generated method stub
	return employees;
}
@Override
public Employee search(Integer id) {
    for (Employee x : employees) {
        if (x.getId().equals(id)) {
            return x;
        }
    }
    return null;
}


@Override
public Employee delete(Integer id) {
	// TODO Auto-generated method stub
	Employee del = null;
	for(Employee x : employees) {
		if(x.getId() == id) {
			del = x;
			employees.remove(x);
			break;
		}
	}
	return del;
}

@Override
 public void update(Employee emp, Integer id) {
	// TODO Auto-generated method stub
	delete(id);
	add(emp);
}


}
