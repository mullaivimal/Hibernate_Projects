package com.exe.bank_management_system.entity;

import java.util.Objects;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Account {

	@Id
	private long account_no;
	private String account_type;
	private double balance;
	
	public Account() {
		
	}
	
	public Account(double initialAmount){
		this.balance=initialAmount;
	}
	
	public long getAccount_no() {
		return account_no;
	}
	public void setAccount_no(long account_no) {
		this.account_no = account_no;
	}
	public String getAccount_type() {
		return account_type;
	}
	public void setAccount_type(String account_type) {
		this.account_type = account_type;
	}
	public double checkBalance() {
		return balance;
	}
	public void deposite(double balance) {
		this.balance += balance;
	}
	public void withdraw(double balance) {
		this.balance-=balance;
	}

	@Override
	public boolean equals(Object obj) {
		Account passed = (Account)obj;
		return this.account_no == passed.account_no && this.account_type.equals(passed.account_type) && this.balance == passed.balance;
	}

	@Override
	public String toString() {
		return "Account [account_no=" + account_no + ", account_type=" + account_type + ", balance=" + balance + "]";
	}
}
