package bankaccount;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class TestAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Account> account = new ArrayList<Account>();
		Integer accno;
		Float amt;
		Scanner sc = new Scanner(System.in);
		while(true) {
	
					System.out.println("""
					1.Create
					2.Display
					3.Deposit
					4.withdraw
					5.update
					6.Delete
					7.exit
					Enter a choise:
					
					""");
			int op= sc.nextInt();
			System.out.println("""
					Select Account type
					1.Saving
					2.Current
				""");
			int temp = sc.nextInt();
			
			
			int ch = temp *10 + op;
			if(op == 7)
				System.exit(0);
			switch(ch) {
			case 11 :
				account.add(new SavingAccount());
				account.get(account.size()-1).create();
				break;
				
			case 12:
				System.out.println("Enter a account number:");
				accno = sc.nextInt();
				for (Account x: account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						x.display();
						break;
					}
				}
				break;
				
			case 13:
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						System.out.println("Enter amoumt");
						amt = sc.nextFloat();
						if(x.deposit(amt) == 1) 
							System.out.println("Invalid Amount");
						break;
					}
				}
				break;
				
			case 14:
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x: account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						System.out.println("Enter amount");
						amt = sc.nextFloat();
						int result = x.withdraw(amt);
						if(result == 1)
							System.out.println("Invalid amount");
						else if(result == 2)
							System.out.println("Amount is greater than Limit" + SavingAccount.limit);
						else if(result == 3)
						System.out.println("Minimum balance must be greater than" +SavingAccount.minBalance);
						break;
						
					}
				}
				break;
				
			case 15 :
				System.out.println("Enter Accoount number");
				accno = sc.nextInt();
				for(Account x : account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						x.update();
					}
					
				}
				break;
				
			case 16:
				System.out.println("Enter account number");
				accno = sc.nextInt();
				for(Account x: account) {
					if(x.getAccno().intValue() == accno.intValue()) {
						account.remove(x);
						break;
					}
				}
				break;
				
				
				
				case 21 :
					account.add(new CurrentAccount());
					account.get(account.size()-1).create();
					break;
					
				case 22:
					System.out.println("Enter a account number:");
					accno = sc.nextInt();
					for (Account x: account) {
						if(x.getAccno().intValue() == accno.intValue()) {
							x.display();
							break;
						}
					}
					break;
					
				case 23:
					System.out.println("Enter account number");
					accno = sc.nextInt();
					for(Account x : account) {
						if(x.getAccno().intValue() == accno.intValue()) {
							System.out.println("Enter Amount");
							amt = sc.nextFloat();
							if(x.deposit(amt) == 1) 
								System.out.println("Invalid Amount");
							break;
						}
					}
					break;
					
				case 24:
					System.out.println("Enter account number");
					accno = sc.nextInt();
					for(Account x: account) {
						if(x.getAccno().intValue() == accno.intValue()) {
							System.out.println("Enter amount");
							amt = sc.nextFloat();
							int result = x.withdraw(amt);
							if(result == 1)
								System.out.println("Invalid amount");
							else if(result == 2)
								System.out.println("Amount is greater than Limit" + CurrentAccount.limit);
							else if(result == 3)
							System.out.println("minimum balance must be" +CurrentAccount.minBalance);
							break;
							
						}
					}
					break;
					
				case 25 :
					System.out.println("Enter Acoount number");
					accno = sc.nextInt();
					for(Account x : account) {
						if(x.getAccno().intValue() == accno.intValue()) {
							x.update();
						}
						
					}
					break;
					
				case 26:
					System.out.println("Enter account number");
					accno = sc.nextInt();
					for(Account x: account) {
						if(x.getAccno().intValue() == accno.intValue()) {
							account.remove(x);
							break;
						}
					}
					break;
				
				default:
					System.out.println("INvalid choise");
					break;
				
				
				
		}
	   }

	}

  }

