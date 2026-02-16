package ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class SortArraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		ArrayList<Integer> list = new ArrayList<>();
		System.out.println("Enter numbers");
		while(true) {
			int n = sc.nextInt();
			if(n == -1) {
				break;
			}
			list.add(n);
		}
		for(int i=0; i< list.size();i++) {
			for(int j= i+1 ; j < list.size(); j++) {
				//remove duplicates
				if(list.get(i) > list.get(j)) {  //swapping
				int temp = list.get(i);
				list.set(i, list.get(j));
				list.set(j,temp);
				}	
			}
		}
		System.out.println("Sorted ArrayList :"+list);
        //Collections.sort(list)
		//print list
	}

}
