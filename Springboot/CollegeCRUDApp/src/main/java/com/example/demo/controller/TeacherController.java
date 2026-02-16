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

import com.example.demo.dto.TeacherRequest;
import com.example.demo.model.Teacher;
import com.example.demo.service.TeacherService;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
	
	@Autowired
	private TeacherService ts ;
	
	
	@PostMapping("/add")
	public void add(@RequestBody TeacherRequest t) {
		
		ts.add(t);
		
	}
	
	@PostMapping("addAll")
	public void addAll(@RequestBody List<TeacherRequest> list) {
		ts.addAll(list);
	}
	
	@GetMapping("display")
	 public List<TeacherRequest> display(){
		return ts.display();
	}
	
	@PostMapping("search/{id}")
	public ResponseEntity<?> search(@PathVariable Integer id){
		
		TeacherRequest temp = ts.search(id);
		 if(temp == null) {
			 return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found !");
		 }
		 
		 return ResponseEntity.ok(temp);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<?> delete(@PathVariable Integer id){
		TeacherRequest temp = ts.delete(id);
		if(temp == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found !");
		}
		return ResponseEntity.ok(temp);

	}
	
	@PutMapping("update/{id}")
		public ResponseEntity<?> update(@RequestBody TeacherRequest t,@PathVariable Integer id){
			TeacherRequest temp = ts.update(t,id);
			
			if(temp == null) {
				return ResponseEntity
						.status(HttpStatus.NOT_FOUND)
						.body("Not Found");
			}
			return  ResponseEntity.ok(temp);
					
		}
	

}
