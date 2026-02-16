package thisuperkeywords;

class Student extends Person {
	int roll;
	
	Student(String name,int roll){
		super(name); //calls parent class constructer
		
		this.roll = roll; //calls child class variable
		System.out.println("Student roll : " +roll);
	}
	void show() {
		System.out.println("person name using super :"+ super.name);
		System.out.println("Student roll using this  :" + this.roll);
	}
}
