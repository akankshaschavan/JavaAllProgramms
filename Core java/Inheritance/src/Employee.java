public class Employee extends Person{
	private int id;
	private float salary;
	
	public Employee(String name, int age, String address, String mob, String dob, int id, float salary) {
		super(name, age, address, mob, dob);
		this.id = id;
		this.salary = salary;
	}

	public Employee() {
		super();
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", salary=" + salary + ", toString()=" + super.toString() + "]";
	}
	

	
	
	
	
	
	
	
	
	
}