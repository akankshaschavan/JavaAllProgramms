package string;

import java.util.Scanner;

public class LengthOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc.nextLine();
		int cnt = 0;
		for(char ch : str.toCharArray()) {
			cnt ++;
		}
		
		System.out.println("Count is :" +cnt);

	}

}
