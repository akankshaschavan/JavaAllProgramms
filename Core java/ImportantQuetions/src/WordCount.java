import java.util.Scanner;

public class WordCount {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentense");
		String str = sc.nextLine();
		
		int cnt = 1;
		for(int i=0 ; i<str.length()-1 ; i++){
			char ch = str.charAt(i);
			
			if(ch == ' ') {
				cnt ++;
			}
		}
		System.out.println("Total words" +cnt);
	}

}
