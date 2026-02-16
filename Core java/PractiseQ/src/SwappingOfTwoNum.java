import java.util.Scanner;
public class SwappingOfTwoNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System .in);
		int a,b;
		System.out.println("Enter Two Numbers:");
		a= sc.nextInt();
		b= sc.nextInt();
		 a = a+b;
		 b = a-b;
		 a = a-b;
		 
		 System.out.println("a :" +a);
		 System.out.println("b :" +b);
		

	}

}
