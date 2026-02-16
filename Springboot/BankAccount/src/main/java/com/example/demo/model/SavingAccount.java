package com.example.demo.model;

public class SavingAccount extends BankAccount{
	
	private Float minBalance;
	private Float savingLimit;
	
	public SavingAccount() {
		super();
	}

	public SavingAccount(Integer accno, String name, String branchName, Float balance, Float minBalance,
			Float savingLimit) {
		super(accno, name, branchName, balance);
		this.minBalance = minBalance;
		this.savingLimit = savingLimit;
	}

	public Float getMinBalance() {
		return minBalance;
	}

	public void setMinBalance(Float minBalance) {
		this.minBalance = minBalance;
	}

	public Float getSavingLimit() {
		return savingLimit;
	}

	public void setSavingLimit(Float savingLimit) {
		this.savingLimit = savingLimit;
	}

	@Override
	public String toString() {
		return "SavingAccount [minBalance=" + minBalance + ", savingLimit=" + savingLimit + ", toString()="
				+ super.toString() + "]";
	}
	
	
}
