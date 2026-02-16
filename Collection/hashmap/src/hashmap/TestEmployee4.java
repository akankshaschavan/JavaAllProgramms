package hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestEmployee4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Integer id;
		String name;
		String email;
		String dept;
		String mob;
		Float salary;
		boolean flag;
		Employee result;
        //key : email
		HashMap<String, Employee> emp = new HashMap<>();
		while (true) {
			System.out.println("""

					1.Add
					2.Display
					3.Search by Email
					4.Delete By Email
					5.Search by id
					6.Delete By id
					7.search By mob
					8.Search by name
					9.search By dept
					10.Exit
					Enter your choise :
					""");
			int ch = sc.nextInt();

			switch (ch) {

			case 1:
				System.out.println("Entetr Employee Details :");
				while (true) {
					System.out.println("Enter  email:");
					email = sc.next();
					if (emp.containsKey(email))
						System.out.println("Already Exits !!");
					else

						break;
				}
				System.out.println("Enter Id :");
				id = sc.nextInt();
				System.out.println("Enter name :");
				name = sc.next();
				System.out.println("Enter Dept :");
				dept = sc.next();
				System.out.println("Enter Mob :");
				mob = sc.next();
				System.out.println("Enter Salary :");
				salary = sc.nextFloat();

				emp.put(email, new Employee(id, name, email, dept, mob, salary));
				break;

			case 2:
				for (Map.Entry<String, Employee> entry : emp.entrySet()) {
					String key = entry.getKey();
					Employee val = entry.getValue();
					System.out.println(key + ":" + val);
				}
				break;

			case 3:
				System.out.println("Enter email");
				email = sc.next();
				result = emp.get(email);
				if (result == null)
					System.out.println("Not Found !!");
				else
					System.out.println(result);
				break;

			case 4:
				System.out.println("Enter email");
				email = sc.next();
				emp.remove(email);
				break;

			case 5:
				System.out.println("Enter Id :");
				id = sc.nextInt();
				flag = true;

				for (Map.Entry<String, Employee> entry : emp.entrySet()) {
					Employee val = entry.getValue();
					if (val.getId().equals(id))
						System.out.println(val);
					flag = false;
					break;
				}
				if (flag)
					System.out.println("Not Found !!");
				break;
				
			case 6:
				System.out.println("Enter Id :");
				id = sc.nextInt();
				
				emp.remove(id);
				break;

			case 8:
				System.out.println("Enter name");
				name = sc.next();
				flag = true;
				for (Map.Entry<String, Employee> entry : emp.entrySet()) {
					Employee val = entry.getValue();
					if (val.getName().equalsIgnoreCase(name)) {
						System.out.println(val);
						flag = false;
						break;
					}
				}
				if (flag)
					System.out.println("Not Found");

				break;

			case 7:
				System.out.println("Enter mob");
				mob = sc.next();

				flag = false;
				for (Map.Entry<String, Employee> entry : emp.entrySet()) {
					Employee val = entry.getValue();
					if (val.getMob().equalsIgnoreCase(mob))
						System.out.println(val);
					flag = true;
					break;
				}
				if (!flag)
					System.out.println("Not Found");
				break;

			case 9:
				System.out.println("Enter Dept :");
				dept = sc.next();
				ArrayList<Employee> list = new ArrayList<>(); // Allows multiple employee to be stored

				for (Employee x : emp.values()) { // emp is map
					if (x.getDept().equalsIgnoreCase(dept))
						list.add(x);
				}

				if (list.isEmpty()) {
					System.out.println("Not Found !!");
				} else

					for (Employee e : list) {
						System.out.println(e);
					}
				break;
			case 10:
				System.exit(0);
				break;

			default:
				System.out.println("Invalid choise");

			}

		}

	}

}
