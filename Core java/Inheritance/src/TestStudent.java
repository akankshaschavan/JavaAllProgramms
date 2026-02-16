import java.util.Scanner;
public class TestStudent {

	public static void main(String[] args) {
		
			Scanner sc = new Scanner(System.in);
			 String name;
			 int age;
			 String address;
			 String mob;
			 String dob;
			 int roll;
			 String div;
			 float marks;
			 
			 
			 
			 System.out.println("Enter a student details");
			 
			 System.out.println("Enter a student name");
			 name = sc.next();
			 System.out.println("Enter a Age");
			 age = sc.nextInt();
			 System.out.println("Enter a Address");
			 address = sc.next();
			 System.out.println("Enter a Mobile number");
			 mob = sc.next();
			 System.out.println("Enter DOB");
			 dob = sc.next();
			 System.out.println("Enter Roll number");
			 roll = sc.nextInt();
			 System.out.println("Enter Division");
			 div = sc.next();
			 System.out.println("Enter Marks");
			 marks = sc.nextFloat();
			 
			 Student s1 = new Student(name,age,address,mob,dob,roll,div,marks);
			 System.out.println("Student details are:");
			 System.out.println(s1);
			 
		
			 

	}

}
