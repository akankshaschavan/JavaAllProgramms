package string;

import java.util.Scanner;

public class FindSubstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc .nextLine();
		System.out.println("Enter a SubString");
		String sub = sc .nextLine();
		
		if(str.contains(sub)) {
			System.out.println("Found");
		}
		else {
			System.out.println("Not Found");
		}

	}

}
