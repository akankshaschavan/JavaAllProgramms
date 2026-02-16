package string;

import java.util.Scanner;

public class RemoveWhiteSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str= sc.nextLine().trim();
		String result =" ";
		for(int i=0; i< str.length();i++) {
			char ch = str.charAt(i);
			
			if(ch != ' ') {  //if ch == space then skip it
				
				result = result + ch;
				
			}
			
		}
       System.out.println("New String is :"+result);
	}

}
