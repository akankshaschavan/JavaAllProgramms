import java.util.Scanner;
public class CountOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n;
		int cnt = 0;
		System.out.println("Enter number");
		n = sc.nextInt();
		  while(n != 0){
			   
			  n = n / 10; //removes element and increase count
			  cnt++;
			  
		  }
		  System.out.println("Count :" +cnt);
		
		

	}

}
