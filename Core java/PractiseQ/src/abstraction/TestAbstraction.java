package abstraction;

public class TestAbstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//upcasting : parent ref child obj
		
		Employee e = new Manager();
		
		
		e.input();//abstract method
		
		//concrete method
		Manager m = new Manager();
		m.displayEmp();
		
		
		
		

	}

}
