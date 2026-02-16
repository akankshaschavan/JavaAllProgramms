import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;

public class TestBufferedReader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fname;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter file name :");
		fname = sc.next();
		
		try(BufferedReader br = new BufferedReader(new FileReader(fname))){
			br.lines().forEach(System.out::println);
			
			
		}catch(Exception e) {
			e.printStackTrace();
		 // 	System.out.println("File Not Found");
		}

	}

}
