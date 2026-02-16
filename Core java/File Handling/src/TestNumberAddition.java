import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;
public class TestNumberAddition {
//numbers.txt
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fname;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a file name");
		fname = sc.next();
		try(Scanner fin = new Scanner(new File(fname))){ //file opened
			int sum =0;
			while(fin.hasNextInt()) {
				sum += fin.nextInt();
				System.out.println("Sum is:" +sum);
			}
		}
        catch(FileNotFoundException e) {
        	System.out.println("File Not Found");
        }
	
	}

}
