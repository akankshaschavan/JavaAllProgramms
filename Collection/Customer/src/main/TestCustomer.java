package main;
import model.Customer;
import service.CustomerService;

import java.util.ArrayList;
import java.util.Scanner;

import model.Customer;
import service.CustomerService;

public class TestCustomer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int loc;
		String mob;
		Customer result;
		
		
		ArrayList<Customer> cus = new ArrayList<Customer>();
		CustomerService cs = new CustomerService();
		
		while(true) {
			System.out.println("""
					1.Add
					2.Display
					3.Serach by Id
					4.Search by MOB
					5.Delete by ID
					6.Exit
					""");
			int ch = sc.nextInt();
			
			switch(ch) {
			
			case 1 :
				System.out.println("Enter Mob");
				mob= sc.next();
				loc = cs.search(cus, mob);
				if(loc == -1)
					cus.add(cs.add(mob));
				else
					cs.addExistingProduct(cus.get(loc));
				break;
			case 2 :
				cs.display(cus);
				break;
				
			case 3:
				//search by object
				Customer res;
				System.out.println("Enter Id");
				Integer id = sc.nextInt();
				res = cs.search(cus, id);
				if(res == null)
					System.out.println("Not found");
				else
					cs.display(res);
				break;
				
			case 4:
			
				System.out.println("Enter mob");
				mob = sc.next();
				loc =cs.search(cus, mob);
				if(loc == -1)
					System.out.println("Not Found");
				else
					cs.display(cus.get(loc));
				break;
				
			case 5:
				System.out.println("Enter Id");
				 id = sc.nextInt();
				 if(cs.delete(cus, id) == false)
					 System.out.println("Not Found !!");
				 break;
				
				
				
				
				
			}
		}
	}

}
