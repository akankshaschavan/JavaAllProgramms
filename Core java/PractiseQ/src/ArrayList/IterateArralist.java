package ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class IterateArralist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> num = new ArrayList<>();
		System.out.println("Enter elements :");
		while(true) {
			int n = sc.nextInt();
			if(n == -1) {
				break;
			}
			num.add(n);
		}
		
		System.out.println("ArrayList");
		Iterator<Integer> itr = num.iterator();
		while(itr.hasNext()) {
			System.out.println( itr.next());
			
		}
		
	}

}
