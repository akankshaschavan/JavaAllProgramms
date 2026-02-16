package Array;

import java.util.Scanner;

public class SearchingElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter size");
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		System.out.println("Enter elements in array");
		for(int i=0 ; i < n ; i ++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter Key :");
		int key = sc.nextInt();
		boolean flag = false ;    //not found
		for(int i=0; i <n ; i++) 
		{
			if(arr[i] == key) {
				System.out.println("Found at index :" + i);
				flag = true; //found
				break;
			}
		}
		if(!flag) {
			System.out.println("NOT FOUND !!");
		}

	}

}
