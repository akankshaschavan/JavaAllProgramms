package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class CheckValueExist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		HashMap<Integer,String>map1 = new HashMap<>();
		map1.put(10,"ram");
		map1.put(20, "Mohan");
		map1.put(30, "Veda");
	
		System.out.println("enter value");
		String  x = sc.nextLine();
	    
		if(map1.containsValue(x))
			System.out.println("Present");
		else
		
			System.out.println("Not Present");
		
	   
	}
}
