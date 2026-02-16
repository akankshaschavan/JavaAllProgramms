package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Hod {
    @Id
	private Integer id;
	private String name;
	private Float exp;
	private String username;
	private String password;
	private String email;
	private String mob;
	private String dept;
	private String role;
	public Hod() {
		super();
	}
	public Hod(Integer id, String name, Float exp, String username, String password, String email, String mob,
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
		return "Hod [id=" + id + ", name=" + name + ", exp=" + exp + ", username=" + username + ", password=" + password
				+ ", email=" + email + ", mob=" + mob + ", dept=" + dept + ", role=" + role + "]";
	}
	
	}
	