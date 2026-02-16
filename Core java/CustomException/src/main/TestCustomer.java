package main;
import java.util.ArrayList;
import java.util.Scanner;

import exception.IdNotFoundException;
import exception.NameNotFoundException;

import model.Customer;
import service.CustomerService;

public class TestCustomer{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Integer id;
		String name;
		Customer result;
		
		var customers = new ArrayList<Customer>();
		CustomerService cs = new CustomerService();
		while(true) {
			System.out.println("""
					
					1.Add
					2.Disply
					3.Search By Id
					4.Search By Name
					5.Delete By Id
					6.Exit
					Enter your choise:
					
					""");
			        int ch = sc.nextInt();
			        switch(ch) {
			        case 1:
			        	customers.add(cs.add());
			        	break;
			        case 2:
			        	cs.display(customers);
			        	break;
			        	
			        case 3:
			        	try {
			        		System.out.println("Enter Id");
			        		id = sc.nextInt();
			        		 result = cs.search(customers, id);
			        		cs.display(result);
			        	
			        		
			        	}catch(IdNotFoundException e) {
			        		System.out.println(e.getMessage());	        	
			        }
			        break;
			        case 4:
			        	try {
			        		System.out.println("Enter Name");
			        		name = sc.next();
			        		result = cs.search(customers, name);
			        		cs.display(result);
			        	}catch(NameNotFoundException e) {
			        		System.out.println(e.getMessage());
			        	}
			        
			        break;
			        
			        case 5:
			        	try {
			        		System.out.println("Enter Id for delete");
			        		id = sc.nextInt();
			        		result = cs.search(customers, id);
			        		cs.display(result);
			        	}catch(IdNotFoundException e) {
			        		System.out.println(e.getMessage());
			        	}
			        	break;
			        	
			        case 6:System.exit(0);
			        break;
			        default:
			        	System.out.println("INVALID CHOISE");
			        	break;
			}
		}
	}
}
