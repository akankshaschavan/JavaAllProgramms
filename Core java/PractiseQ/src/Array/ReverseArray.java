package Array;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of Array");
		int size = sc.nextInt();
		int[] arr = new int[size];
		
		//enter elements
		System.out.println("Enter Elements");
		
		for(int i=0 ; i< size ;i++) {
		arr[i]= sc.nextInt();
		}
		
		//rev arraay
		int j=0;
		int[] rev = new int[size];
		for(int i = size - 1;i >= 0 ;i--) {
			rev[j] = arr[i]; //copying arr to rev
			j++; //MOVE TO NEXT POSITION
		}
		System.out.println(Arrays.toString(rev));
	}  

}
