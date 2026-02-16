import java.util.Scanner;
public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n;
		int reverse =0;
		System.out.println("Enter Number");
		n = sc.nextInt();
		if(n < 0)
			System.out.println("Number is Negative");
		while(n > 0) {
			int remainder = n % 10;
			reverse = reverse *10 + remainder;
			n = n / 10;
			
		}
		System.out.println("Reversed Number is:"+reverse);

	}

}
