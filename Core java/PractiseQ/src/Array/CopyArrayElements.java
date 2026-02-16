package Array;

import java.util.Arrays;
import java.util.Scanner;

public class CopyArrayElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size");
		int n = sc.nextInt();
		int[] a1 = new int [n];
		int[] a2 = new int[a1.length];
		
		System.out.println("Enter Elements");
		for(int i=0 ; i < n ; i++) {
			a1[i] = sc.nextInt();
		}
		
		for(int i=0 ; i < a1.length ; i++) {
			a2[i] = a1[i]; //copy elements
		}
		
		//System.out.println(Arrays.toString(a2));
		
		System.out.println("Copied Elements :");
		for(int i=0 ; i<a1.length ; i++) {
			System.out.println(a2[i]);
		}

	}

}
