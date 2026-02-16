
package com.example.demo.dto;

public class StudentResponse {

	private Integer roll;
	private String name;
	private String division;
	private Integer year;
	private String email;
	private Float marks;
	
	public StudentResponse() {
		super();
	}

	public StudentResponse(Integer roll, String name, String division, Integer year, String email, Float marks) {
		super();
		
		this.roll = roll;
		this.name = name;
		this.division = division;
		this.year = year;
		this.email = email;
		this.marks = marks;
		
	}

	public Integer getRoll() {
		return roll;
	}

	public void setRoll(Integer roll) {
		this.roll = roll;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDivision() {
		return division;
	}

	public void setDiv(String div) {
		this.division = div;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Float getMarks() {
		return marks;
	}

	public void setMarks(Float marks) {
		this.marks = marks;
	}

	
	@Override
	public String toString() {
		return "StudentResponse [roll=" + roll + ", name=" + name + ", division=" + division + ", year=" + year + ", email="
				+ email + ", marks=" + marks + "]";
	}
	public static StudentResponse toDTO(StudentResponse s) {
		StudentResponse temp = new StudentResponse();
	    
		temp.setRoll(s.getRoll());
		temp.setName(s.getName());
		temp.setMarks(s.getMarks());
		temp.setYear(s.getYear());
		temp.setDiv(s.getDivision());
		temp.setEmail(s.getEmail());
        
		return temp;
		
		}

}
