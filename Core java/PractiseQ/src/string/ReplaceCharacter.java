package string;

import java.util.Scanner;

public class ReplaceCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String str = sc.nextLine();
		System.out.println("Enter Character to replace");
		char oldChar = sc.next().charAt(0);
		
		System.out.println("Enter Character to replace with");
		char newChar = sc.next().charAt(0);
		String res ="";
		for(int i=0 ;i< str.length();i++) {
			char ch = str.charAt(i);
			
			if(ch == oldChar) {
				res = res + newChar;
				
			}else {
				res += ch;
			}
				
		}
		System.out.println("New String is :" +res);
	}

}
