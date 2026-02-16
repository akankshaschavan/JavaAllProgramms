package tree;

import java.util.Objects;

public class Student1 implements Comparable<Student1> {

	private Integer roll;
	private String name;
	private Float marks;
	public Student1() {
		super();
	}
	public Student1(Integer roll, String name, Float marks) {
		super();
		this.roll = roll;
		this.name = name;
		this.marks = marks;
	}
	public Integer getRoll() {
		return roll;
	}
	@Override
	public int hashCode() {             //source then go to hashcode
		return Objects.hash(roll);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student1 other = (Student1) obj;
		return Objects.equals(roll, other.roll);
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
	public Float getMarks() {
		return marks;
	}
	public void setMarks(Float marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student1 [roll=" + roll + ", name=" + name + ", marks=" + marks + "]";
	}
	@Override
	public int compareTo(Student1 o) {
		// TODO Auto-generated method stub
		     // CompareTo : sorting by marks; also roll is unique(not duplicate)
		
       if(this.roll.equals(o.roll)) //unique
    	   return 0;
       int result = this.marks.compareTo(o.marks); // sorting
       if(result != 0) // 0 means object is duplicate
    	   return result;
       return this.roll.compareTo(o.roll); //marks same then sort by roll
		
		
		
	}
	
	

}
