package Array;

import java.util.Scanner;

public class CheckArraysEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // First array
        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];

        System.out.println("Enter elements of first array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        // Second array
        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];

        System.out.println("Enter elements of second array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
        boolean flag = true;
        if(n1 != n2) {
        	flag = false;
        }
        else {
        	for( int i=0 ; i< n1 ; i++) {
        		if(arr1[i] != arr2[i]) {
        			flag = false;
        			break;
        		}
        	}
        }
        if(flag) {
        	System.out.println("Arrays are Equal");
        }else {
        	System.out.println("Arrays are not Equal");
        }

	}

}
