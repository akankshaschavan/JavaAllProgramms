import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class TestDataInputStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fname;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter File name");
		fname = sc.next();
		try(DataInputStream din = new DataInputStream(new FileInputStream(fname))){
			System.out.println(din.readUTF());//Reads UTF encoded Strings
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		catch(IOException e) {
			e.printStackTrace();
		}

	}//aaa.txt
	//FileInputStream : Read bytes from String
	//dataInput Stream : Read primmitive data types and UTF Strings

}
