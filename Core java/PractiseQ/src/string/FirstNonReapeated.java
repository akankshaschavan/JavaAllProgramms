package string;

import java.util.Scanner;

public class FirstNonReapeated {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc .nextLine();
		for(int i =0 ; i < str.length();i++) {
			char ch = str.charAt(i);
			if(str.indexOf(ch) == str.lastIndexOf(ch)) {
				
				System.out.println("Non reapeted Character :" +ch);
				break;
			}
			
		}

	}

}
