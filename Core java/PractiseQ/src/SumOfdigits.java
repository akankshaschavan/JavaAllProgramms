import java.util.Scanner;
public class SumOfdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n ;
		int sum =0;
		System.out.println("Enter number");
		n = sc.nextInt();
		if(n < 0) {
			n = -n;
		}
		while(n > 0) {
			int rem = n % 10;
			sum = sum + rem ;
			n = n / 10;
			
		}
        System.out.println("Sum is :" +sum);
	}

}
