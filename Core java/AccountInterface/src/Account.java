
public abstract class Account implements AccountOperations {
	protected Integer accno;
	protected String name;
	protected String branchName;
	protected String mob;
	protected String email;
	protected Float balance;
	protected String address;
	public Account() {
		super();
	}
	public Account(Integer accno, String name, String branchName, String mob, String email, Float balance) {
		super();
		this.accno = accno;
		this.name = name;
		this.branchName = branchName;
		this.mob = mob;
		this.email = email;
		this.balance = balance;
		this.address = address;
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
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Float getBalance() {
		return balance;
	}
	public void setBalance(Float balance) {
		balance = balance;
	}
	@Override
	public String toString() {
		return "Account [accno=" + accno + ", name=" + name + ", branchName=" + branchName + ", mob=" + mob + ", email="
				+ email + ", balance=" + balance + ", address=" + address + "]";
	}
	
	
	
	
	

}
