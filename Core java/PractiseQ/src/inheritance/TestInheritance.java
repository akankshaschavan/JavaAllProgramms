package inheritance;

public class TestInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager m1 = new Manager();
		m1.setId(102);
		m1.setName("Akanksha");          //inherited properties from parent attributes id and name
		m1.setSalary(25000f);
		
		System.out.println(m1);
		
		m1.displayManager();
		m1.work();                      //ovrriden method                 
		

	}

}
