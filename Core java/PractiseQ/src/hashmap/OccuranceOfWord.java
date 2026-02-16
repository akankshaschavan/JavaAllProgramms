package hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OccuranceOfWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter sentence");
		String sentence = sc.nextLine();
		
		String[] words = sentence.split("\\s+") ;
		
		HashMap<String,Integer> map = new HashMap<>();
		for(String word : words) {
			word = word.toLowerCase();		
					if(map.containsKey(word)) { 
				map.put(word,map.get(word)+1); //map.get(word)retrives current count and adds one
			}
			else {
				map.put(word,1);
			}
		}
		for(Map.Entry<String,Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey()+":"+entry.getValue());
		}

	}

}
