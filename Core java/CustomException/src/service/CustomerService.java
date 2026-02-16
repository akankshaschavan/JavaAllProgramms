package service;
import java.util.List;
import java.util.Scanner;
import exception.IdNotFoundException;
import exception.NameNotFoundException;
import model.Customer;
public class CustomerService{
	private static Integer start_id=111;
	 String name;
	 String address;
	 String email;
     String mob;
	 String password;
	
	public Customer add() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Customer Details");
		System.out.println("Enter Customer Name");
		name = sc.next();
		System.out.println("Enter customer Address");
		address = sc.next();
		System.out.println("Enter customer Email");
		email = sc.next();
		System.out.println("Enter customer Mob");
		mob = sc.next();
		System.out.println("Enter customer Password");
		password = sc.next();
		
		return new Customer(start_id,name,address,email,mob,password);
		
	}
	public void display(List<Customer>customer) {
		for(Customer x:customer) {
			System.out.println(x);
		}
	}
	public void display(Customer customer) {
			System.out.println(customer);
		
	}
	public Customer search(List<Customer>customer,Integer id) {
		for(Customer x: customer) {
			if(x.getId().intValue() == id.intValue()) {
				return x;
			}
		}
		throw new IdNotFoundException("Id Not Found");
		
	}
	public Customer search(List<Customer>customer,String name) {
		for(Customer x : customer) {
			if(x.getName().equalsIgnoreCase(name)) {
				return x;
			}
		}
		throw new NameNotFoundException("Name Not Found");
	}
	
}