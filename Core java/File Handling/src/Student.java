import java.io.Serializable;
 
//seriallizable convert object into bytes to store it permnantly
public class Student implements Serializable{

	private Integer roll;
	private String name;
	private Float marks;
	public Student() {
		super();
	}
	public Student(Integer roll, String name, Float marks) {
		super();
		this.roll = roll;
		this.name = name;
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
	public Float getMarks() {
		return marks;
	}
	public void setMarks(Float marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", marks=" + marks + "]";
	} 
	
	
	

}
