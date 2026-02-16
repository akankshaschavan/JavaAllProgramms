package Addition;
import java.util.Scanner;
public class TestArithOperations {

	public static void main(String[] args) {
		// TODO Auto-generated metstub
		Scanner sc = new Scanner(System.in);
		Integer a,b;
		System.out.println("Enter two numbers");
		a = sc.nextInt();
		b = sc.nextInt();
		
		ArithOperations arith = new ArithOperationsImpl();
		
		System.out.println("Addition is :" +arith.add(a,b));
		System.out.println("Substraction is:" +arith.sub(a, b));
		System.out.println("Multiplication is:" +arith.mul(a, b));
		System.out.println("Division is:" +arith.div(a, b));
		System.out.println("Mod is:" +arith.mod(a, b));
		System.out.println("Min is:" +arith.min(a, b));
		System.out.println("Max is:" +arith.max(a, b));
		System.out.println("Equality:" +(arith.isequal(a, b)? "Yes" : "No"));

	}

}
