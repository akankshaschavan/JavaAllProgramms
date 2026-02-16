
public class TestMultithreadig {
	static double sum = 0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//synchronization :only one thread access resource at a time so data remains consistent
		//when multiple threads try to use same data
		Thread t1 = new Thread(new Runnable() {
			public void run() {
				display(10000);
			}
		});
		Thread t2 = new Thread(t1);
		Thread t3 = new Thread(t1);
		
		t1.start();
		t2.start();
		t3.start();
		try {
			t1.join();
			t2.join();
			t3.join();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	protected synchronized static void display(int n) {  //allows one thread to access diplay at a time
		for (int i=1; i<=n ; i++) {
			//System.out.println(Thread.currentThread().getName()+ " : "+i);
		//	try {
			//	Thread.sleep(1);
		//	}catch(InterruptedException e) {
		//		e.printStackTrace();
		//	}
			
			sum = sum + i;
			
		}
		System.out.println("Sum is :" +sum);
		sum = 0;
	}

}
