import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class TestBankAccount {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int accno,loc;
		float amt;
		boolean flag;
		BankAccountService bas = new BankAccountService();
		List<BankAccount> bank= new ArrayList<BankAccount>();
		//ArrayList<BankAccount> = new ArrayList<BankAccount>();
		//var bank = new ArrayList<BankAccount>();
		
		while(true) {
		     System.out.println("""
		     		1.Add
		     		2.Display
		     		3.search
		     		4.Withdraw
		     		5.Deposit
		     		6.CheckBalance
		     		7.Exit
		     		Enter a choise :
		     		""");
		    		int ch = sc.nextInt();
		    		switch(ch) {
		    		case 1:
		    			bank.add(bas.add());
		    			break;
		    			
		    		case 2:
		    			BankAccountService.display(bank);
		    			break;
		    		case 3:
		    			System.out.println("Enter a Account number");
		    			accno = sc.nextInt();
		    			loc = BankAccountService.search(bank, accno);
		    			if(loc == -1)
		    				System.out.println("Not Found !!");
		    			else
		    				System.out.println(bank.get(loc));
		    			break;
		    			
		    		case 4:
		    			System.out.println("Enter a Account number");
		    			accno = sc.nextInt();
		    			System.out.println("Enter a amount");
		    			amt = sc.nextFloat()	;
		    			flag = BankAccountService.withdraw(bank,accno,amt);
		    			if(flag == false)
		    				System.out.println("Not found !!");
		    			break;
		    			
		    		case 5:
		    			System.out.println("Enter a Account number");
		    			accno = sc.nextInt();
		    			System.out.println("Enter a amount");
		    			amt = sc.nextFloat()	;
		    			flag = BankAccountService.deposit(bank,accno,amt);
		    			if(flag == false)
		    				System.out.println("Not found");
		    			break;
		    			
		    		case 6:
		    			System.out.println("Enter a Account number");
		    			accno = sc.nextInt();
		    			
		    			loc = bas.checkBalance(bank, accno);
		    			if(loc == -1)
		    				System.out.println("NOT FOUND !!");
		    			else
		    				System.out.println(bank.get(loc));
		    			break;
		    			
		    		case 7:
		    			System.exit(0);
		    			
		    		default:
		    			System.out.println("Invalid choise");
		    			break;
		    		}
		    		

			
		}
		
		

	}

}
