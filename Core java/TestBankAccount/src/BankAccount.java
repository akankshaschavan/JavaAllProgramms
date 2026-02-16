
public class BankAccount {
	private int accno;
	private String name;
	private String mob;
	private float balance;
	private String email;
	
	public BankAccount() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BankAccount(int accno, String name, String mob, float balance, String email) {
		super();
		this.accno = accno;
		this.name = name;
		this.mob = mob;
		this.balance = balance;
		this.email = email;
	}

	public int getAccno() {
		return accno;
	}

	public void setAccno(int accno) {
		this.accno = accno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}

	public float getBalance() {
		return balance;
	}

	public void setBalance(float balance) {
		this.balance = balance;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "BankAccount [accno=" + accno + ", name=" + name + ", mob=" + mob + ", balance=" + balance + ", email="
				+ email + "]";
	}
	
	
	

}
