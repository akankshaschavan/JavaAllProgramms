package string;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc.nextLine();
		String rev = "";
		for(int i = str.length()-1 ; i>=0 ; i--) {
			rev = rev + str.charAt(i);
		}
		if(str.equals(rev)) //Compare String with reverseed String 
			System.out.println("String is Palindrome");
		else
			System.out.println("Not Palindrome");
	}

}
