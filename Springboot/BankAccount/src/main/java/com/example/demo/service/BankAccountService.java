package com.example.demo.service;

import java.util.List;

import com.example.demo.model.BankAccount;

public interface BankAccountService {
	
	void add(BankAccount account);
	
	List<BankAccount> display();
	
	BankAccount search(Integer accno);
	
	BankAccount delete(Integer accno);
	
    void update(BankAccount account,Integer accno);
    
    public Integer withdraw(Float amt);
    
    public Integer deposit(Float amt);

}
