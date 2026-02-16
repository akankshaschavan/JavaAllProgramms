import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class TestAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Account> account = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		Integer accno;
		Float amt;
		while(true) {
			System.out.println("""
					1.Add
					2.Display
					3.WithDraw
					4.Deposit
					5.update
					6.Delete
					7.Calculate Intrest
					8.Exit
					
					""");
			int ch = sc.nextInt();
			System.out.println("""
					SELECT ACCOUNT TYPE
					1.Saving
					2.Current
					
					""");
			int temp = sc.nextInt();
			
			int op = temp * 10 + ch ;
			if (ch == 7)
				System.exit(0);
			switch(op){
			
			case 11: 
				account.add(new SavingAccount());
				account.get(account.size()-1).create();
				break;
				
			case 12 :
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue()== accno.intValue());
					x.display();
					break;
				}
				break;
				
			case 13 :
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						System.out.println("Enter amount");
						amt = sc.nextFloat();
						int result = x.withdraw(amt);
						if(result == 1) 
							System.out.println("INVALID AMT !!");
						else if(result == 2)
							System.out.println("Amount is grater than limit" + AccountOperations.savingLimit);
						else if(result == 3)
							System.out.println("Min balance is : "+ AccountOperations.savingMinBalance);
						break;
					}
				}
				break;
				
			case 14 :
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						System.out.println("Enter amount");
						amt = sc.nextFloat();
						if(x.deposit(amt) == 1)
							System.out.println("INVALID AMT !!");
						
					}
						
				}
				break;
				
			case 15:
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x: account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						x.update();
					}
				}
				break;
				
			case 16:
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						account.remove(x);
						break;
					}
				}
				break;
				
//			case 17:
//				System.out.println("Enter Account number");
//				accno = sc.nextInt();
//				boolean flag = true;
//				for(Account x : account) {
//					if(x.getAccno().intValue()== accno.intValue()) {
//						flag = false;
//						System.out.println("Intrest Rate : " + x.calculateInterest());
//						break;
//					}
//				}
//				if(!flag)
//					System.out.println("Account not found");
//				break;
				
			case 21 :
				account.add(new CurrentAccount());
				account.get(account.size()-1).create();
				break;
				
			case 22:
				System.out.println("Enter account number:");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue()== accno.intValue()) {
						x.display();
						break;
					}
				}
				break;
				
			case 23:
				System.out.println("Enter Account number");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue()== accno.intValue()) {
						System.out.println("Enter amount");
						amt = sc.nextFloat();
						int res = x.withdraw(amt);
						if(res == 1)
							System.out.println("INVALID AMT !!");
						else if(res == 2)
							System.out.println("AMT is greater than limit" +AccountOperations.currentLimit);
						else if(res == 3)
							System.out.println("Balance must be Greater than Min Balance" +AccountOperations.currentMinBalance);
						break;
					}
				}
				break;
				
			case 24 :
				System.out.println("Enter Account number");
				accno = sc.nextInt();
				for(Account x :account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						System.out.println("Enter Amount");
						amt = sc.nextFloat();
						if(x.deposit(amt) == 1) 
							System.out.println("INVALID AMT !!");
						break;
						
					}
				}
				break;
				
			case 25 :
				System.out.println("Enter Account number");
				accno= sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue()== accno.intValue()) {
						x.update();
						
					}
				}
				break;
				
			case 26 :
				System.out.println("Enter Account number");
				accno= sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						account.remove(x);
						break;
					}
				}
				
				break;
			
			
				default:
				System.out.println("INVALID CHOISE !!");
				break;
				
				
			     }
			   }
			}

		

	}


