package Set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class UnionSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Set<Integer> set1 = new HashSet<Integer>();
		System.out.println("Enter elements");
		while(true) {
			int n = sc.nextInt();
			if(n == -1)
				break;
			set1.add(n);
		}
		Set<Integer> set2 = new HashSet<Integer>();
		System.out.println("Enter elements ");
		while(true) {
			int n = sc.nextInt();
			if(n == -1)
				break;
			set2.add(n);
		}
		
		//union
		Set<Integer> union = new HashSet<Integer>(set1);
		  union.addAll(set2);
		  
		 //Intersection
		  Set<Integer> inter= new HashSet<Integer>(set1);
		  inter.retainAll(set2);
		  System.out.println("Union :");
		  System.out.println(union);
		  System.out.println("Intersection :");
		  System.out.println(inter);
		
		
	}

}
