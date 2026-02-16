package inheritance;

public class Employee {
	private int id;
	private String name;
	
	public Employee() {
		
	}

	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", toString()=" + super.toString() + "]";
	}
	void displayEmp() {
		System.out.println("Employee parent class :");
		System.out.println("Employee Id :" +id);
		System.out.println("Employee name : " +name);
	
	}
	
	void work() {
		System.out.println("Employee is working");
	}
	
	
	
	

}
