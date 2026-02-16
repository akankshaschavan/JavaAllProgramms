
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.util.Scanner;

public class TestFileHandling {
	
            //fileWriter
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	            String fname;
	            Scanner sc = new Scanner(System.in);
	            System.out.println("Enter File Name:");
	            fname = sc.next();
	            try(FileWriter fw = new FileWriter(new File(fname))){
	            	String data = sc.nextLine();
	            	while(!data.equalsIgnoreCase("stop")) {
	            		fw.write(data +"\n");
	            		data = sc.nextLine();
	            	}
	            }catch(IOException e) {
	            	e.printStackTrace();
	            	
	            }
	            
		}

	}



