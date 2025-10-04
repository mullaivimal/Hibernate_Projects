package com.exe.bank_management_system.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Customer {
	
	@Id
	private long customer_id;
	private String name;
	private long phone_no;
	
	@OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
	private Address address;
	
	@OneToMany
	private List<Loan> loans;
	
	@OneToMany
	private List<Account> accounts;
	
	public List<Account> getAccounts() {
		return accounts;
	}
	public List<Loan> getLoans() {
		return loans;
	}
	public void setLoans(List<Loan> loans) {
		this.loans = loans;
	}
	public void addLoan(Loan loan) {
		this.loans.add(loan);
	}
	public void AddAccount(Account account) {
		this.accounts.add(account);
	}
	public long getCustomer_id() {
		return customer_id;
	}
	public void setCustomer_id(long customer_id) {
		this.customer_id = customer_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhone_no() {
		return phone_no;
	}
	public void setPhone_no(long phone_no) {
		this.phone_no = phone_no;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public void setAccounts(List<Account> accounts) {
		this.accounts=accounts;
	}
	@Override
	public String toString() {
		return "Customer [customer_id=" + customer_id + ", name=" + name + ", phone_no=" + phone_no + ", address="
				+ address + "]";
	}
}
