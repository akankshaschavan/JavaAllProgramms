import java.util.Scanner;
public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n,a=0,b=1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n");
		n = sc.nextInt();
		if(n >= 1)
			System.out.println(a+"");
		if(n >= 2)
			System.out.println(b+"");
		for(int i=3; i<=n ; i++) {
			int c = a + b;
			System.out.println(c +"");
			a = b;
			b = c;
			
		}

	}

}
