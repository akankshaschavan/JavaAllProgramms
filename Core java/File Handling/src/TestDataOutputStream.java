import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;
public class TestDataOutputStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fname;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a file Name :");
		fname= sc.next();
		
		try(DataOutputStream dout = new DataOutputStream(new FileOutputStream(fname))){
			dout.writeUTF(" Hello World !"); //writes data in binary format
			dout.writeChars("\n Bye ");
			
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}//dos.txt  enter any file  name it write code in binary format for reading text use same file name in 
	//DataInputStream

}
