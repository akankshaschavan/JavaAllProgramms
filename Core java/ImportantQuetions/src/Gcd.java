import java.util.Scanner;

public class Gcd {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int a,b;
		System.out.println("Enter two Number");
		
		a = sc.nextInt();
		b = sc.nextInt();
		
		while(b != 0) {
			int temp = b;
			b = a % b;
			a = temp;
		}
		System.out.println("GCD is :" +a);
	}

}
