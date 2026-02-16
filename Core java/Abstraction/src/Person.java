
public abstract class Person {
	 protected String name;
	 protected Integer age;
	 protected String mob;
	 protected String address;
	
	
	public Person() {
		super();
	}

	public Person(String name, int age, String mob, String address) {
		super();
		this.name = name;
		this.age = age;
		this.mob = mob;
		this.address = address;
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

	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", mob=" + mob + ", address=" + address + "]";
	}
	
	
	

	public abstract void accept();
	public abstract void display();
	

}
