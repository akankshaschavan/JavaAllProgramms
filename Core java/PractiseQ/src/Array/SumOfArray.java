package Array;

import java.util.Scanner;

public class SumOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size");
		int n = sc.nextInt();
		int[]arr = new int[n];	
		System.out.println("Enter Elements");
		for(int i=0; i< n ; i++) {
			arr[i] = sc.nextInt();
		}
		int sum = 0;
		for(int i=0 ;i<n ; i++) {
			sum = sum+arr[i];
		}
		System.out.println("Sum is :" +sum);

	}

}
