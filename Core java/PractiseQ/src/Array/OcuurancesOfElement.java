package Array;

import java.util.Scanner;

public class OcuurancesOfElement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();

        int[] a = new int[n];
        System.out.println("Enter elements :");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            int cnt = 1;   // reset count for each element

            // count occurrence
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    cnt++;
                }
            }

            // for not printing repeating elements
            boolean flag = false;  //print cnt
            for (int k = 0; k < i; k++) {
                if (a[k] == a[i]) {
                    flag = true;   //don't print cnt
                    break;
                }
            }

            if (!flag) {
                System.out.println(a[i] + " : " + cnt);
            }
        }
    }
}