package collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestStudentCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		List<Student> student = new ArrayList<>();
		
		Integer roll;
		String name;
		Float marks;
		
		System.out.println("Enter n");
		int n = sc.nextInt();
		
		for(int i = 0; i< n; i++) {
			System.out.println("Enter Student Roll:");
			roll = sc.nextInt();
			System.out.println("Enter Student Name:");
			name = sc.next();
			System.out.println("Enter Student marks:");
			marks = sc.nextFloat();
			
			student.add(new Student(roll,name , marks));
			}
		System.out.println("Enter Student Roll for search:");
		roll = sc.nextInt();
		boolean flag = true;
		for(Student x : student) {
			if(x.roll() == roll) {
				System.out.println(x);
			flag = false;
			}
		}
		if(flag)
			System.out.println("NOT FOUND !!");
	}
	
}
record Student(Integer roll,String name,Float marks) {
	
}
	


