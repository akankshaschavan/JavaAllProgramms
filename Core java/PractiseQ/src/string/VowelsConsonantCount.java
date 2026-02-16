package string;

import java.util.Scanner;

public class VowelsConsonantCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a String");
    String str = sc.nextLine().toLowerCase();
    int vowels = 0;
    int consonant =0;
    for(int i=0; i<= str.length()-1 ; i++) {
    	char ch = str.charAt(i); //Reads one chracter at a time
    	if(ch >= 'a' && ch <= 'z') {
    		if(ch =='a'|| ch == 'e' || ch == 'i'||ch == 'o'||ch == 'u') {
    			vowels ++;
    		}
    		else
    			consonant++;
    	}
    }
    System.out.println("Vowels:" +vowels);
    System.out.println("Consonant :" +consonant);
	}

}
