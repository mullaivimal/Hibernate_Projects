package com.exe.bank_management_system.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;

import com.exe.bank_management_system.custome_exception.LoanNotFoundException;
import com.exe.bank_management_system.entity.Branch;
import com.exe.bank_management_system.entity.Customer;
import com.exe.bank_management_system.entity.Loan;
import com.exe.bank_management_system.utility.BankUtility;

public class LoanDao {

	private EntityManagerFactory factory = BankUtility.getEntityManagerFactory();
	private EntityManager manager = factory.createEntityManager();
	private EntityTransaction transaction = manager.getTransaction();
	
	private static BranchDao branchDao = new BranchDao();
	private static CustomerDao customerDao = new CustomerDao();
	
	public Loan addLoan(long branch_id, long customer_id, Loan loan) {
		
		Branch branch = branchDao.getBranch(branch_id);
		Customer customer = customerDao.getCustomer(customer_id);
		
		branch.addLoan(loan);
		customer.addLoan(loan);
		
		transaction.begin();
		manager.persist(loan);
		manager.merge(branch);
		manager.merge(customer);
		transaction.commit();
		System.out.println("Loan is Added...");
		return loan;
	}
	
	public List<Loan> getAllLoans(long customer_id){
		Customer customer = customerDao.getCustomer(customer_id);
		return customer.getLoans();
	}
	
	public Loan getLoan(long loan_id) {
		Loan loan = manager.find(Loan.class, loan_id);
		if(loan!=null)
			return loan;
		throw new LoanNotFoundException("Loan with id "+loan_id+" is not Present");
	}
	
	public Loan updateLoan(long loan_id, Scanner scanner) {
		Loan loan = getLoan(loan_id);
		System.out.print("Enter the Loan Amount : ");
		loan.setAmount(scanner.nextDouble());
		
		transaction.begin();
		manager.merge(loan);
		transaction.commit();
		System.out.println("Loan Amount is Updated...");
		return loan;
	}
	
	public void deleteLoan(long branch_id, long customer_id, long loan_id) {
		Branch branch = branchDao.getBranch(branch_id);
		Customer customer = customerDao.getCustomer(customer_id);
		Loan loan = getLoan(loan_id);
		
		List<Loan> loans1 = branch.getLoans();
		List<Loan> loans2 = customer.getLoans();
		
		loans1.remove(loan);
		loans2.remove(loan);
		
		transaction.begin();
		manager.merge(branch);
		manager.merge(customer);
		manager.remove(loan);
		transaction.commit();
		System.out.println("Loan is Removed...");
	}
}
