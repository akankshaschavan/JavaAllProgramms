import java.util.Scanner;
public class PowerOfNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");
		int n = sc.nextInt();
		System.out.println("Enter Power :");
		int p = sc.nextInt();
		int result = 1;
		for(int i = 1; i <= p; i++) {
			result = result * n ;
		}
		System.out.println("power is :" +result);
		
	}

}
