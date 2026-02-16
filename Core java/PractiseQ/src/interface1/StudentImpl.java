package interface1;

import java.util.Scanner;

class StudentImpl implements Student{
	int id;
	String name;
	Float marks;
	
	public void input() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id :");
		id = sc.nextInt();
		System.out.println("Enter name");
		name = sc.next();
		System.out.println("Enter marks");
		marks = sc.nextFloat();
		
	}
	public void display() {
		System.out.println("Student details are :");
		System.out.println("Id :" +id);
		System.out.println("Name :" +name);
		System.out.println("Marks :" +marks);
	}

}
