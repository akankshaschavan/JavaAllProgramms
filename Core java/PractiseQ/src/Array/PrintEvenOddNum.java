package Array;

import java.util.Scanner;

public class PrintEvenOddNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter Array Elements");
		for(int i=0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Even Numbers :");
		for(int i=0; i < n ; i++) {
			
			boolean flag = false; //checking num is already printted or not
			for(int k =0 ; k < i ; k++) {
				if(arr[i] == arr[k]) {
					flag = true;
					break;
				}
			}
			if(flag)
				continue;
			
			if(arr[i] % 2 == 0) {
				System.out.println( arr[i] + " ");
			}
				
		}
		System.out.println("odd Numbers :");
		for(int i=0; i < n ; i++) {
			
			boolean flag = false; //checking num is already printted or not
			for(int k =0 ; k < i ; k++) {
				if(arr[i] == arr[k]) {
					flag = true;
					break;
				}
			}
			if(flag)
				continue;
			
			if(arr[i] % 2 != 0) {
				System.out.println(arr[i]);
			}
				
		}
		
		

	}

}
