import java.util.Comparator;
import java.util.List;

public class TerminationOperation {

	public static void main(String[] args) {
		List<Integer> data = List.of(10,57,20,30,23,40,20,60,50,10);
//		1.Min		
//		System.out.println(data.stream().min(Comparator.naturalOrder()));
		
		
//		2.Max
//		System.out.println(data.stream().max(Comparator.naturalOrder()).get());
//		System.out.println(data.stream().max((a,b) -> a -b).get());
		
		
//		3.findfirst()
		
//		System.out.println(data.stream().findFirst());
		
//		4.FindAny
//		System.out.println(data.stream().filter(x -> x % 2 != 0).findAny());
//		System.out.println(data.stream().findAny());
		
		//predicate
		
//     6.AnyMatch : at least one match then true
//		System.out.println(data.stream().anyMatch(x -> x ==90)); //false
//		System.out.println(data.stream().anyMatch(x -> x >50));   //true
		
//		7.AllMatch : all match then true
//		System.out.println(data.stream().allMatch(x -> x > 9));  //true
//		System.out.println(data.stream().allMatch(x -> x > 50)); // false 
		
//		8.noneMatch : no match then true
		
		System.out.println(data.stream().noneMatch(x -> x == 99)); //true
		System.out.println(data.stream().noneMatch(x -> x == 23));  //false
		
		
	}

}
