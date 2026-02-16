package com.example.demo.dto;

import com.example.demo.model.Hod;

public class HodResponse {
	
	private Integer id;
	private String name;
	private Float exp;
	private String email;
	private String mob;
	private String dept;
	
	public HodResponse() {
		super();
	}
	public HodResponse(Integer id, String name, Float exp, String email, String mob, String dept) {
		super();
		this.id = id;
		this.name = name;
		this.exp = exp;
		this.email = email;
		this.mob = mob;
		this.dept = dept;
	
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Float getExp() {
		return exp;
	}
	public void setExp(Float exp) {
		this.exp = exp;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	
	@Override
	public String toString() {
		return "HodResponse [id=" + id + ", name=" + name + ", exp=" + exp + ", email=" + email + ", mob=" + mob
				+ ", dept=" + dept + "]";
	}
	
	public static HodResponse toDTO(Hod h) {
		HodResponse temp = new HodResponse();
		temp.setId(h.getId());
		temp.setEmail(h.getEmail());
		temp.setDept(h.getDept());
		temp.setExp(h.getExp());
		temp.setMob(h.getMob());
		temp.setName(h.getName());
		return temp;
	}
	

}
