package com.exe.bank_management_system.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;

import com.exe.bank_management_system.custome_exception.BranchNotFoundException;
import com.exe.bank_management_system.entity.Bank;
import com.exe.bank_management_system.entity.Branch;
import com.exe.bank_management_system.utility.BankUtility;

public class BranchDao {

	private EntityManagerFactory factory = BankUtility.getEntityManagerFactory();
	private EntityManager manager = factory.createEntityManager();
	private EntityTransaction transaction = manager.getTransaction();
	private BankDao bankDao = new BankDao();

	public void addBranch(long code, Branch branch) {
		Bank bank = bankDao.getBank(code);
		bank.addBranch(branch);
		
		transaction.begin();
		manager.persist(branch);
		manager.merge(bank);
		transaction.commit();
		System.out.println("Branch is Added...");
	}

	public List<Branch> getAllBranches(long code) {
		Bank bank = bankDao.getBank(code);
		return bank.getBranches();
	}
	
	public Branch getBranch(long id) {
		Branch branch = manager.find(Branch.class, id);
		if(branch!=null)
			return branch;
		throw new BranchNotFoundException("Branch with id "+id+" is Not present");
	}

	public Branch updateBranchDetails(long branch_id, Scanner scanner) {
		
		Branch branch = manager.find(Branch.class, branch_id);
		System.out.print("Enter the Name : ");
		branch.setName(scanner.next());
		
		transaction.begin();
		manager.merge(branch);
		transaction.commit();
		System.out.println("Branch details are Updated...");
		return branch;
	}
	
	public void deleteBranch(long code, long branch_id) {
		Bank bank = manager.find(Bank.class, code);
		Branch branch = manager.find(Branch.class, branch_id);
		List<Branch> branches = bank.getBranches();
		branches.remove(branch);
		bank.setBranches(branches);
		
		transaction.begin();
		manager.merge(bank);
		manager.remove(branch);
		transaction.commit();
		System.out.println("Branch is Deleted...");
	}
}
