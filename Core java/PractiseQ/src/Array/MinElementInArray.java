package Array;

import java.util.Scanner;

public class MinElementInArray {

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
		
		int min = arr[0];
		for(int i= 1; i<arr.length ;i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("Min is :" +min);
		

	}

}
