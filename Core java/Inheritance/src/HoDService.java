
import java.util.List;
import java.util.Scanner;

public class HoDService {
	public HoD add() {
		Scanner sc = new Scanner(System.in);
		String name;
		int age;
		String address;
		String mob;
		String dob;
		int id;
		String dept;
		String subject;
		int exp;
		float salary;
		int workingHours;
		int cntHolidays;
		String qualification;
		String exam;

		System.out.println("Enter HOD name:");
		name = sc.next();
		System.out.println("Enter Age:");
		age = sc.nextInt();
		System.out.println("Enter Address:");
		address = sc.next();
		System.out.println("Enter  Mobile number:");
		mob = sc.next();
		System.out.println("Enter DOB:");
		dob = sc.next();
		System.out.println("Enter Id:");
		id = sc.nextInt();
		System.out.println("Enter DEPT:");
		dept = sc.next();
		System.out.println("Enter Subject:");
		subject = sc.next();
		System.out.println("Enter Exp:");
		exp = sc.nextInt();
		System.out.println("Enter Salary:");
		salary = sc.nextFloat();
		System.out.println("Enter Working hours:");
		workingHours = sc.nextInt();
		System.out.println("Enter count of Holidays:");
		cntHolidays = sc.nextInt();
		System.out.println("Enter Qualification:");
		qualification = sc.next();
		System.out.println("Enter exam details:");
		exam = sc.next();

		return new HoD(name, age, address, mob, dob, id, dept, salary, subject, exp, workingHours, cntHolidays,
				qualification, exam);

	}

	public void display(HoD x) {
		System.out.println(x);
	}

	public void display(List<HoD> hod) {
		for (HoD x : hod) {
			System.out.println(x);
		}
	}

	public int search(List<HoD> hod, int id) {
		for (int i = 0; i < hod.size(); i++) {
			if (hod.get(i).getId() == id) {
				return i;

			}
		}
		return -1;

	}

	public boolean searchByName(List<HoD> hod, String name) {
		boolean flag = false;
		for(HoD x:hod) {
			if(x.getName().equalsIgnoreCase(name)) {
				display(x);
				flag = true;
			}
		}
		return flag;
	}

	public boolean searchByDept(List<HoD> hod, String dept) {
		// TODO Auto-generated method stub
		boolean flag=false;
		for(HoD x:hod) {
			if(x.getDept().equalsIgnoreCase(dept)) {
				display(x);
			flag = true;
		  }
		}
		return flag;
	}

	public boolean searchByQualification(List<HoD> hod, String qualification) {
		// TODO Auto-generated method stub
		boolean flag = false;
		for (HoD x: hod) {
		
			if(x.getQualification().equalsIgnoreCase(qualification)) {
				display(x);
			flag = true;
		  }
		}
		return flag;
	}

	public boolean searchByExam(List<HoD> hod, String exam) {
		// TODO Auto-generated method stub
		boolean flag=false;
		for(HoD x: hod) {
			if(x.getExam().equalsIgnoreCase(exam)) {
				display(x);
			flag = true;
		  }
		}
		return flag;
	}
	public boolean searchBySubject(List<HoD> hod,String subject) {
		boolean flag = false;
		for(HoD x: hod) {;
			if(x.getSubject().equalsIgnoreCase(subject)) {
				display(x);
			flag = true;
		  }
		}
		return flag;
	}
	public int searchByExp(List<HoD> hod,int exp) {
		for(int i=0; i < hod.size(); i++) {;
			if(hod.get(i).getExp() == exp) {
				return i;

		  }
		}
		return -1;
		
	}
	public void maxByExp(List<HoD> hod) {
		int max = hod.get(0).getExp();
		
		for(HoD x : hod) {
			if(x.getExp()>max)
				max = x.getExp();
		}
		for(HoD x: hod) {
			if(x.getExp()== max) {
				display(x);
			}
		}
	}
		
	public void maxBySalary(List<HoD> hod) {
		float max = hod.get(0).getSalary();
		for(HoD x : hod) {
			if(x.getSalary()== max) {
				max = x.getSalary();
			}
		}
		for(HoD x :hod) {
			if(x.getSalary() == max) {
				display(x);
			}
		}
	}
		
	public boolean delete(List<HoD> hod,int id) {
		for(HoD x:hod) {
			if(x.getId()== id) {
				hod.remove(x);
				return true;
			}
		}
		return false;
	}
	
}