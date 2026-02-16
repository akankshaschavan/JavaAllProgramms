import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;
public class TestObjectOutputStream {
//Student.txt
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fname;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter File Name");
		fname = sc.next();
		try(ObjectOutputStream oout = new ObjectOutputStream(new FileOutputStream(fname))){
				while(true) {
					System.out.println("Enter Student details:");
					System.out.println("Enter Roll number");
					int roll = sc.nextInt();
					System.out.println("Enter Name");
					String name = sc.next();
					System.out.println("Enter Marks");
					Float marks = sc.nextFloat();
					
					oout.writeObject(new Student(roll,name, marks));//write using seriallization
					//create Student object and write objecct to the file student.txt
					System.out.println("Do you Want to continue(Y/N)");
					char ch = sc.next().toLowerCase().charAt(0);
					if(ch == 'n')
						break;
					
				}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
