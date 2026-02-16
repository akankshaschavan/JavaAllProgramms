package Addition;

public class ArithOperationsImpl implements ArithOperations {

	@Override
	public Integer add(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a+b;
	}

	@Override
	public Integer sub(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a-b;
	}

	@Override
	public Integer mul(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a*b;
	}

	@Override
	public Integer div(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a/b;
	}

	@Override
	public Integer mod(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a%b;
	}

	@Override
	public Integer min(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a < b ? a : b;
	}

	@Override
	public Integer max(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return a > b ? a:b;
	}

	@Override
	public Boolean isequal(Integer a, Integer b) {
		// TODO Auto-generated method stub
	 return a == b ;
		
	 
	}

}
