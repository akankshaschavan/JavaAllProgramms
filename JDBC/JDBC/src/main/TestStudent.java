package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import StudentService.StudentService;
import student.Student;

public class TestStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			StudentService ss = new StudentService();
			Student temp;
			Scanner sc = new Scanner(System.in);
			List<Student>students = new ArrayList<Student>();
			Integer id;
			String name;
			Float marks;
			
			while(true) {
				System.out.println("""
						1.Insert
						2.Display
						3.Search By Id
						4.Search By Name
						5.Delete
						6.Update
						7.Exit
						Enter a choise
						""");
				int ch = sc.nextInt();
				switch(ch) {
				
				case 1:
					System.out.println("Enter Student details");
					System.out.println("Id :");
					id = sc.nextInt();
					System.out.println("Name : ");
					name = sc.next();
					System.out.println("Marks :");
					marks = sc.nextFloat();
					
					ss.insert(new Student(id,name,marks));
					break;
					
				case 2 :
					students = ss.display();
					students.forEach(System.out::println);
					break;
					
				case 3:
					System.out.println("Enter ID :");
					id = sc.nextInt();
					temp = ss.search(id);
					if(temp == null)
						System.out.println("Not Found !!");
					else
						System.out.println(temp);
					break;
					
				case 4:
					System.out.println("Enter name :");
					name = sc.next();
					students = ss.search(name);
					if(students.isEmpty())
						System.out.println("Not Found");
					else
						students.forEach(System.out::println);
					break;
					
				case 5 :
					System.out.println("Enter ID :");
					id = sc.nextInt();
					if(!ss.delete(id))
						System.out.println("Not Found");
					break;
					
				default:System.out.println("Invalid Choise");
				
				case 6:
					System.out.println("Enter Id ");
					id = sc.nextInt();
					temp = ss.search(id);
					if(temp == null)
						System.out.println("Not Found !!");
					
					System.out.println("Enter name");
					name = sc.next();
					System.out.println("Enter marks");
					marks = sc.nextFloat();

					boolean updated = ss.update(new Student(id,name,marks));
					if(updated)
						System.out.println("Updated Sucessfully !");
					else
						System.out.println("Failed !!");
					
					break;
					
				}
			}
			
			}catch(Exception e) {
				e.printStackTrace();
		}

	}

}
