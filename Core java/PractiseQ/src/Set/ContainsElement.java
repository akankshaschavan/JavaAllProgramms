package Set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ContainsElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Set<Integer> hs = new HashSet<>();
		System.out.println("Enter element	`");
		while(true) {
			int n = sc.nextInt();
			if(n == -1)
				break;
			hs.add(n);
		}
		System.out.println("enter key");
		int key = sc.nextInt();
		if(hs.contains(key)) {
			System.out.println("Element is present");
		}else
		{
			System.out.println("Element not present");
		}

	}

}
