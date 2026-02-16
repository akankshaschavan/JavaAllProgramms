import java.util.Scanner;
public class TestEmployee {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter Employee details:");
		System.out.println("Emter name of employee");
		 String name = sc.next();
		System.out.println("Enter Id");
	     int id = sc.nextInt();
		System.out.println("Enter salary");
		float salary = sc.nextFloat();
		  
		Employee e = new Employee();
		
		e.setId(id);
    	e.setName(name);
		e.setSalary(salary);
		
		System.out.println("Name is :" +e.getId());
		System.out.println("ID is  :" + e.getName());
		System.out.println("Salary is:"+e.getSalary());
		
	}

}