package polymorphism;

public class Addition {
	public int add(int...a) {    		//varivle Argument
		System.out.println("int");
		int sum =0;
		for(int x:a) {
			sum = sum+x;
		}
		return sum;
	}
	public float add(float...a) {
		System.out.println("float");
		float sum =0;
		for(float x: a) {
			sum = sum+x;
		}
		return sum;
	}
	public double add(double...a) {
		System.out.println("double");
		double sum =0;
		for(double x:a) {
			sum=sum+x;
		}
		return sum;
	}
	public long add(long...a) {
		System.out.println("long");
		long sum =0;
		for(long x: a) {
			sum= sum+x;
		}
	return sum;
	}
	
	/*public  float add( float a,float b) {
		System.out.println("float");
		return a+b;
	}
	public  float add( float a,float b,float c) {
		System.out.println("float");
		return a+b+c;
	}
	public float  add( float a,float b,float c,float d) {
		System.out.println("float");
		return a+b+c+d;
	}
	public float add(float a,float b,float c,float d, float e) {
		System.out.println("float");
		return a+b+c+d+e;
	}
	public double add(double a,double b) {
		System.out.println("double");
		return a+b;
	}
	public long add(long a,long b) {
		System.out.println("long");
		return a+b; 
		}*/
	
}
	