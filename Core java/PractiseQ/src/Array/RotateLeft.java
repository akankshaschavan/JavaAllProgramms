package Array;

import java.util.Scanner;

public class RotateLeft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		System.out.println("Enter array elements:");
		for(int i=0; i < n ; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter R");
		int r = sc.nextInt();
		
		//shift elements to left
		for(int i=0 ; i < r ;i++) {
			int first = arr[0];
			for(int j=0 ; j< n-1 ; j++) {
				arr[j] = arr[j+1];   //copy the value of next [j+1] into previous
			}
			arr[n - 1] = first;
		}
		System.out.println("Array after rotation :");
		for ( int x : arr) {
		System.out.println(x + " ");
		}
	}

}
