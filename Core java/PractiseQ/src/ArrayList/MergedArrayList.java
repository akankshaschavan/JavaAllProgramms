package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class MergedArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list1 = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter elements");
		while(true) {
			int n = sc.nextInt();
			if(n == -1) {
				break;
			}
			list1.add(n);
		}
		ArrayList<Integer> list2 = new ArrayList<>();
		System.out.println("Enter elements");
		while(true) {
			int n = sc.nextInt();
			if(n == -1) {
				break;
			}
			list2.add(n);
		}
		ArrayList<Integer>merged = new ArrayList<>();
		for(int i=0 ; i < list1.size(); i++) {
			if(!merged.contains(list1.get(i)))
			merged.add(list1.get(i));
		}
		for(int i=0 ; i<list2.size();i++) {
			if(!merged.contains(list2.get(i)))
			merged.add(list2.get(i));
		}
        System.out.println("Merged arrayList :" +merged);
	}

}
