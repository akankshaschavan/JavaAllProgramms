import java.util.function.Predicate;

//Functioval interface type
public class TestPredicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Functional interface type
		//predicate : check condition true or false
		Predicate<Integer> possitive = x -> x > 0;
		Predicate<Integer> even = x -> x % 2 == 0;
		System.out.println(possitive.and(even).test(-115)); //false
		
		
        Predicate<Integer>evenodd = n -> n % 2 == 0;
	    System.out.println(evenodd.test(19));//false
	    System.out.println(evenodd.test(12));//true
	    
	    Predicate<Integer> negative = a -> a < 0;
	    Predicate<Integer> odd =  b -> b%2 != 0;
	    System.out.println(negative.and(odd).test(-67));

	}

}
