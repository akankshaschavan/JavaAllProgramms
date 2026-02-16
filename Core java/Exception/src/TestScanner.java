import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
public class TestScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age;
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter a number");
			//sc.close
			age = sc.nextInt();
			System.out.println("Age is : " +age);
		
		}catch (InputMismatchException e) {
			System.out.println("Only numbers allowed !");
		}catch(IllegalStateException e) {
			System.out.println("Scanner is closed");
		}catch(NoSuchElementException e) {
			System.out.println("Program is terminated");  //press ctrl c
		}
		

	}

}
