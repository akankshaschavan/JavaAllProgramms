import java.util.Scanner;
public class MultiplicationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n ;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n");
		n = sc.nextInt();
		for(int i=1 ;i<= 10; i++) {
			System.out.println( n + "*" + i + "=" +(n * i));  //5 * 1 = 1
		}                                                      //5 * 2 = 10

	}

}
