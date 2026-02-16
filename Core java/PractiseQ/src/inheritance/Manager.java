package inheritance;

 class Manager extends Employee {
	 
	private Float salary;

	public Manager() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Manager(int id, String name) {
		super(id, name);
		// TODO Auto-generated constructor stub
	}

	public Float getSalary() {
		return salary;
	}

	public void setSalary(Float salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Manager [salary=" + salary + ", toString()=" + super.toString() + "]";
	}
	void displayManager() {
		displayEmp();                               //inherited method from parent
		System.out.println("Manager child class :");
		System.out.println("Salary :" +salary);
		
	}
	//overriding method
	void work() {
		System.out.println("manager is working");
	}
	
	

}
