import java.util.Scanner;
public class TestPerson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int age;
		String name;
	    String mob;
	   
		System.out.println("Enter Name");
		name = sc.next();
		System.out.println("Enter Age");
		age = sc.nextInt();
		System.out.println("Enter Mobile number");
		mob = sc.next();
		while(true) {
			try {
				System.out.println("Enter mob");
				mob = sc.next();
				if(mob.length()== 10) {
					for(int i=0 ; i<mob.length(); i++) {
					if(!Character.isDigit(mob.charAt(i))) //if character at index i is not digit throw exception
						throw new Exception("Invalid Mobile Number");
				     }
					break;
				}
			  else {
				throw new Exception("Length must be 10 Digit");
			}//try
			}catch(Exception e) {
				System.out.println(e.getMessage());
			}
		}//while
		
		System.out.println("Thank You !!");
		
		

	}

}
