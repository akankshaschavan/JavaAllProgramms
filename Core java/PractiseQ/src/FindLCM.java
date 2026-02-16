import java.util.Scanner;
public class FindLCM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a,b;
		System.out.println("Enter two numbers");
		a = sc.nextInt();
		b = sc.nextInt();
		
		int x = a , y =b;
		while(y != 0) {
			int temp = y;
			y = x % y;
			x = temp;
		}
		int gcd = x;
		int lcm = (a * b)/gcd;
		System.out.println("LCM is : " +lcm);
		

	}

}
