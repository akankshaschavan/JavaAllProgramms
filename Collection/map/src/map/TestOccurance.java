package map;

import java.util.Hashtable;

public class TestOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Hashtable<Integer,Integer> map = new Hashtable<Integer,Integer>();
		
		Integer input[] = new Integer[] {
				10,50,20,10,50,60,70,10,20
		};
		
		for(Integer x : input) {
			if(map.containsKey(x)) {
				map.put(x,map.get(x)+1);
			}
				else
					map.put(x,1);
			}
		
		
        System.out.println(map);
	}

}
