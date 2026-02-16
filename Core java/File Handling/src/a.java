
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class a {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.print("TechRel > ");
			String command = sc.nextLine();

			switch (command.split(" ")[0]) {
			case "display":

				try (Scanner in = new Scanner(new File(command.split(" ")[1]))) {

					while (in.hasNextLine()) {
						System.out.println(in.nextLine());
					}
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				break;
			case "copy":
				String data ="";
				try (Scanner in = new Scanner(new File(command.split(" ")[1]))) {

					while (in.hasNextLine()) {
						data += in.nextLine()+"\n";
					}
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				try(FileWriter fw = new FileWriter(command.split(" ")[2])){
					
					fw.write(data);
					
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				break;

			case "delete":
				new File(command.split(" ")[1]).delete();
			default:
				break;
			}

		}

	}

}