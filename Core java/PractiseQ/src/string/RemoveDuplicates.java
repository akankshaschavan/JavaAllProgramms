package string;

import java.util.Scanner;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc .nextLine();
		String result ="";
		for(int i = 0;i < str.length();i++) {
			char ch = str.charAt(i);
			 if(result.indexOf(ch) == -1) { //-1 : does not exist
				                            //if character not exists then add
				 result +=ch;
			 }
			
		}
		System.out.println("String :" +result);

	}

}
