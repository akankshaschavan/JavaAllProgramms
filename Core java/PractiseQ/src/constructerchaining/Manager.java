package constructerchaining;

public class Manager extends Employee {
	
	Manager(){
		super(); //calls parents constructer
		System.out.println("Manager Constructer");
	}

}
