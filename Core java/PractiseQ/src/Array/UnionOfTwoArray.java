package Array;

import java.util.Scanner;

public class UnionOfTwoArray {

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

        System.out.println("Union of two arrays:");
        //removing duplictes from 1st array
        for(int i=0 ; i < n1 ; i++) {
        	boolean flag = false;
        	for(int k=0 ; k < i ; k++) {
        		if(arr1[i] == arr1[k]) {
        			flag = true;
        		break;
        		}
        	}
        	if(!flag)
        		System.out.println(arr1[i] + " ");
        	
        }
        //end of loop
        //romoving 2nd array elementd that are same in first array
        for(int i=0 ; i < n2 ; i++) {
        	boolean flag = false;
        	for(int j=0 ; j< n1 ; j++) {
        		if(arr2[i] == arr1[j]) {
        			flag = true;
        			break;
        		}
        			
        	}
        	//check duplicates in 2nd array
        	for(int k=0 ; k<i ; k++) {
        		if(arr2[i] == arr2[k]) {
        			flag = true;
        			break;
        		}
        			
        	}
        	if(!flag) {
        		System.out.println(arr2[i]);
        	}
        }
        
        

	}

}
