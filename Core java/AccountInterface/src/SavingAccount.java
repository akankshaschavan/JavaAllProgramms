import java.util.Scanner;
public class SavingAccount extends Account {

	@Override
	public void create() {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Bank Account details");
		System.out.println("Enter accno:");
		super.accno = sc.nextInt();
		System.out.println("Enter Name:");
		super.name = sc.next();
		System.out.println("Enter branch name:");
		super.branchName = sc.next();
		System.out.println("Enter mob no:");
		super.mob = sc.next();
		System.out.println("Enter Email");
		super.email = sc.next();
		System.out.println("Enter address");
		super.address = sc.next();
		
		while(true) {
			System.out.println("Enter balance");
			super.balance = sc.nextFloat();
			if(super.balance >= AccountOperations.savingMinBalance) 
				break;
				System.out.println("Min Balance is :" + AccountOperations.savingMinBalance);
				
			
		}
		
		

	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
	System.out.println("Account number is : " +super.accno);
	System.out.println("Name is" +super.name);
	System.out.println("Branch Name is :" +super.branchName);
	System.out.println("Mob is :" +super.mob);
	System.out.println("Email is :" +super.email);
	System.out.println("Address is" +super.address);
	System.out.println("Balance is :"+super.balance);
	
	

	}

	@Override
	public Integer withdraw(Float amt) {
		// TODO Auto-generated method stub
		if(amt <= 0)
			return 1;
		if(amt >= AccountOperations.savingLimit )
			return 2;
		if(super.balance - amt < AccountOperations.savingMinBalance )
			return 3;
		super.balance = super.balance - amt;
		return 0;
	}

	@Override
	public Integer deposit(Float amt) {
		// TODO Auto-generated method stub
		if(amt <= 0)
			return 1;
		super.balance = super.balance + amt;
		return 0;
	
	}
	@Override
	public void update() {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name:");
        super.name = sc.next();
		System.out.println("Enter mob no:");
		super.mob = sc.next();
		System.out.println("Enter Email");
		super.email = sc.next();
		System.out.println("Enter address");
		super.address = sc.next();
		
		

	}

//	@Override
//	public Float calculateInterest() {
//		// TODO Auto-generated method stub
//		Float intrestRate = 0.0f;
//		Float intrest = balance * intrestRate;
//		return intrest;
//	}

}
