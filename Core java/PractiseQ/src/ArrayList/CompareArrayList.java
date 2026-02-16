package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class CompareArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list1 = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter elements");
		while(true) {
			int n = sc.nextInt();
			if(n == -1) {
				break;
			}
			list1.add(n);
		}
		ArrayList<Integer> list2 = new ArrayList<>();
		System.out.println("Enter elements");
		while(true) {
			int n = sc.nextInt();
			if(n == -1) {
				break;
			}
			list2.add(n);
		}
			boolean isEqual = true;
			if(list1.size() != list2.size()) {
				isEqual = false;
			}
			else {
				for(int i=0 ; i<list1.size();i++) {
					if(list1.get(i) != list2.get(i))
						isEqual = false;
					break;
					
				}
		  }
			if(isEqual)
				System.out.println("ArrayList are Equal");
			else
				System.out.println("ArrayList are Not equal");
	}

}
