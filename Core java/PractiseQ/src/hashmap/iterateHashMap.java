package hashmap;

import java.util.HashMap;
import java.util.Map;

public class iterateHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	HashMap<Integer,String> map = new HashMap<>();
	map.put(1,"akanksha");
	map.put(2,"sakshi");
	map.put(3, "priya");
	map.put(4, "Riya");
	map.put(5, "Jiya");
	
	for(Map.Entry<Integer,String> entry : map.entrySet()) {
		System.out.println(entry.getKey() +":"+entry.getValue());
	}

	}

}
