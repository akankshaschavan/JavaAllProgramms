import java.util.Scanner;
public class StringOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String input = sc.nextLine();
		
		//1.clean the string keep only alphabet convert to lowercase
		 String cleaned ="";
		 for(char c:input.toCharArray()) {
			 if(Character.isAlphabetic(c)) {
				 cleaned += Character.toLowerCase(c);
			 }
		 }
		 //check palindrome
		 boolean isPalin = true;
		 int left =0;
		 int right = cleaned.length()-1;
		 while(left < right) {
			 if(cleaned.charAt(left) != (cleaned.charAt(right))) {
				 isPalin = false;
				 break;
			 }
			 left ++;
			 right ++;
		 }
		 System.out.println("Cleaned String:" +cleaned);
		 System.out.println("Is palindrome: "+isPalin);
		 sc.close();

	}

}
