package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.HodRequest;
import com.example.demo.exception.InvalidDept;
import com.example.demo.exception.InvalidEmailId;
import com.example.demo.exception.InvalidId;
import com.example.demo.exception.InvalidMobbileNumber;
import com.example.demo.model.Hod;
import com.example.demo.repository.HodRepository;

@Service
public class HodServiceImpl implements HodService {

	@Autowired
	private HodRepository hr;

	@Override
	public void add(HodRequest hodrequest) {
		// TODO Auto-generated method stub
		// mob
		String mob = hodrequest.getMob();
		if (mob.length() == 10) {
			if (mob.charAt(0) == '0' || mob.charAt(0) == '1' || mob.charAt(0) == '2' || mob.charAt(0) == '3'
					|| mob.charAt(0) == '4' || mob.charAt(0) == '5' || mob.charAt(0) == '6')
				throw new InvalidMobbileNumber("Invalid Mobile Number !!");

			for (int i = 0; i < mob.length(); i++) {

				if (!Character.isDigit(mob.charAt(i)))
					throw new InvalidMobbileNumber("Invalid Mobile number !!");

			}

			List<HodRequest> list = hr.findAll();
			for (HodRequest x : list) {
				if (mob.equals(x.getMob())) {
					throw new InvalidMobbileNumber("Mobile no Already Exists");
				}

			}
		} else

			throw new InvalidMobbileNumber("Invalid Mobile Number !!");
		hodrequest.setMob(mob);
		// id
		Integer id = hodrequest.getId();

		if (id <= 0) {
			throw new InvalidId("Invalid is !!");
		}

		List<HodRequest> list1 = hr.findAll();
		for (HodRequest x : list1) {
			if (id.equals(x.getId())) {
				throw new InvalidId("Id Already Exists !!");
			}

		}

		hodrequest.setId(id);

		// email

		String email = hodrequest.getEmail();
		List<HodRequest> list2 = hr.findAll();
		for (HodRequest x : list2) {
			if (email.equals(x.getEmail())) {
				throw new InvalidEmailId("Email Already Exists !!");
			}
		}

		hodrequest.setEmail(email);

		// dept
		String dept = hodrequest.getDept();
		List<String> depts = List.of("CS","IT","E&TC","ElECTRICAL","CIVIL","MECH","AIDS");
		
		if(!depts.contains(hodrequest.getDept().toUpperCase())) {
		throw new InvalidDept("Enter valid Department");
		}
		hr.save(hodrequest);

	}

	@Override
	public List<HodRequest> display() {
		// TODO Auto-generated method stub
		return hr.findAll();
	}

	@Override
	public HodRequest delete(Integer id) {
		// TODO Auto-generated method stub
		if (hr.findById(id).isPresent()) {

			HodRequest temp = hr.findById(id).get();
			hr.deleteById(id);
			return temp;

		}
		return null;
	}

	@Override
	public HodRequest update(HodRequest hodrequest, Integer id) {
		// TODO Auto-generated method stub
		if (id == null || id <= 0) {
			throw new RuntimeException("Invalid ID");
		}

		if (!hr.existsById(id)) {
			return null;
		}

		hodrequest.setId(id);

		return hr.save(hodrequest);
	}

	@Override
	public HodRequest search(Integer id) {
		// TODO Auto-generated method stub
		if (hr.findById(id).isPresent()) {

			HodRequest temp = hr.findById(id).get();

			return temp;
		}
		return null;
	}

	@Override
	public void addAll(List<HodRequest> list) {
		// TODO Auto-generated method stub
		hr.saveAll(list);
		
	}

}
