
import java.util.Scanner;
public class TestEmployee{
	public static void main (String args[]) {
		 String name;
		 int age;
		 String address;
		 String mob;
		 String dob;
		 int id;
		 float salary;
		 
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter Employee details");
		 System.out.println("Enter Employee name");
		 name = sc.next();
		 System.out.println("Enter Employee Age");
		 age = sc.nextInt();
		 System.out.println("Enter Employee address");
		 address = sc.next();
		 System.out.println("Enter Employee Mob no");
		 mob = sc.next();
		 System.out.println("Enter Employee DOB");
		 dob = sc.next();
		 System.out.println("Enter Employee Id");
		 id = sc.nextInt();
		 System.out.println("Enter Employee Salary");
		 salary = sc.nextFloat();
		 
		 Employee e = new Employee(name, age, address, mob, dob,id,salary);
		 System.out.println("Employee details are :");
		 System.out.println(e);
		 
	}
}