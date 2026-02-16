package hashmap;

import java.util.HashMap;
import java.util.Map;

public class CommonKeys {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String>map1 = new HashMap<>();
		map1.put(10,"ram");
		map1.put(20, "Mohan");
		map1.put(30, "Veda");
		
		HashMap<Integer,String> map2 = new HashMap<>();
		map2.put(10, "akshda");
		map2.put(40,"sima");
		map2.put(20, "Prisha");
		
		
		for(Integer x : map1.keySet()) {
			if(map2.containsKey(x))
				System.out.println( x);
		}
		
	}

}
