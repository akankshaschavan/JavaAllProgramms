package thisuperkeywords;

public class Person {
	String name;
	Person(String name){
		//refers to current class variable
		this.name = name;
		System.out.println("Person name : " + name);
	}

}
