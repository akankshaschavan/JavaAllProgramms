package main;

import java.util.List;
import java.util.Scanner;

import model.Employee;
import service.EmployeeService;


public class TestEmployeeJDBC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Scanner sc = new Scanner(System.in);
			String name;
			Integer id;
			Float salary;
			Employee temp;
			
			 List<Employee> result;
			
			EmployeeService es = new EmployeeService();
			while(true) {
				System.out.println("""
						1.insert
						2.Display
						3.Search By Id
						4.Search By Name
						5.Delete By Id
						6.Update
						7.Exit
						Enter your choise
						
						""");
				int ch = sc.nextInt();
				
				switch(ch) {
				case 1 :
					System.out.println("Enter Student Details");
					System.out.println("Enter name:");
					name = sc.next();
					System.out.println("Enter Id :");
					id = sc.nextInt();
					System.out.println("Enter Salary");
					salary = sc.nextFloat();
					
					es.insert(new Employee(id,name,salary));
					break;
					
				case 2:
					result = es.display(); //result : list
					result.forEach(System.out::println);
					break;
					
				case 3:
					System.out.println("Enter id");
					id = sc.nextInt();
					 temp = es.search(id);
					if(temp == null)
						System.out.println("Not Found");
					else
						System.out.println(temp);
					break;
					
				case 4:
					System.out.println("Enter name :");
					name = sc.next();
					result = es.search(name);//list
					result.forEach(System.out::println);
					break;
					
				case 5:
					System.out.println("Enter id");
					id = sc.nextInt();
					
					if(!es.delete(id))
						System.out.println("Not Found");
					
					break;
					
				case 6 :
				
				    System.out.println("Enter id to update:");
				    id = sc.nextInt();

				    System.out.println("Enter new name:");
				    name = sc.next();

				    System.out.println("Enter new salary:");
				    salary = sc.nextFloat();

				    temp = new Employee(id, name, salary);

				    if (es.update(temp)) {
				        System.out.println("Employee updated successfully");
				    } else {
				        System.out.println("Employee not found");
				    }
				    break;
					
				case 7 : System.exit(0);
					
				default:System.out.println("Invalid Choise !!");
                 }
				
			}
			
			
		}catch(Exception e) {
			
			e.printStackTrace();
			
		}

	}

}
