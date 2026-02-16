package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayToArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size");
		int n = sc.nextInt();
		Integer[] arr = new Integer[n];
		System.out.println("Enter elements");
		for(int i=0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
		}
		ArrayList<Integer> list = new ArrayList<>(n);
		for(int i=0 ; i < n ; i++) {
			list.add(arr[i]); //copy
		}
		//print
	    System.out.println("ArrayList :");
		System.out.println(list);
	}

}
