package Set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class HashToArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		HashSet<Integer> hs = new HashSet<>();
		System.out.println("Enter elements");
		while(true) {
			int n = sc.nextInt();
			if (n == -1)
				break;
			hs.add(n);
		}
		//convert hashset to list
		ArrayList<Integer> list = new ArrayList<>(hs);
		System.out.println("ArrayList :");
		System.out.println(list);

	}

}
