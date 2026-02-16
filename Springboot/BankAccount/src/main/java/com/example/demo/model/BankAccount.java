package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BankAccount {
	@Id
	private Integer accno;
	private String name;
	private String branchName;
	private Float balance;
	public BankAccount() {
		super();
	}
	public BankAccount(Integer accno, String name, String branchName, Float balance) {
		super();
		this.accno = accno;
		this.name = name;
		this.branchName = branchName;
		this.balance = balance;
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
	@Override
	public String toString() {
		return "BankAccount [accno=" + accno + ", name=" + name + ", branchName=" + branchName + ", balance=" + balance
				+ "]";
	}
	
	

}
