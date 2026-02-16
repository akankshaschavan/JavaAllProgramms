package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class FrequencyOfElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> list = new ArrayList<>();
		while(true){
			int n = sc.nextInt();
			if(n == -1)
				break;
			
			list.add(n);
			
		}
		for (int i = 0; i < list.size(); i++) {
            int cnt = 1;
            boolean flag = false;
            for(int k=0 ; k<i ; k++) {               //not print duplicate
            	if(list.get(i).equals(list.get(k)));
            	flag = true;
            	break;	
            } 
            if(flag)
            	continue;
            for(int j=i+1 ; j< list.size() ; j++) {
            	if(list.get(i).equals(list.get(j))) {
            		cnt ++;
            	}
            }
            System.out.println(list.get(i)+ ":" +cnt);
            
        }
		
		
	}

}
