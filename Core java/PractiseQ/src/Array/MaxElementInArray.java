package Array;

import java.util.Scanner;

public class MaxElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of Array");
		int size = sc.nextInt();
		int[] arr = new int[size];
		
		System.out.println("Enter Array Elements");
		for(int i= 0; i<arr.length ;i++) {
			arr[i] = sc.nextInt();
		}
		
		int max = arr[0];
		for(int i= 1; i<arr.length ;i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Max is :" +max);
		

	}

}
