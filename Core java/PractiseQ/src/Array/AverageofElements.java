package Array;

import java.util.Scanner;

public class AverageofElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n");
		int n = sc.nextInt();
		
		int[] a = new int[n];
		System.out.println("Enter elements");
		for(int i = 0 ; i<n ; i++) {
			a[i] = sc.nextInt();
		}
		
		//avg
		int sum = 0;
		for(int i=0 ;i < n ;i++) {
			sum +=a[i];
		}
		
		double avg = sum /2;
		System.out.println("Avarage is :" + avg);

	}

}
