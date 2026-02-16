
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.IOException;
//Employee.java
public class TestEmployeeSlip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int id;
		 String name;
		 Float basicSalary;
		 Float da;
		 Float hra;
		 Float tax;
		 Float totalSalary;
		 Boolean setIsSalarySlip = false;
		
		List<Employee>emp = new ArrayList<Employee>();
        Scanner sc = new Scanner(System.in);
        while(true) {
        	System.out.println("""
        			1.Add
        			2.Display
        			3.Generate Salary Slip
        			4.Exit
        			Enter your choise
        			"""
        			);
        	int ch = sc.nextInt();
        	
        	
        	switch(ch) {
        	case 1:
        		System.out.println("Enter Employee details");
            	System.out.println("Enter Employee Id :");
            	id = sc.nextInt();
            	System.out.println("Enter Employee Name :");
            	name = sc.next();
            	System.out.println("Enter Employee Basic Salary");
            	basicSalary = sc.nextFloat();
            	System.out.println("Enter Employee DA");
            	da = sc.nextFloat();
            	System.out.println("Enter Employee HRA");
            	hra = sc.nextFloat();
            	System.out.println("Enter Employee Tax");
            	tax = sc.nextFloat();
            	totalSalary = basicSalary + ((basicSalary *(da + hra - tax))/100);
            	emp.add(new Employee(id,name,basicSalary,da,hra,tax,totalSalary,false));
            	break;
            	
        	case 2:
        		for(Employee x : emp) {
        			System.out.println(x);
        		}
            	break;
        	case 3:
        		for(Employee x : emp) {
        			if(x.getIsSalarySlip() == false) {
        				try(FileWriter fw = new FileWriter(new File(x.getId()+"_"+x.getName()+".txt"))){
        					fw.write(x.toString());
        					x.setIsSalarySlip(true);
        					
        				}catch(IOException e) {
        					e.printStackTrace();
        				}
        			}
        		}
        		
            	break;
            	
        	case 4:
        		System.exit(0);
        		break;
        		
        	default:System.out.println("Invalid choise");
        	break;
            	
        	}
        }
	}

}
