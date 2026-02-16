
public interface AccountOperations {


		public static final Float savingMinBalance = 5000f;
		public static final Float currentMinBalance = 10000f;
		
		public static final Float savingLimit = 50000f;
		public static final Float currentLimit = 50000f;
		
		public void create();
		public void display();
		public Integer withdraw(Float amt);
		public Integer deposit(Float amt);
		public void update();
		
		//Float calculateInterest();
		
		

	


}
