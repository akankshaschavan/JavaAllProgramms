import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class TestFileAppend {
  //insert at last in numbers.txt
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fname;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter File name");
		fname = sc.next();
		try(FileWriter fw = new FileWriter(fname,true)){
			String data = sc.nextLine();
			while(!data.equalsIgnoreCase("stop")) { //data is not equal to stop then write
				                                   //stop -> true
				fw.write("\n"+ data);
				data = sc.nextLine();
			}
			}catch(IOException e) {
				e.printStackTrace();
			}
				
			
		
		
	}

}
