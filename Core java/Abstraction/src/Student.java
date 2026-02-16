import java.util.Scanner;

public class Student extends Person {

	
	private Integer roll ;
	private String div;
	private float marks;
	
	
public Student() {
		super();
	}


public Student(Integer roll, String div, float marks) {
	super();
	this.roll = roll;
	this.div = div;
	this.marks = marks;
}



public Integer getRoll() {
	return roll;
}


public void setRoll(Integer roll) {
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


@Override
public void accept() {
	// TODO Auto-generated method stub
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Student details");
	System.out.println("Enter roll");
	roll = sc.nextInt();
	System.out.println("Enter name");
	name = sc.next();
	System.out.println("Enter age");
	age = sc.nextInt();
	System.out.println("Enter address");
	address = sc.next();
	System.out.println("Enter mob");
	mob = sc.next();
	System.out.println("Enter Div");
	div = sc.next();
	System.out.println("Enter marks");
	marks = sc.nextFloat();
	

}

@Override
public void display() {
	System.out.println("\nRoll no :" +roll);
	System.out.println("\nname    :" +name);
	System.out.println("\nage     :" +age);
	System.out.println("\naddress :" +address);
	System.out.println("\nmob     :" +mob);
	System.out.println("\nDiv     :" +div);
	System.out.println("\nmarks   :" +marks);

}

}