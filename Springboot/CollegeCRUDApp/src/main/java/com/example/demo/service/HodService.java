
	
package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.HodRequest;



	public interface HodService {
		
		void add(HodRequest hodrequest);
		
		List<HodRequest>  display();
		
		HodRequest delete(Integer id);
		
		HodRequest update(HodRequest hodrequest,Integer id);
		
		HodRequest search(Integer id);
		
		void addAll(List<HodRequest> list);
		

	}



