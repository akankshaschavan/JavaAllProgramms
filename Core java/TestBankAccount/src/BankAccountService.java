import java.util.List;
import java.util.Scanner;

public class BankAccountService {

	public  BankAccount add(){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Bank accoount details");
		System.out.println("Account no :");
		int accno = sc.nextInt();
		System.out.println("Name : ");
		String name = sc.next();
		System.out.println("Mobile number: ");
		String mob = sc.next();
		System.out.println("Balance :");
		float balance = sc.nextFloat();
		System.out.println("Email : ");
		String email = sc.next();
		
		return new BankAccount(accno,name,mob,balance,email);
		
	}
		
	
	public static void display(List<BankAccount> bank) {
		for(BankAccount x : bank) {
			System.out.println(x);
		}
	}
	public static int search(List<BankAccount> bank,int accno) {
		for(int i=0; i<bank.size(); i++) {
			if(bank.get(i).getAccno()== accno)
				return i;
		}
		return -1;
		
	}
	public static boolean withdraw(List<BankAccount> bank,int accno,float amt) {
		int loc = search(bank,accno);
			if(loc == -1)
				return false;
			bank.get(loc).setBalance(bank.get(loc).getBalance() - amt);
			return true;
		
	}
	public static boolean deposit(List<BankAccount> bank,int accno,float amt) {
		int loc = search(bank,accno);
		if(loc == -1)
			return false;
		bank.get(loc).setBalance(bank.get(loc).getBalance() + amt);
		return true;
	}
	
	public int checkBalance(List<BankAccount> bank,int accno) {
		return search(bank,accno);
	}
}

