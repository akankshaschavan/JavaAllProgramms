package multipleinterface;

import java.util.Scanner;

class  Student implements studentInfo,StudentMarks{
	 int id;
	 String name;
	 Float marks;
	 
	 public void getInfo() {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter id :" );
		 id = sc.nextInt();
		 System.out.println("Enter name :");
		 name = sc.next();
		
		 }
	 public void getMarks() {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter marks");
		 marks = sc.nextFloat();
	 }
	 
	 void display() {
		 System.out.println("Id : " +id);
		 System.out.println("Name : " +name);
		 System.out.println("Marks :" +marks);
	 }

}
