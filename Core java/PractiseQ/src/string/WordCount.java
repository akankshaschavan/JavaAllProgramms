package string;

import java.util.Scanner;

public class WordCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Sentence");
		String str = sc.nextLine().trim();
		int cnt =1;
		for(int i=0 ; i<=str.length()-1 ; i++) {
			
			char ch = str.charAt(i);
			if(ch == ' ') {
				cnt ++;
			}
		}
		System.out.println("Total Words in sentence :" + cnt);
	}

}
