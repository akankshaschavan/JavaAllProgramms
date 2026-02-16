package polymorphism2;

public class Employee {
	//same method in same class but different no of parameters and their data types
	void work() {
		System.out.println("Employee is working");
	}
	
	void work(String task) {
		System.out.println("Employee is working on task :" + task);
	}
	
	void work(String task,int hours) {
		System.out.println("Employee is woring on " + task + "for" + hours + "hours" );
	}

}
