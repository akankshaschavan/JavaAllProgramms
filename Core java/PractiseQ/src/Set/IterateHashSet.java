package Set;

import java.util.HashSet;
import java.util.Scanner;

public class IterateHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		HashSet<Integer> hs = new HashSet<>();
		System.out.println("Enter elements :");
		while(true) {
			int n = sc.nextInt();
			if(n == -1)
				break;
			hs.add(n);
		} 
		System.out.println("Hashset after iterating");
		for(Integer x : hs) {
			System.out.println(x);
		}
		

	}

}
