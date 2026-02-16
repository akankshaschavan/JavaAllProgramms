package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class RemoveDuplicates {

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
		ArrayList<Integer> newList = new ArrayList<>();
		//also do for loop and get(i) 
		for(Integer num : list) {
			if(!newList.contains(num))
			newList.add(num);
		}
		System.out.println("Array after removing duplicates :" +newList);

	}

}
