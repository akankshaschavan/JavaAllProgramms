package collection;

import java.util.List;
import java.util.Scanner;

public class TestEmployeeSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee>emp = List.of(
				
				new Employee(111,"Akanksha",40000f),
				new Employee(112,"Sanika",60000f),
				new Employee(113,"Rutik",70000f),
				new Employee(114,"Riya",35000f),
				new Employee(115,"Gita",40000f)
				
				);
		Scanner sc = new Scanner(System.in);
		 //2nd largest salary
		
//		Float salary = emp.stream()
//		.map(Employee::salary)
//		.sorted(Comparator.reverseOrder())
//		.distinct()
//		.skip(1)
//		.findFirst()
//		.get();
//		System.out.println(salary);
		
		System.out.println("Enter Id for search");
		int key = sc.nextInt();
		Employee temp = emp.stream()
				.filter(x -> x.id() == key)
				.findAny()
				.orElse(null);
		
		System.out.println((temp == null) ? "Not Found !!" : temp);
				
	}

}
