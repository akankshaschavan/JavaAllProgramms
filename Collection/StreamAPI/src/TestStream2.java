import java.util.List;

public class TestStream2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> data = List.of(10,20,30,11,23,9,0,3,9,20,7);
		//1.forEach
//		data.stream().forEach(System.out::println);   //consumer : not return calculated value
		
//      2.Reduce
		 
//		System.out.println(data.stream().reduce((x,y) -> x + y).get());
		
//      3.count
		System.out.println(
				data.stream().distinct().count()
			);
		
		
		
		
		

	}

}
