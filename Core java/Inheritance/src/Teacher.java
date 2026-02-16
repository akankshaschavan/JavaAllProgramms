
public class Teacher extends Person {
	
	protected int id;
	protected String dept;
      protected String subject;
      protected int exp;
      protected float salary;
      protected Teacher() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Teacher(String name, int age, String address, String mob, String dob, int id, String dept, float salary,
			String subject, int exp) {
		super(name, age, address, mob, dob);
		this.id = id;
		this.dept = dept;
		this.salary = salary;
		this.subject = subject;
		this.exp = exp;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public int getExp() {
		return exp;
	}
	public void setExp(int exp) {
		this.exp = exp;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Teacher [id=" + id + ", dept=" + dept + ", salary=" + salary + ", subject=" + subject + ", exp=" + exp
				+ ", toString()=" + super.toString() + "]";
	}
	
	
}

