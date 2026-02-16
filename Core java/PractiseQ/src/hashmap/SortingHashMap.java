package hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class SortingHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Integer,String> map = new HashMap<Integer,String>();
		map.put(111, "akanksha");
		map.put(102, "Priya");
		map.put(110, "Gita");
		map.put(115, "Riya");
		
		TreeMap<Integer,String> map2 = new TreeMap<>(map);
		
		for(Map.Entry<Integer,String> entry : map2.entrySet()) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}

	}

}
