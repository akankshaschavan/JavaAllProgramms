import java.util.Scanner;

public class Reverse {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n;
		int rev = 0;
		System.out.println("Enter Number");
		n = sc.nextInt();
		if(n < 0) {
			System.out.println("Number is Negative");
		}
	    while(n > 0) {
	    	int rem = n % 10;
	    	rev = rev * 10 +rem;
	    	n = n/10;
	    	
	    }
	    System.out.println("Reversed Number is :" +rev);
	}

}
