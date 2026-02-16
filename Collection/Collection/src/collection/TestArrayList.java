package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class TestArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size");
		int n = sc.nextInt();
		
		ArrayList<Integer> arr = new ArrayList<Integer>(n);
		
		for(int i=0 ; i < n ; i++) {
			int x = sc.nextInt();
			arr.add(x); //append
		}
		
		System.out.println("Enter Number for delete");
		int key = sc.nextInt();
		
		//for(Integer x : arr) {
		//	if(x == key) {
		//		arr.remove(x);
		//		break;
		//	 }
		// }
		Iterator<Integer> itr = arr.iterator();
		//one directional 0 to size-1
		while(itr.hasNext()) {
			if(itr.next() == key) //Linear search
				itr.remove();
		}
		System.out.println(arr);
	}

}
