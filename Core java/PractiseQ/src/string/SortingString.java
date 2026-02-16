package string;

import java.util.Arrays;
import java.util.Scanner;

public class SortingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str= sc.nextLine();
		
		char[] ch = str.toCharArray(); //String are immutable converting to array
		
		Arrays.sort(ch);
		String sorted = new String(ch);
		System.out.println("Sorted string is :" +sorted);
		
		
		
	}

}
