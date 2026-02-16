
public class Employee extends Person {
	private int id;
	private String department;
	private float salary ;
	private String cntHolidays;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, Integer age, String mob, String address, int id, String department, float salary,
			String cntHolidays) {
		super(name, age, mob, address);
		this.id = id;
		this.department = department;
		this.salary = salary;
		this.cntHolidays = cntHolidays;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	public String getCntHolidays() {
		return cntHolidays;
	}
	public void setCntHolidays(String cntHolidays) {
		this.cntHolidays = cntHolidays;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", department=" + department + ", salary=" + salary + ", cntHolidays="
				+ cntHolidays + ", toString()=" + super.toString() + "]";
	}
	
	
	
	
	
	
}
