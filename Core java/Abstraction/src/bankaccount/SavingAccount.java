package bankaccount;
import java.util.Scanner;

public class SavingAccount extends Account {
	public static final Float minBalance = 5000f;
	public static final Float limit = 50000f;

	@Override
	public void create() {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter saving Account details");
		System.out.println("Enter Account number");
		super.accno = sc.nextInt();
		System.out.println("Enter name");
		super.name = sc.next();
		System.out.println("Enter branch Name");
		super.branchName = sc.next();
		//System.out.println("Enter balance");
		//super.balance = sc.nextFloat();
		System.out.println("Enter Mob no");
		super.mob = sc.next();
		System.out.println("Enter Email Id");
		super.email = sc.next();
        System.out.println("Enter address");
        super.address = sc.next();
		
		while(true) {
			System.out.println("Enter balance");
			super.balance = sc.nextFloat();
			if(super.balance >= minBalance)
				break;
			System.out.println("min balance is :" +minBalance);
			
		}
	}

	@Override
	public void display() {
		//  TODO Auto-generated method stub
		System.out.println("Account number :" + super.accno);
		System.out.println("Name is :" + super.name);
		System.out.println("Branch name is :" + super.branchName);
		System.out.println("Balance is :" + super.balance);
		System.out.println("Mob  is :" + super.mob);
		System.out.println("Email is :" + super.email);
		System.out.println("Address is :" + super.address);

	}

	@Override
	public Integer deposit(Float amt) {
		// TODO Auto-generated method stub
		if (amt <= 0) {
			return 1;
		}
		super.balance = super.balance + amt;
		return 0;
	}

	@Override
	public Integer withdraw(Float amt) {
		// TODO Auto-generated method stub
		if (amt <= 0) 
			return 1;
		
		if (amt > limit) 
			return 2;
		
		if(super.balance-amt< minBalance)
			return 3;
		super.balance = super.balance - amt;
		return 0;
	
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name");
		super.name = sc.next();
		System.out.println("Enter Mob no");
		super.mob = sc.next();
		System.out.println("Enter Email Id");
		super.email = sc.next();
		System.out.println("Enter address");
        super.address = sc.next();
	}

}
