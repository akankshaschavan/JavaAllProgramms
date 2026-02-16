package hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PrintDuplicateCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		 
		HashMap<Character,Integer> map = new HashMap<Character,Integer>();
		System.out.println("Enter String");
        String str = sc.nextLine();
        
        char[] ch = str.toCharArray();
        
        for( char x : ch) {
        	if(map.containsKey(x)) {
        		map.put(x,map.get(x)+1);
        	}else {
        		map.put(x, 1);
        		
        	}
        }
        for(Map.Entry<Character,Integer> entry : map.entrySet()) {
        	if(entry.getValue() > 1) {                                 //print repiting letters
        		System.out.println(entry.getKey() +":" + entry.getValue());
        	}
        }

	}

}
