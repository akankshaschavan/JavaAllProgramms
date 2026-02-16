package Array;

import java.util.Scanner;

public class RotateRightByN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n :");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements:");
		for(int i=0; i < n ; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter Element for Rotation");
		int r = sc.nextInt();
		 //shifting element to right
		 for(int i=0 ; i < r ; i++) {
			 int last = arr[n-1];        //start from last
			 for(int j = n-1 ; j > 0 ;j--) {
				 arr[j] = arr[j - 1]; //copy the value of previous[j-1] index into next index
			 }
			 
			 arr[0] = last;
			 
		 }
		 
		System.out.println("Array after right shift :");
		for(int x : arr) {
		System.out.println(x + " ");
		}
		 

	}

}
