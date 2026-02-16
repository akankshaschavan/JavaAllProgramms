import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Scanner;
//Student.txt
public class TestObjectInputtStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String fname;
		System.out.println("Enter File Name");
		fname = sc.next();
		
		try(ObjectInputStream oin = new ObjectInputStream(new FileInputStream(fname))){
			while(true) {
				Student s = (Student)oin.readObject(); //reads using deseriallization
				System.out.println(s);
			}
		}catch(EOFException e) {
	
			
		}catch(FileNotFoundException e){
			e.printStackTrace();
			
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}

	}

}
