package string;

import java.util.Scanner;

public class CompareTwoStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st String:");
		String s1 = sc.nextLine();
		System.out.println("Enter 2nd String:");
		String s2 = sc.nextLine();
		boolean isEqual = true;
		if(s1.length() != s2.length()) {  //length
			isEqual = false;
			
		}else {
		for(int i=0 ; i<s1.length();i++) {
			if(s1.charAt(i) != s2.charAt(i)) { // character at same index
				isEqual = false;
				break;
				
			}
			
		  }
		
		}
		if(isEqual) {
			System.out.println("Strigs are equal !" );
		}
		else {
			System.out.println("Strings are not equal !");
		}

	}

}
