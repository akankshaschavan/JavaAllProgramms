

import java.util.Comparator;
import java.util.List;

public class StreamIntermidiateOperations {
	public static void main(String[] args) {
//		Intermidiate operation
		List<Integer> data = List.of(10, 20, 30, 11, 23, 10, 60, 20);
//		
//		1.Filter
//		
//		data.stream().filter((x)-> x > 20).forEach(System.out::println);
//		
//		2.Map
//		
//		data.stream().map(x -> x *2).forEach(System.out::println);
//		data.stream().filter(x -> x % 2 == 0).map(x -> x * x).forEach(System.out::println);;
//		
//		3.Distinct
//		
//	    data.stream().distinct().forEach(System.out::println);
//		
//		4.skip : skip start input
//		
//		data.stream().skip(3).forEach(System.out::println);

//		5.Sorted
		
//		data.stream().sorted().forEach(System.out::println);
//		data.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
//      6.limit :take input from start
		
//		data.stream().limit(5).forEach(System.out::println);
		
//		7.peek
		
		data.stream().peek(x -> System.out.println(x)).filter(x -> x % 2 == 0).count();
		
	}

}
