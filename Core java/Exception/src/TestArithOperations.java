import java.util.Scanner;

public class TestArithOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer a,b;
		Scanner sc = new Scanner(System.in);

		try {
		System.out.println("Enter two number");
		a = sc.nextInt();
		b = sc.nextInt();
		System.out.println("Division is:" +(a/b));
		
		}catch(ArithmeticException e) {
			System.out.println("Divide By Zero Not Possible !!");
			
		}

	}

}
