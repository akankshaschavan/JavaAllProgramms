package hashmap;

import java.util.HashMap;

public class MergeHashMaps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Integer,String>map1 = new HashMap<>();
		map1.put(10,"ram");
		map1.put(20, "Mohan");
		map1.put(30, "Veda");
		
		HashMap<Integer,String> map2 = new HashMap<>();
		map2.put(10, "akshda");
		map2.put(40,"sima");
		
		for(Integer x : map2.keySet()) {
			map1.putIfAbsent(x, map2.get(x));
		}
		System.out.println(map1);
	}

}
