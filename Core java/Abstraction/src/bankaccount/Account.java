package bankaccount;

public abstract class Account {
	
	protected Integer accno;
	protected String name;
	protected String branchName;
	protected Float balance;
	protected String mob;
	protected String address;
	protected String email;
	
	public Account() {
		super();
	}

	public Account(Integer accno, String name, String branchName, Float balance, String mob, String address,
			String email) {
		super();
		this.accno = accno;
		this.name = name;
		this.branchName = branchName;
		this.balance = balance;
		this.mob = mob;
		this.address = address;
		this.email = email;
	}

	public Integer getAccno() {
		return accno;
	}

	public void setAccno(Integer accno) {
		this.accno = accno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public Float getBalance() {
		return balance;
	}

	public void setBalance(Float balance) {
		this.balance = balance;
	}

	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public abstract void create();
	public abstract void display();
	public abstract Integer deposit(Float amt);
	public abstract Integer withdraw(Float amt);
	public abstract void update();
	
	
	

}
