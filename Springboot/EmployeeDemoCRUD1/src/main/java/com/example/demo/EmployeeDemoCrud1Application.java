package com.example.demo;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import com.example.demo.service.EmployeeServiceImpl;

@SpringBootApplication
public class EmployeeDemoCrud1Application {

    private final EmployeeServiceImpl employeeServiceImpl;

    EmployeeDemoCrud1Application(EmployeeServiceImpl employeeServiceImpl) {
        this.employeeServiceImpl = employeeServiceImpl;
    }

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		ConfigurableApplicationContext context = SpringApplication.run(EmployeeDemoCrud1Application.class,args);
		
		EmployeeService es = context.getBean(EmployeeService.class);
		Integer id;
		String name;
		Float salary;
		List<Employee>result;
		Employee temp;
		
		while(true) {
			System.out.println("""
					1.Add
					2.Display
					3.Search
					4.Delete
					5.Update
					6.Exit
					Enter a choise :
					
					""");
			int ch = sc.nextInt();
		
		switch(ch) {
		
		case 1:
			System.out.println("Enter Employee Details :");
			System.out.println("Enter Employee Id");
			id = sc.nextInt();
			System.out.println("Enter Employee Name");
			name = sc.next();
			System.out.println("Enter Employee Salary");
			salary = sc.nextFloat();
			es.add(new Employee(id,name,salary));
			
		case 2:
			result = es.display();
			result.forEach(System.out::println);
//			if(result.isEmpty()) {
//				System.out.println("Not Found");
//			}
//			else {
//			result.forEach(System.out::println);
//			}
			break;
			
		case 3:
			System.out.println("Enter Employee Id");
			id = sc.nextInt();
			temp = es.search(id);
			if(temp == null)
				System.out.println("Not Found !!");
			else
				System.out.println(temp);
			
		   break;
			
		case 4:
			System.out.println("Enter Id");
			id = sc.nextInt();
			temp = es.delete(id);
			if(temp == null)
				System.out.println("Not Found");
			else
				System.out.println("Deleted !!");
			break;
			
		case 5:
			System.out.println("Enter Id");
			id = sc.nextInt();

			System.out.println("Enter name");
			name = sc.next();

			System.out.println("Enter salary ");
			salary = sc.nextFloat();

			temp = new Employee(id, name, salary);

			es.update(temp, id);

	
			break;
		case 6:
			System.exit(0);
			break;
			
		default:System.out.println("INVALID CHOISE !! ");
		 }
	  }
		
	}

}
