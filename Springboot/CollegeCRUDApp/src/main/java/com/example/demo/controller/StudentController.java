package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.StudentRequest;
import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService ss;
	
	@PostMapping("/add")        //localhost:8080/student/add
	public void add(@RequestBody StudentRequest s) {
		
		ss.add(s);
	}
	
	@PostMapping("addAll")
	public void addAll(@RequestBody List<StudentRequest> list) {
		ss.addAll(list);
	}
	
	
    @GetMapping("/display")        //
    public List<StudentRequest> display(){
           return ss.display();
    }
    
    @DeleteMapping("delete/{roll}")
    public ResponseEntity<?> delete(@PathVariable Integer roll){
     
    StudentRequest temp = ss.delete(roll);
    if(temp == null) {
    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found !!");
    }
    	return ResponseEntity.ok(temp);
    }
    
    @PostMapping("search/{roll}")
    public ResponseEntity<?> search(@PathVariable Integer roll){
    	  
    	StudentRequest temp = ss.search(roll);
    	if(temp == null) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found !!");
    	}
    	return ResponseEntity.ok(temp);
    }
    
    @PutMapping("update/{roll}")
    public ResponseEntity<?> update(@RequestBody StudentRequest s,@PathVariable Integer roll){
    	
    	StudentRequest temp = ss.update(s, roll);
    	if(temp == null) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found !");
    				
    	}
    	return ResponseEntity.ok(temp);
    	
    }
    
	


}
