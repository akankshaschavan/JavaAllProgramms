package com.example.demo.dto;

import com.example.demo.model.Hod;

public class HodRequest {
	
   
	private Integer id;
	private String name;
	private Float exp;
	private String username;
	private String password;
	private String email;
	private String mob;
	private String dept;
	private String role;
	public HodRequest() {
		super();
	}
	public HodRequest(Integer id, String name, Float exp, String username, String password, String email, String mob,
			String dept, String role) {
		super();
		this.id = id;
		this.name = name;
		this.exp = exp;
		this.username = username;
		this.password = password;
		this.email = email;
		this.mob = mob;
		this.dept = dept;
		this.role = role;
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
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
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
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	
@Override
	public String toString() {
		return "HodRequest [id=" + id + ", name=" + name + ", exp=" + exp + ", username=" + username + ", password="
				+ password + ", email=" + email + ", mob=" + mob + ", dept=" + dept + ", role=" + role + "]";
	}

public static Hod toEntity(HodRequest h) {
		
		Hod temp = new Hod();
		
		temp.setName(h.getName());
		temp.setId(h.getId());
		temp.setEmail(h.getEmail());
	    temp.setPassword(h.getPassword());
		temp.setRole("Hod");
		temp.setExp(h.getExp());
		temp.setMob(h.getMob());
		temp.setDept(h.getDept());
		
		temp.setUsername(h.getName() + h.getId());
		//"Pallavi"+111
		return temp;
		

	}
	
	

}
