import java.util.Scanner;
public class LargestOfThreeNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
       int a,b,c;
       System.out.println("Enter Three numbers");
       a = sc.nextInt();
       b = sc.nextInt();
       c = sc.nextInt();
       if(a>b && a>c)
    	   
    	   System.out.println("Largest number : " +a);
       
       else if(b>a && b>c)
    	   
    	   System.out.println("Largest Number :" +b);
       
       else
      
       System.out.println("Largest Number is :" +c);
       
       
	}

}
