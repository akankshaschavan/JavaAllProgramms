
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		List<Employee> emp = new ArrayList<>();
		EmployeeService employeeService = new EmployeeService();
		int id,index,loc;
		String name,dept;
		float salary;
		double total = 0;
		while(true) {
			System.out.println("""
					1.Add
					2.Display
					3.Search By Id
					4.update salary
					5.Total salary expenses
					6.Exit
					Enter your choise:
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
				System.out.println("Enter a ID");
				id = sc.nextInt();
				index = employeeService.search(emp, id);
				if (index == -1)
					System.out.println("Not Found !!");

				else
					employeeService.display(emp.get(index));
				break;
						
			case 4:
				System.out.println("Enter Id");
				id = sc.nextInt();
				loc = employeeService.search(emp, id);
				if(loc == -1) {
					System.out.println("NOT FOUND !!");
				}
			    else {
				System.out.println("Enter new salary");
				salary = sc.nextInt();
				emp.get(loc).setSalary(salary);
			    }
				break;
				
			case 5:
				total = employeeService.totalSalaryExpense(emp);
				System.out.println("Total salary Expenses :" + total);
		        break;
				
			case 6:
				System.exit(0);
				
			default:
				System.out.println("Invalid Choise");
			}
		
		}
	}
}


