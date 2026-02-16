package Array;

import java.util.Scanner;

public class CountEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size");
		int n = sc.nextInt();
		int[] a= new int[n];
		System.out.println("Enter elements:");
		for(int i=0 ; i < n ; i++) {
			a[i] = sc.nextInt();
		}
		int evenCnt=0;
		int oddCnt = 0;
		for(int i=0; i<n ; i++) {
			if(a[i] % 2 == 0)
				evenCnt++;
			else
				oddCnt ++;
		}
		System.out.println("Even count :" +evenCnt);
		System.out.println("Even count :" +oddCnt);
	}

}
