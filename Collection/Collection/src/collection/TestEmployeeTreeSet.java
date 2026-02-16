package collection;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

public class TestEmployeeTreeSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          TreeSet<Employee1> emp = new TreeSet<Employee1>(new Comparator<Employee1>() {
        	  public int compare(Employee1 o1,Employee1 o2) {
        		  return o1.getId().compareTo(o2.getId());
        	  }
          });
          Scanner sc = new Scanner(System.in);
          System.out.println("Enter n");
          int n = sc.nextInt();
          for(int i=0 ; i < n ; i++) {
        	  System.out.println("Enter employee details");
        	  System.out.println("Enter Id:");
        	  Integer id = sc.nextInt();
        	  System.out.println("Enter name");
        	  String name = sc.next();
        	  System.out.println("Enter salary");
        	  Float salary = sc.nextFloat();
        	  emp.add(new Employee1(id,name,salary));
        	  
          }
          for(Employee1 x : emp) {
        	  System.out.println(x);
          }
	}

}
