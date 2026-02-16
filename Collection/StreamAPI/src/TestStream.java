import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TestStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = new int[] { 10, 20, 30, 40, 50, 60 };
		// array
		Arrays.stream(a);

		// collection

		List.of(10, 29, 12, 22, 39).stream();

		// String

		// "Pallavi.toCharArray()"
		"Pallavi".chars().filter(x -> x == 'i').count();

		// 4.stream itself
		Stream.of(10, 30, 67, 89, 39);

		// consumer - supplier
		// genrate numbers

//		Stream.generate(()->1)          //Supplier
//		.limit(100)
//		.forEach(System.out::println);
//		
		// iterrate
		Stream.iterate(1, x -> x + 1) // Consumer
				.limit(100).forEach(System.out::println);

	}

}
