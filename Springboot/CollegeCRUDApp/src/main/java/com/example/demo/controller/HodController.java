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

import com.example.demo.dto.HodRequest;
import com.example.demo.model.Hod;
import com.example.demo.service.HodService;

@RestController
@RequestMapping("/hod")
public class HodController {
	
	@Autowired(required = true)
	 HodService hs;
	
	@PostMapping("/add")
	public void add(@RequestBody HodRequest hod) {
		
		hs.add(hod);
	}
	
	@PostMapping("addAll")
	public void addAll(@RequestBody List<HodRequest> list) {
		hs.addAll(list);
	}
	
	@GetMapping("/display")
	
	public List<HodRequest> display(){
		 return hs.display();
	}
	
	@PostMapping("search/{id}")
	
	public ResponseEntity<?> search(@PathVariable Integer id){
		
		HodRequest temp = hs.search(id);
		if(temp == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found !");
		}
		return ResponseEntity.ok(temp);
		
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<?> delete(@PathVariable Integer id){
		HodRequest temp = hs.delete(id);
		if(temp == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found !");
		}
		
		return ResponseEntity.ok(temp);
	}
	
	@PutMapping("update/{id}")
	public ResponseEntity<?> update(@RequestBody HodRequest h,@PathVariable Integer id){
		
		HodRequest temp = hs.update(h, id);
		if(temp == null) {
			
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(" Not Found !");
			
		}
		return ResponseEntity.ok(temp);
	}
	
	
		

}
