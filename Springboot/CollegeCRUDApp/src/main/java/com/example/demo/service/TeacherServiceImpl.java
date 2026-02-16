package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.TeacherRequest;
import com.example.demo.exception.InvalidEmailId;
import com.example.demo.exception.InvalidId;
import com.example.demo.exception.InvalidMobbileNumber;
import com.example.demo.model.Teacher;
import com.example.demo.repository.TeacherRepository;
@Service 
public class TeacherServiceImpl implements TeacherService {
	
	@Autowired
	private TeacherRepository tr;

	@Override
	public void add(TeacherRequest teacher) {
		String mob = teacher.getMob();
		if (mob.length() == 10) {
			if (mob.charAt(0) == '0' || mob.charAt(0) == '1' || mob.charAt(0) == '2' || mob.charAt(0) == '3'
					|| mob.charAt(0) == '4' || mob.charAt(0) == '5' || mob.charAt(0) == '6')
				throw new InvalidMobbileNumber("Invalid Mobile Number !!");

			for (int i = 0; i < mob.length(); i++) {

				if (!Character.isDigit(mob.charAt(i)))
					throw new InvalidMobbileNumber("Invalid Mobile number !!");

			}

			List<TeacherRequest> list = tr.findAll();
			for (TeacherRequest x : list) {
				if (mob.equals(x.getMob())) {
					throw new InvalidMobbileNumber("Mobile no Already Exists");
				}

			}
		} else

			throw new InvalidMobbileNumber("Invalid Mobile Number !!");
		     teacher.setMob(mob);

		Integer id = teacher.getId();

		if (id <= 0) {
			throw new InvalidId("Invalid is !!");
		}

		List<TeacherRequest> list1 = tr.findAll();
		for (TeacherRequest x : list1) {
			if (id.equals(x.getId())) {
				throw new InvalidId("Id Already Exists !!");
			}

		}
		teacher.setId(id);
		
		//email
		String email = teacher.getEmail();
		
		List<TeacherRequest> list2= tr.findAll();
		for(TeacherRequest x : list1) {
			if(email.equals(x.getEmail())) {
				throw new InvalidEmailId("Email Already Exists !!");
			}
		}
		teacher.setEmail(email);
       
		tr.save(teacher);

		
		
	}

	@Override
	public List<TeacherRequest> display() {
		// TODO Auto-generated method stub
		return tr.findAll();
	}

	@Override
	public TeacherRequest delete(Integer id) {
		// TODO Auto-generated method stub
		if(tr.findById(id).isPresent()) {
			
			TeacherRequest temp = tr.findById(id).get();
			tr.deleteById(id);
			return temp;
			
		}
		return null;
	}

	@Override
	public TeacherRequest update(TeacherRequest teacher, Integer id) {
		// TODO Auto-generated method stub
		return tr.save(teacher);
	}

	@Override
	public TeacherRequest search(Integer id) {
		// TODO Auto-generated method stub
		if(tr.findById(id).isPresent()) {
			
			TeacherRequest temp = tr.findById(id).get();
			
			return temp;
		}
		return null;
	}

	@Override
	public void addAll(List<TeacherRequest> list) {
		// TODO Auto-generated method stub
		tr.saveAll(list);
		
	}

}
