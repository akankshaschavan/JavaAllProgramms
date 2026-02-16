
public class TestTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        long startTime = System.currentTimeMillis();//measures current time
        Thread t1 = new Thread(new Runnable() {    //creates new thread
        	public void run() {
        		double add = addition(100);
        		System.out.println("Addition is : " + add);
        	}
        });
        Thread t2 = new Thread(new Runnable() { //Anonymous inner class
        	public void run() { //run contains code which thread executes
        		double mul = multiplication(100);
        		System.out.println("Multiplication is :" +mul);
        	}
        });
        t1.start();  //start new thread
        t2.start();
        try {
        	t1.join();   //main thread wait until t1 & t2 completes otherwise main print
        	            //time before thread finish
        	t2.join();
        }catch(InterruptedException e) {
        	e.printStackTrace();
        }
       
        System.out.println("End Time :"+(System.currentTimeMillis() - startTime));
	}
     private static double addition(int n) {
    	 double sum = 0;
    	 for(int i =0; i<=n ; i++) {
    		 sum = sum + i;
    		 try {
    			 Thread.sleep(1);            //pause thread for 1ms
    		 }catch(InterruptedException e) {
    			 e.printStackTrace();
    		 }
    	 }
    	 return sum;
     }
    private static double multiplication(int n) {
	   double mul = 1;
	   for(int i =1;i<=n;i++) {
		   mul = mul * i;
		   try {
			   Thread.sleep(1);
		   }catch(InterruptedException e) {
			   e.printStackTrace();
		   }
		   
	   }
	   return mul;
    }
	
}

