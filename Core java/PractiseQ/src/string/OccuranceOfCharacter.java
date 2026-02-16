package string;

import java.util.Scanner;

public class OccuranceOfCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a text");
		String str = sc.nextLine();
		
		//pick up each Character
		for(int i=0 ; i<str.length(); i++) {
			char ch = str.charAt(i);
			
			//count frequency
			int cnt =0;
			for(int j=0;j < str.length();j++) {
			if(str.charAt(j) == ch) {
				cnt ++;
			   }
			}
			//check already printed
			boolean printed = false; //first time printing of character
			for(int k=0 ; k<i ;k++) {
			
			if(str.charAt(k) == ch) {
				printed = true;
				break;
			}
		   }
		 //printed true = !printed true
		if(!printed){
			System.out.println(ch +" :" +cnt );
		    }
		}
	}

}
