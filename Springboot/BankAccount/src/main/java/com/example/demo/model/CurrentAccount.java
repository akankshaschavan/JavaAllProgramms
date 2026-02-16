package com.example.demo.model;

import jakarta.persistence.Entity;

public class CurrentAccount extends BankAccount {
	
	private String businessName;

	public CurrentAccount() {
		super();
	}

	

	public CurrentAccount(Integer accno, String name, String branchName, Float balance, String businessName) {
		super(accno, name, branchName, balance);
		this.businessName = businessName;
	}



	public String getBusinessName() {
		return businessName;
	}

	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}



	@Override
	public String toString() {
		return "CurrentAccount [businessName=" + businessName + ", toString()=" + super.toString() + "]";
	}
	
	
	

}
