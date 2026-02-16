import java.util.Scanner;
public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Enter a number:");
		n = sc.nextInt();
		int reverseNum = 0;
		int origional = n;
		if(n < 0) {
			System.out.println("Negative Number cannot Palindrome");
		}
		while(n > 0) {
			int rem = n % 10;
			reverseNum = reverseNum *10 + rem;
			n = n / 10;
		}
        if (origional == reverseNum) {
        	System.out.println("Palindrome");
        }
        else {
        	System.out.println("Not Palindrome");
        }
	}

}
