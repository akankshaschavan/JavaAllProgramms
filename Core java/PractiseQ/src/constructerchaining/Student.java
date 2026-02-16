package constructerchaining;
//calling constructer in same class
public class Student {
	
	Student(){
		this(101); //calls parameterised constructer
		System.out.println("default constructer");
	}
	
	Student(int id){
		System.out.println("Value :" +id);
	}

}
