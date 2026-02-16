package tree;

import java.util.Iterator;
import java.util.Scanner;
import java.util.TreeSet;

public class TestStudentTreeSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Student1> ts = new TreeSet<Student1>();
		Scanner sc = new Scanner(System.in);
		
        int n;
        System.out.println("Enter n");
        n = sc.nextInt();
        
        System.out.println("Enter Student details");
        for(int i=0 ; i < n ; i++) {
        	System.out.println("Enter Id :");
        	Integer id = sc.nextInt();
        	System.out.println("Enter Name:");
        	String name = sc.next();
        	System.out.println("Enter marks :");
        	Float marks = sc.nextFloat();
        	
        	ts.add(new Student1(id,name,marks));
        }
        for(Student1 x: ts) {
        	System.out.println(x);
         }
//       Iterator<Student1>itr = ts.iterator();
//        while(itr.hasNext()) {
//        	System.out.println(itr.next());
//        }
        	
	}

}
