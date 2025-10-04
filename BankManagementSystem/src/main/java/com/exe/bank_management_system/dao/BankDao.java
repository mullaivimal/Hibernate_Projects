package com.exe.bank_management_system.dao;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;

import com.exe.bank_management_system.custome_exception.BankNotFoundException;
import com.exe.bank_management_system.entity.Bank;
import com.exe.bank_management_system.entity.Branch;
import com.exe.bank_management_system.utility.BankUtility;

public class BankDao {
	
	private EntityManagerFactory factory = BankUtility.getEntityManagerFactory();
	private EntityManager manager = factory.createEntityManager();
	private EntityTransaction transaction = manager.getTransaction();
	
	public void addBank(Bank bank) {
		transaction.begin();
		manager.persist(bank);
		transaction.commit();
		System.out.println("Bank details Added...");
	}
	
	public Bank getBank(long code) {
		Bank bank = manager.find(Bank.class, code);
		if(bank!=null)
			return bank;
		throw new BankNotFoundException("Bank with "+code+" not exist");
	}
	
	public Bank updateBankDetails(long code, Scanner scanner) {
		
		Bank bank = getBank(code);
		System.out.print("Enter the Name : ");
		bank.setName(scanner.next());
		
		transaction.begin();
		manager.merge(bank);
		transaction.commit();
		System.out.println("Bank details Updated...");
		return bank;
	}
	
	public void deleteBank(long code) {
		Bank bank = getBank(code);
		
		transaction.begin();
		manager.remove(bank);
		transaction.commit();
		System.out.println("Bank is Deleted...");
	}
}
