package collection;
import java.util.List;
public class TestCollection1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> emp = List.of(
				new Employee(111,"Akanksha",40000f),
				new Employee(112,"Sanika",60000f),
				new Employee(113,"Rutik",70000f),
				new Employee(114,"Riya",35000f),
				new Employee(115,"Gita",62000f)
				);
		
		for(Employee x : emp) {
			System.out.println(x);
		}
		//emp.forEach(System.out::println); //same as for loop
	}

}
//record : stores data with auto methods
record Employee(Integer id,String name,Float salary) {
	
}