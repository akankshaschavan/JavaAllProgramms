import java.util.Scanner;
public class FactorialOfNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num;
		 long fact =1;
		System.out.println("Enter a number");
		num = sc.nextInt();
		
		for(int i=1;i<= num;i++) {
			fact = fact*i;
		}
		
		System.out.println("Factorial is :" + fact);
		

	}

}
