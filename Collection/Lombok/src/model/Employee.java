package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

	
		// TODO Auto-generated method stub
		private Integer id;
		private String name;
		private Float salary;
		private Float da;
		private Float hra;
		private Float tax;
		private Float totalSalary;
		private String dept;
		private String email;
		private String mob;
		private Float exp;
		private Float workMode;
		private String gender;
		private Integer workingHours;
		private Integer holidays;
		private String designation;
		private String panNo;
		
	
}
