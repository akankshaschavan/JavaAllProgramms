import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;

public class TestFileReader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fname;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a File Name:");
		fname = sc.next();
		try(Scanner fin = new Scanner(new File(fname))){
			while(fin.hasNextLine()) { //checks if another line exists
				System.out.println(fin.nextLine()); //reads one full line prints on console
			}
		}
			catch(FileNotFoundException e) {
				e.printStackTrace();
			}
			
		}

	}


