package service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import model.Customer;
import model.Product;

public class CustomerService {
	
	private static Integer start_id=111;
	Float ctotal=0f;
	
	public Customer add(String mob) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a Customer Details:");
		System.out.println("Name:");
		String name=sc.next();
	
		System.out.println("Address:");
		String address=sc.next();
		
		System.out.println("Email:");
		String email=sc.next();
		
		ArrayList<Product> product = new ArrayList<Product>();
		
		
		
		while(true) {
			Product tempProduct = createProduct();
			product.add(tempProduct);               //add to arraylist
			
			ctotal += tempProduct.getTotal();
			System.out.println("Add Product (Y/N)");
			String next= sc.next();
			
			if(next.equalsIgnoreCase("n") ||  next.equalsIgnoreCase("no"))
				break;
			
			
		}
		
		return new Customer(start_id, name,mob, address, email, product, ctotal);
	}
		
		private Product createProduct() {
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter a Customer Details:");
			
			System.out.println("Enter Product Id:");
			Integer id=sc.nextInt();
			
			System.out.println("Enter product Name:");
			String name=sc.next();
			
			System.out.println("Enter Product Price:");
			Float price=sc.nextFloat();
			
			System.out.println("Enter Product Quantity:");
			Integer qty=sc.nextInt();
			
			System.out.println("Enter Discount:");
			Float discount=sc.nextFloat();
			
			
			Float total = price * qty;
			total= total-(total*discount/100);
			
			return new Product(id, name, total, qty, discount, total);
			
	
	}
	
	public void addExistingProduct(Customer c) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Product> product = c.getProduct();
		
		while(true) {
			//System.out.println("Enter Products Details:");
			Product tempProduct = createProduct();
			
			c.setTotal(c.getTotal()+ tempProduct.getTotal());
			product.add(tempProduct);
			
			System.out.println("Add Product (Y/N)");
			String next= sc.next();
			
			if(next.equalsIgnoreCase("n") ||  next.equalsIgnoreCase("no"))
				break;
			
			
		}
	}
	
	public void display(ArrayList<Customer> c) {
		c.forEach(System.out::println);
	}
	
	public void display(Customer c) {
		System.out.println(c);
	}
	
	public Customer search(ArrayList <Customer> c, Integer id) {
		return c.stream()
				.filter(x -> x.getId()==id)
				.findFirst()
				.orElse(null);
	}
	
	public Integer search(ArrayList <Customer> c, String mob) {
		Customer temp=c.stream()
				.filter(x -> x.getMob().equals(mob))
				.findFirst()
				.orElse(null);
		return c.indexOf(temp);
	}
	
	public Boolean delete(ArrayList<Customer> c, Integer id) {
		Iterator<Customer> itr = c.iterator();
		
		while(itr.hasNext()) {
			if(id == itr.next().getId()){
				itr.remove();
				return true;
			}
		}
		return false;
	}
	
	

}