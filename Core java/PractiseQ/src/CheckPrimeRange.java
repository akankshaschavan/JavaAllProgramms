import java.util.Scanner;
public class CheckPrimeRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		for(int n =2 ; n <= 100 ; n++) { //loop to print numbers from 1 to 100
			
			int cnt = 0;
			for(int i=1 ; i<=n ; i++) { //logic for prime number
				if(n % i == 0)
					cnt ++;
					
			}
			if(cnt == 2) {
				System.out.println(n);
			}
		}

	}
}

