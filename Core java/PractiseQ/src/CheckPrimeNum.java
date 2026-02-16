import java.util.Scanner;
public class CheckPrimeNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n ;
		n= sc.nextInt();
		int cnt =0;
		for(int i =1 ; i <= n; i++) {
			if(n % i == 0)
				cnt ++;
			
		}
		if(cnt == 2) {
			System.out.println("Prime Number");
		}else {
			System.out.println("Not Prime number");
		}
		

	}

}
