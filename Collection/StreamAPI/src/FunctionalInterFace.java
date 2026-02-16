
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class FunctionalInterFace {
       //Functional interface types
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//function :Function
		Function<Integer,Integer> add = x -> x + x;
		System.out.println("Addition : "+add.apply(10));
		
		Function<String,Boolean> fun = x -> x.startsWith("p");     //accept 1 input and returns one input
		System.out.println(fun.apply("pallavi"));
		System.out.println(fun.apply("Snehal"));
		
		Function<String,Boolean> f = n1 -> n1.endsWith("a");
		System.out.println(f.apply("akanksha"));
		
		//function - BinaryOperater
		
		BinaryOperator<Integer> fun1 = (x,y) -> x + y;             //same integer type for inputs and output
		System.out.println("Addition :" + fun1.apply(19,4));
		
		BinaryOperator<Float> fun2 = (a,b) -> a-b;
		System.out.println("Subtraction is :" +fun2.apply(34.10f,10.20f));
		
		
		// function :BiFunction
		BiFunction<Integer,Float,Float> add2 =(x,y) -> x +y;     //different output and input type
		System.out.println("Addition : " + add2.apply(34,0.5f));
		//Consumer
		Consumer<Integer> con = x -> System.out.println(x);
		con.accept(5);
		
		//Supplier
		Supplier<String> sup = () -> "Pallavi";
	    System.out.println(sup.get());
	}

}
