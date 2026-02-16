package com.example.demo.model;

public class Student {
	private Integer roll;
	private String name;
	private Integer year;
	private Float marks;
	private String classTeacherName;
	private String course;
	private String div;
	
	public Student() {
		super();
		
	}

	public Student(Integer roll, String name, Integer year, Float marks, String classTeacherName, String course,String div) {
		
		super();
	
		this.roll = roll;
		this.name = name;
		this.year = year;
		this.marks = marks;
		this.classTeacherName = classTeacherName;
		this.course = course;
		this.div = div;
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

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public Float getMarks() {
		return marks;
	}

	public void setMarks(Float marks) {
		this.marks = marks;
	}

	public String getClassTeacherName() {
		return classTeacherName;
	}

	public void setClassTeacherName(String classTeacherName) {
		this.classTeacherName = classTeacherName;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getDiv() {
		return div;
	}

	public void setDiv(String div) {
		this.div = div;
	}

	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", year=" + year + ", marks=" + marks
				+ ", classTeacherName=" + classTeacherName + ", course=" + course + ", div=" + div + "]";
	}
	
	
	
	
	
}
