package Array;

import java.util.Arrays;
import java.util.Scanner;

public class MergedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n");
		int n = sc.nextInt();
		System.out.println("Enter m");
		int m = sc.nextInt();
		int[] a1 =new int[n];
		int[] a2= new int[m];
		int merged[] = new int[n + m];
		System.out.println("Enter elements :");
		for (int i=0 ; i < n ; i++) {
			a1[i] = sc.nextInt();
		}
		System.out.println("Enter elements :");
		for(int i=0 ; i < m ; i++) {
			a2[i] = sc.nextInt();
		}
		int k=0;    //stored element of merged array(destination)
		for (int i=0 ; i < n ; i++) {
			merged[k] = a1[i];
			k++;
		}
		for (int i=0 ; i < m ; i++) {
			merged[k] = a2[i];
			k++;
		}
		System.out.println("Merged Array is :");
		System.out.println(Arrays.toString(merged));
		

	}

}
