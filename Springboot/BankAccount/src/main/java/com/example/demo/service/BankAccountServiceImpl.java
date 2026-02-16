package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.BankAccount;
import com.example.demo.model.BankAccount;
import com.example.demo.repository.BankAccountRepository;

@Service
public class BankAccountServiceImpl implements BankAccountService {
	@Autowired
	private BankAccountRepository bar;

	@Override
	public void add(BankAccount account) {
		bar.save(account);
	}

	@Override
	public List<BankAccount> display() {
		return bar.findAll();
	}

	@Override
	public BankAccount search(Integer accno) {
		if (bar.findById(accno).isPresent()) {
			BankAccount temp = bar.findById(accno).get();
			return temp;
		}
		return null;
	}

	@Override
	public BankAccount delete(Integer accno) {
		if (bar.findById(accno).isPresent()) {
			BankAccount temp = bar.findById(accno).get();
			bar.deleteById(accno);
			return temp;
		}
		return null;
	}

	@Override
	public void update(BankAccount account, Integer accno) {
		account.setAccno(accno);
		bar.save(account);
	}

	@Override
	public Integer withdraw(Float amt) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Integer deposit(Float amt) {
		// TODO Auto-generated method stub
		return null;
	}



	

}
