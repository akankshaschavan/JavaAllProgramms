import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class TestHoD {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<HoD> hod = new ArrayList<>();

		HoDService hodService = new HoDService();
		int id, loc,exp,age,holidays;
		String name, dept,qualification,exam,subject;
		float salary;
		while (true) {
			System.out.println("""
					1.Add
					2.Display
					3.Search By ID
					4.Search By Name
					5.Search By Dept
					6.Search By Qualification
					7.Search By Exam
					8.Search By Subject
					9.Search By Exp
					10.search Max By Exp
					11.search Max by Salary
					12.Delete by Id
					13.Update salary
					14.Update Exp
					15.Update Age
					16.Update Holidays
					17.Update subject
					18.update Dept
					19.Exit
					Enter a choise:

					""");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				hod.add(hodService.add());
				break;

			case 2:
	
					hodService.display(hod);

			
				break;
			case 3:
				System.out.println("Enter a ID");
				id = sc.nextInt();
				loc = hodService.search(hod, id);
				if (loc == -1)
					System.out.println("Not Found !!");

				else
					hodService.display(hod.get(loc));
				break;
			case 4:
				System.out.println("Enter name");
				name = sc.next();
				if (!hodService.searchByName(hod, name))
					System.out.println("Not found");
				break;

			case 5:
				System.out.println("Enter dept");
				dept = sc.next();
				if (!hodService.searchByDept(hod, dept))
					System.out.println("Not Found !!");
				break;

			case 6:
				System.out.println("Enter Qualification");
				qualification = sc.next();
				if(!hodService.searchByQualification(hod,qualification))
					System.out.println("NOt Found !!");
				break;
				
			case 7:
				System.out.println("Enter a Exam name");
				exam = sc.next();
				if(!hodService.searchByExam(hod,exam))
					System.out.println("Not found !!");
				break;
			case 8:
				System.out.println("Enter a subject name");
				subject = sc.next();
				if(!hodService.searchBySubject(hod,subject))
					System.out.println("Not Found !!");
				break;
				
			case 9:
				System.out.println("Enter the Experiance in years");
				exp = sc.nextInt();
				loc = hodService.searchByExp(hod, exp);
				if (loc == -1)
					System.out.println("Not Found !!");

				else
					hodService.display(hod.get(loc));
				break;
				
			case 10:
			    hodService.maxByExp(hod);
				break;
				
			case 11:
				hodService.maxBySalary(hod);
				break;
			case 12:
				System.out.println("Enter ID for delete");
				id = sc.nextInt();
				if(!hodService.delete(hod,id))
					System.out.println("Not Found");
				break;
				
			case 13:
				System.out.println("Enter Id");
				id = sc.nextInt();
				loc = hodService.search(hod, id);

				if (loc == -1)
					System.out.println("Not Found");
				else {
					System.out.println("Enter New Salary");
					salary = sc.nextFloat();

					hod.get(loc).setSalary(salary);
				}
				break;

				
			case 14:
				System.out.println("Enter a ID");
				id = sc.nextInt();
				
				loc = hodService.search(hod, id);
				if(loc == -1) 
					System.out.println("Not Found");
				
				else {
					System.out.println("Enter new Experiance");
					exp = sc.nextInt();
					hod.get(loc).setExp(exp);
					
				}
				break;
				
			case 15:
				System.out.println("Enter Id");
				id = sc.nextInt();
				loc = hodService.search(hod,id);
				if(loc == -1) {
					System.out.println("Not found");
				}
				else {
					System.out.println("Enter new Age");
					age = sc.nextInt();
					hod.get(loc).setAge(age);
					
				}
				break;
			case 16:
				System.out.println("Enter Id");
				id = sc.nextInt();
				loc = hodService.search(hod, id);
				if(loc == -1) {
					System.out.println("Not Found");
				}
				else {
					System.out.println("Enter new count of Holiday");
					holidays = sc.nextInt();
					hod.get(loc).setCntHolidays(holidays);
				}
				break;
			case 17:
				System.out.println("Enter Id");
				id = sc.nextInt();
				loc = hodService.search(hod, id);
				if(loc == -1) {
					System.out.println("Not Found");
				}
				else {
					System.out.println("Enter new Subject");
					subject = sc.next();
					hod.get(loc).setSubject(subject);
				}
				break;
			case 18:
				System.out.println("Enter id");
				id = sc.nextInt();
				loc = hodService.search(hod,id);
				if(loc == -1) {
					System.out.println("Not Found");
				}
				else {
					System.out.println("Enter new Dept");
					dept = sc.next();
					hod.get(loc).setDept(dept);
				}
				break;
			case 19:
				System.exit(0);
				
				
			default:
				System.out.println("INVALID CHOISE");
				break;
				

			}
		}

	}

}
