
public class Student extends Person{
	private int roll;
	private String div;
	private float marks;
	public Student(String name, int age, String address, String mob, String dob, int roll, String div, float marks) {
		super(name, age, address, mob, dob);
		this.roll = roll;
		this.div = div;
		this.marks = marks;
	}
	public Student() {
		super();
			
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getDiv() {
		return div;
	}
	public void setDiv(String div) {
		this.div = div;
	}
	public float getMarks() {
		return marks;
	}
	public void setMarks(float marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", div=" + div + ", marks=" + marks + ", toString()=" + super.toString() + "]";
	}
	
	
	
	
	

}
