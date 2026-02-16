import java.util.Scanner;
import java.util.Arrays;
public class ArrayOperations {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of elements");
		int n = sc.nextInt();
		int[]arr = new int[n];
		
		System.out.println("Enter Elements in array");
		for(int i=0;i<n;i++) {
			
			arr[i]= sc.nextInt();
			
		}
		int sum =0;
		for(int num : arr) {
			sum += num;
			
		}
		double avg = 0;
		for(int num :arr) {
			avg = (sum)/n;
		}
		int max =arr[0];
		for(int num : arr) {
			if(num > max)
				max = num;
		}
		int min = arr[0];
		for(int num :arr) {
			
			if(num < min)
				min = num;
		}
		int evenCount =0;
		int oddCount = 0;
		for(int num :arr) {
			if(num % 2 == 0)
				evenCount++;
			else
				oddCount++;
			
		}
		
		System.out.println("Sum is :"+sum);
		System.out.println("Avarage is:"+avg);
		System.out.println("Max is :"+max);
        System.out.println("Min is: "+min);
        System.out.println("Even Count is:"+evenCount);
        System.out.println("Odd Count is:"+oddCount);
        
        Arrays.sort(arr);
        System.out.println("Sorted array is"+Arrays.toString(arr));
        
	}

}
