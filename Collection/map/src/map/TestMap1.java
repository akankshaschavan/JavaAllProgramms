package map;

import java.util.Hashtable;
import java.util.Map.Entry;

public class TestMap1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hashtable<String , String> hs = new Hashtable<String,String>(10);
		hs.put("111","Pallavi");
		hs.put("112", "Riya");
		hs.put("113", "Diya");
		hs.put("114", "Siya");
		hs.put("115", "Ved");
		hs.put("116", "Gargi");
		hs.put("117", "Sanika");
		hs.put("115", "Vedika");
		hs.put("115", "Raj");
		hs.put("115", "Devika");
		
		for(Entry<String,String> entry :hs.entrySet()) {
			String key = entry.getKey();
			String val = entry.getValue();
			
			System.out.println(key + " => " + val);
		}
		
 //	for(String x : hs.keySet()) {
//System.out.println(x + " => "+hs.get(x));
//		}
		
		

	}

}
