
import java.util.List;

import java.util.Scanner;

public class EmployeeService {
	public Employee add() {
		Scanner sc = new Scanner(System.in);
	 String name;
	 Integer age;
	 String mob;
	 String address;
	  int id;
	 String department;
	 float salary ;
	 String cntHolidays;
	
	   
	 System.out.println("Enter name");
	 name = sc.next();
	 System.out.println("Enter age");
	 age = sc.nextInt();
	 System.out.println("Enter mob");
	 mob = sc.next();
	 System.out.println("Enter address");
	 address = sc.next();
	 System.out.println("Enter id:");
		id = sc.nextInt();
		
		System.out.println("Enter dept:");
		department = sc.next();
		System.out.println("Enter salary:");
		salary = sc.nextFloat();
	 System.out.println("Enter Holidays");
	 cntHolidays = sc.next();
	 return new Employee(name,age,mob,address,id,department,salary,cntHolidays);
	}
	public void display(Employee x) {
		System.out.println(x);
	}
	public void display(List<Employee> emp) {
		for(Employee x: emp) {
			System.out.println(x);
		}
	}
	public int search(List<Employee> emp,int id) {
		for(int i=0;i<emp.size();i++) {
			if(emp.get(i).getId() == id)
				return i;
		}
		return -1;
	}
	public boolean delete(List<Employee> emp,int id) {
		for(Employee x :emp) {
			if(x.getId() == id) {
				emp.remove(x);
				return true;
			}
		}
		return false;
	}
	public boolean searchByInput(List<Employee> emp,String input) {
		for(Employee x: emp) {
			if(x.getName().equalsIgnoreCase(input) || x.getDepartment().equalsIgnoreCase(input) 
				|| x.getAddress().equalsIgnoreCase(input)) {
				display(x);
				return true;
			}
		}
		return false;
	}
	
	
	 

}
