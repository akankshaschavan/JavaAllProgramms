package Array;

import java.util.Scanner;

public class SecondLargestElementArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size");
		int n = sc.nextInt();
		int[] a= new int[n];
		
		for(int i=0; i < n ; i++) {
			a[i]= sc.nextInt();
		}
		int largest = a[0];
		int sLargest = a[0];
		for(int i=0 ; i<n ; i++) {
			if(a[i]> largest) {
				sLargest = largest;
				largest= a[i];
			}
			//update SL 
			else if(a[i] > sLargest && a[i]!= largest) {
				sLargest = a[i];
				
			}
		}
        System.out.println("Secound Largest Number is :"+sLargest);
	}

}
