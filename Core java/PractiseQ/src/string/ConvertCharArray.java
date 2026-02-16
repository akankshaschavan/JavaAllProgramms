package string;
import java.util.Arrays;
import java.util.Scanner;
public class ConvertCharArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a String");
		String str= sc.nextLine();
		
		char[] ch = str.toCharArray();  //convert String to array
		 

		System.out.println(Arrays.toString(ch));//prints element in square bracket with commas
	}

}
