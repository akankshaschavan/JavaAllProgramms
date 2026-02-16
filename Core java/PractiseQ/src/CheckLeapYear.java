import java.util.Scanner;
public class CheckLeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
     int y;
     System.out.println("Enter year");
     y = sc.nextInt();
     
     if((y % 4 == 0 && y % 100 != 0) ||(y % 400 == 0)) {
    	 System.out.println(  y + " is Leap year");
     }else
    	 System.out.println( y + " not leap year");
	}

}
