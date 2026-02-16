import java.util.Scanner;

public class Sum1 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum =0;
		if(n < 0) {
			n = -n;
		}
		while(n > 0) {
			int rem = n % 10;
			sum = sum + rem;
			n = n /10;
		}
		System.out.println("Sum is :" +sum);
	}

}
