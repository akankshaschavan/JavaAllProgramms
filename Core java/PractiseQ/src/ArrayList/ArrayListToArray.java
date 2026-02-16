package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayListToArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> list = new ArrayList<>();
		System.out.println("Enter elements");
		while(true) {
			int n = sc.nextInt();
			if(n == -1)
				break;
			list.add(n);
		}
		Integer[] arr = new Integer[list.size()];

        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }

        System.out.println("Array elements:");
        System.out.println(Arrays.toString(arr));
    }
}
