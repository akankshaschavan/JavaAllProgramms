import java.util.Scanner;
import java.util.List;
public class EmployeeService {
    public Employee add() {
		Scanner sc= new Scanner(System.in);
		int id;
		String name;
		String dept;
		float salary;
		double total;
		
		System.out.println("Enter id:");
		id = sc.nextInt();
		System.out.println("Enter name:");
		name = sc.next();
		System.out.println("Enter dept:");
		dept = sc.next();
		System.out.println("Enter salary:");
		salary = sc.nextFloat();
		
		return new Employee(id,name,dept,salary);
		
		
	}
	public void display(Employee x) {
		System.out.println(x);            //for single display
	}

	public void display(List<Employee> emp ) {
		for(Employee x : emp) {
			System.out.println(x);           //for multiple data display
		}
	}
	
	public int search(List<Employee> emp,int id) {
		for(int i=0; i<emp.size(); i++) {
			if(emp.get(i).getId()== id)
				return i;
		}
		return -1;
	}
	public double totalSalaryExpense(List<Employee> emp) {
		double total=0;
		for(Employee x : emp) {
			total = total + x.getSalary();
		}
		return total;
		
		
	}

}
