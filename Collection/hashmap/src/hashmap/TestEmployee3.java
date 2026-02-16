package hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestEmployee3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		HashMap<String, Employee> map = new HashMap<>();
		Integer id;
		String name;
		String email;
		String dept;
		String mob;
		Float salary;
		Employee result;

		while (true) {
			System.out.println("""
					1.Add
					2.Display
					3.Search By mob
					4.Delete By mob
					5.Search By Email
					6.Exit
					Enter your choise :""");
			int ch = sc.nextInt();

			switch (ch) {
			case 1:
				System.out.println("Enter Employee details :");
				while (true) {
					System.out.println("Enter Mob");
					mob = sc.next();
					if (map.containsKey(mob))
						System.out.println("Already Exists !!!");
					else
						break;
				}
				System.out.println("Enter Id :");
				id = sc.nextInt();
				System.out.println("Enter name :");
				name = sc.next();
				System.out.println("Enter Dept");
				dept = sc.next();

				System.out.println("Enter Email");
				email = sc.next();
				System.out.println("Enter Salary");
				salary = sc.nextFloat();

				map.put(mob, new Employee(id, name, email, mob, dept, salary));
				break;

			case 2:
				for (Map.Entry<String, Employee> entry : map.entrySet()) {
					System.out.println(entry.getKey() + ":" + entry.getValue());
				}
				break;

			case 3:
				System.out.println("Enter Mob");
				mob = sc.next();
				result = map.get(mob);
				if (result == null)
					System.out.println("Not Found !!!");
				else
					System.out.println(result);
				break;

			case 4:
				System.out.println("Enter mob");
				mob = sc.next();
				map.remove(mob);
				break;

			case 5:
				System.out.println("Enter Email");
				email = sc.next();
				boolean flag = true;
				for (Map.Entry<String, Employee> entry : map.entrySet()) {
					Employee val = entry.getValue();
					if (val.getEmail().equalsIgnoreCase(email)) {
						System.out.println(val);
						flag = false;
						break;
					}
				}
				if (flag)
					System.out.println("Not Found");
				break;

			case 6:
				System.exit(0);
				break;

			default:
				System.out.println("Invalid choise");

			}

		}

	}

}
