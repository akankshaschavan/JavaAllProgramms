
public class Person {
	protected String name;
	protected int age;
	protected String address;
	protected String mob;
	protected String dob;
	
	
	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	public Person(String name, int age, String address, String mob, String dob) {
		super();
		this.name = name;
		this.age = age;
		this.address = address;
		this.mob = mob;
		this.dob = dob;
	}



	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", address=" + address + ", mob=" + mob + "]";
	}

}
