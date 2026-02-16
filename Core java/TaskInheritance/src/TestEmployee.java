import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		List<Employee> emp = new ArrayList<>();
		EmployeeService employeeService = new EmployeeService();
		int id,loc,age;
		String department,name,mob;
		float salary;
		
		while(true) {
			System.out.println("""
					1.Add
					2.Display
					3.Search
					4.Update Salary
					5.Delete By Id
					6.search by name,department,
					7.Exit
					Enter a choise:
					
					""");
			int ch = sc.nextInt();
			switch(ch) {
			case 1:
				emp.add(employeeService.add());
				break;
			case 2:
				employeeService.display(emp);
				break;
				
			case 3:
				System.out.println("Enter Id");
				id= sc.nextInt();
				loc = employeeService.search(emp, id);
				if(loc == -1)
					System.out.println("Not Found !!");
				else
					employeeService.display(emp.get(loc));
				break;
				
			case 4:
				System.out.println("Enter Id");
				id = sc.nextInt();
				loc = employeeService.search(emp,id);
				if(loc == -1) 
					System.out.println("Not Found");
				else
					System.out.println("Enter new Salary");
				    salary = sc.nextFloat();
				    emp.get(loc).setSalary(salary);
				    break;
				    
			case 5:
				System.out.println("Enter Id for delete");
				id = sc.nextInt();
				if(!employeeService.delete(emp, id))
					System.out.println("Not Found");
				break;
				
			case 6:
				System.out.println("Enter input");
				String input = sc.next();
				if(employeeService.searchByInput(emp, input)== false) {
					System.out.println("NOT FOUND !!");
				}
				break;
				
				
			case 7:
				System.exit(0);
				
			default:
				System.out.println("INVALID CHOISE");
				break;
				
				
				
			
			}

			
		}

	}

}
