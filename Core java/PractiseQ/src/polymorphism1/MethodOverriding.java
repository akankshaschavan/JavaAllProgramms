package polymorphism1;

public class MethodOverriding {
	public static void main(String[] args) {
		
		 MathStudent m = new MathStudent();
		 m.study();  //calls child method (Overriden method) 
		 
		 Student s = new Student();
		 s.study();    //parent method
	}

}
