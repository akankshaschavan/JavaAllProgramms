package Set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class RemoveDuplicatesFromList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		List<Integer> list = new ArrayList<>();
		System.out.println("Enter elements to list :");
		while(true) {
			int n = sc.nextInt();
			if(n == -1) {
				break;
			}
			list.add(n);
		}
		//Remove duplicates using hashset
		HashSet<Integer> set = new HashSet<Integer>(list);
		
		//converting set back to list
		List<Integer> unique = new ArrayList<Integer>(set);
		System.out.println("Unique elements :");
		System.out.println(unique);
		

	}

}
