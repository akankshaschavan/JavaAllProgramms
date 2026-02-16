package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.HodRequest;
@Repository
public interface HodRepository extends JpaRepository<HodRequest,Integer> {
	

}
