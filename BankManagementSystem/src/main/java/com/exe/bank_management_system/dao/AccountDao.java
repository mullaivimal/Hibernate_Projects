package com.exe.bank_management_system.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;

import com.exe.bank_management_system.custome_exception.AccountNotFoundException;
import com.exe.bank_management_system.entity.Account;
import com.exe.bank_management_system.entity.Branch;
import com.exe.bank_management_system.entity.Customer;
import com.exe.bank_management_system.utility.BankUtility;

public class AccountDao {

	private EntityManagerFactory factory = BankUtility.getEntityManagerFactory();
	private EntityManager manager = factory.createEntityManager();
	private EntityTransaction transaction = manager.getTransaction();

	private static BranchDao branchDao = new BranchDao();
	private static CustomerDao customerDao = new CustomerDao();

	public Account addAccount(long branch_id, long customer_id, Account account) {
		Branch branch = branchDao.getBranch(branch_id);
		Customer customer = customerDao.getCustomer(customer_id);

		branch.addAccount(account);
		customer.AddAccount(account);

		transaction.begin();
		manager.persist(account);
		manager.merge(branch);
		manager.merge(customer);
		transaction.commit();

		System.out.println("Account is created...");
		return account;
	}

	public List<Account> getAllAccounts(long customer_id) {
		Customer customer = customerDao.getCustomer(customer_id);
		return customer.getAccounts();
	}

	public Account getAccount(long account_no) {
		Account account = manager.find(Account.class, account_no);
		if (account != null)
			return account;
		throw new AccountNotFoundException("Account with Number " + account_no + " is not Found");
	}

	public Account updateAccount(long account_no, Scanner scanner) {
		Account account = getAccount(account_no);
		System.out.print("Enter the Type : ");
		account.setAccount_type(scanner.next());

		transaction.begin();
		manager.merge(account);
		transaction.commit();
		System.out.println("Account type is Updated...");
		return account;
	}

	public void deposite(long account_no, double amount) {
		Account account = getAccount(account_no);
		account.deposite(amount);
		
		transaction.begin();
		manager.merge(account);
		transaction.commit();
		
		System.out.println("Amount credited...");
		System.out.println("Current Balance : "+account.checkBalance());
	}

	public void withdraw(long account_no, double amount) {
		Account account = getAccount(account_no);
		account.withdraw(amount);
		
		transaction.begin();
		manager.merge(account);
		transaction.commit();
		
		System.out.println("Amount debited...");
		System.out.println("Current Balance : "+account.checkBalance());
	}
	
	public void deleteAccount(long customer_id, long branch_id, long account_no) {
		Customer customer = customerDao.getCustomer(customer_id);
		Branch branch = branchDao.getBranch(branch_id);
		Account account = getAccount(account_no);
		
		List<Account> accounts1 = customer.getAccounts();
		accounts1.remove(account);
		
		List<Account> accounts2 = branch.getAccounts();
		accounts2.remove(account);
		
		customer.setAccounts(accounts1);
		branch.setAccounts(accounts2);
		transaction.begin();
		manager.remove(account);
		manager.merge(customer);
		manager.merge(branch);
		transaction.commit();
		System.out.println("Account is removed...");
	}
}
