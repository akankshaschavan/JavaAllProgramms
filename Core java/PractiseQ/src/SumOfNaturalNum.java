import java.util.Scanner;
public class SumOfNaturalNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc = new Scanner(System.in);
      int n ;
      System.out.println("Enter n");
      n = sc.nextInt();
      
      int sum =0;
      for(int i = 1 ;i <= n; i++) {
    	  sum = sum + i;
      }
      System.out.println("Sum is :" +sum);
	}

}
