
public class TestPriority {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t = new Thread(new Runnable() {
			public void run() {
				display(1000);
			}
		});
		Thread[] tarray = new Thread[10];
		for(int i=0 ;i <tarray.length ; i++) {
			tarray[i] = new Thread(t);
			tarray[i].setName("T"+(i+1));
		}
		tarray[7].setPriority(Thread.MAX_PRIORITY); // 8 task will open first by priority
		
		for(int i=0; i< tarray.length ; i++) {
			tarray[i].start();
		}
		for(int i=0 ; i < tarray.length ; i++) {
			try {
				tarray[i].join();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	public static void display(int n) {
		for(int i=1 ; i <= n ;i++) {
			System.out.println(Thread.currentThread().getName()+" : " +i);
		}
	}
	

}
