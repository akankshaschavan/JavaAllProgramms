package hashmap;

import java.util.HashMap;

public class RemoveKey {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String>map = new HashMap<>();
		map.put(10,"ram");
		map.put(20, "Mohan");
		map.put(30, "Veda");
		
		map.remove(20);
		
		System.out.println(map);

	}

}
