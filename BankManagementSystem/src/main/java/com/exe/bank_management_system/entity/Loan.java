package com.exe.bank_management_system.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Loan {
	
	@Id
	private long loan_id;
	private String loan_type;
	private double amount;
	
	public long getLoan_id() {
		return loan_id;
	}
	public void setLoan_id(long loan_id) {
		this.loan_id = loan_id;
	}
	public String getLoan_type() {
		return loan_type;
	}
	public void setLoan_type(String loan_type) {
		this.loan_type = loan_type;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "Loan [loan_id=" + loan_id + ", loan_type=" + loan_type + ", amount=" + amount + "]";
	}	
}
