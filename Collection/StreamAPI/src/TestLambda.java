
public class TestLambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       //add
	   Arith arith = (x,y)  -> x + y;
	   System.out.println("Addtion : " +arith.add(10,20 ));
	   
	   //print
	   Demo demo = () -> System.out.println("Hello");
	   demo.print();
	    
	   //Check EvenOdd
	   EvenOdd evenodd = n -> n % 2 == 0;   //interface name
	   int n = 10;
	   if(evenodd.check(n))                      //check is method
		   System.out.println("Even");
	   else
		   System.out.println("Odd");
	   
	   //square
	   Printsquare sq = n1 -> n1 * n1;
	   System.out.println("Square of n1 is :" +sq.square(8));
	   
	   //subtraction
	   Subtraction s = (p,q) -> p - q;
	   System.out.println("Subtraction is : " + s.sub(90,40));
	}

}
@FunctionalInterface
interface Arith{
	int add(int a,int b);
}
@FunctionalInterface
interface Demo{
	void print();
}

@FunctionalInterface
interface EvenOdd{
	boolean check(int n1);
}
@FunctionalInterface
interface Printsquare{
	int square(int n);
}
@FunctionalInterface
interface Subtraction{
	int sub(int p, int q);
}
