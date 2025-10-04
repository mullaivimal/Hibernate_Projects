package com.exe.bank_management_system.view;

import java.util.Scanner;

import com.exe.bank_management_system.custome_exception.AccountNotFoundException;
import com.exe.bank_management_system.custome_exception.BankNotFoundException;
import com.exe.bank_management_system.custome_exception.BranchNotFoundException;
import com.exe.bank_management_system.custome_exception.CustomerNotFoundException;
import com.exe.bank_management_system.custome_exception.LoanNotFoundException;
import com.exe.bank_management_system.dao.AccountDao;
import com.exe.bank_management_system.dao.BankDao;
import com.exe.bank_management_system.dao.BranchDao;
import com.exe.bank_management_system.dao.CustomerDao;
import com.exe.bank_management_system.dao.LoanDao;
import com.exe.bank_management_system.utility.AccountUtility;
import com.exe.bank_management_system.utility.BankUtility;
import com.exe.bank_management_system.utility.CustomerUtility;
import com.exe.bank_management_system.utility.LoanUtility;

public class Main {

	private static BankDao bankDao = new BankDao();
	private static BranchDao branchDao = new BranchDao();
	private static CustomerDao customerDao = new CustomerDao();
	private static AccountDao accountDao = new AccountDao();
	private static LoanDao loanDao = new LoanDao();
	private static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("------------BANK MANAGEMENT SYSTEM-------------");
		while(true){
			System.out.println("-----------Main Menu------------");
			System.out.println("1. Manage Banks");
			System.out.println("2. Manage Branches");
			System.out.println("3. Manage Customers");
			System.out.println("4. Manage Accounts");
			System.out.println("5. Manage Loans");
			System.out.println("6. Exit");
			System.out.print("Enter the Option : ");
			int option = scanner.nextInt();
			switch(option)
			{
			case 1: 
				boolean flag1 = true;
				while(flag1) {
					System.out.println("-----Bank Page-----");
					System.out.println("1. Create Bank");
					System.out.println("2. Read Bank");
					System.out.println("3. Update Bank");
					System.out.println("4. Delete Bank");
					System.out.println("5. Back to Main menu");
					System.out.print("Enter the Option : ");
					int bankOption = scanner.nextInt();
					switch(bankOption)
					{
					case 1: 
						bankDao.addBank(BankUtility.readBankDetails(scanner));
						break;
					case 2:
						System.out.print("Enter the Code : ");
						Long code1 = scanner.nextLong();
						try {
							System.out.println(bankDao.getBank(code1));
						} catch (BankNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 3: 
						System.out.print("Enter the Code : ");
						Long code2 = scanner.nextLong();
						try {
							System.out.println(bankDao.updateBankDetails(code2, scanner));
						} catch (BankNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 4:
						System.out.print("Enter the Code : ");
						Long code3 = scanner.nextLong();
						try {
							bankDao.deleteBank(code3);
						} catch (BankNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 5:
						flag1=false;
						break;
					}
				}
				break;
			case 2:
				boolean flag2 = true;
				while(flag2) {
					System.out.println("-----Branch page-----");
					System.out.println("1. Add Branch");
					System.out.println("2. View all branches");
					System.out.println("3. Update branch delails");
					System.out.println("4. Delete branch");
					System.out.println("5. Back to Main menu");
					System.out.print("Enter the Option : ");
					int branchOption = scanner.nextInt();
					switch(branchOption) {
					case 1: 
						System.out.print("Enter the Bank Code : ");
						long code1 = scanner.nextLong();
						try {
							branchDao.addBranch(code1, BankUtility.getBranch(scanner));
						} catch (BankNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 2:
						System.out.print("Enter the Bank Code : ");
						long code2 = scanner.nextLong();
						try {
							System.out.println(branchDao.getAllBranches(code2));
						} catch (BankNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 3:
						System.out.print("Enter the Bank Code : ");
						long code3 = scanner.nextLong();
						try {
							System.out.println(branchDao.updateBranchDetails(code3, scanner));
						} catch (BranchNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 4: 
						System.out.print("Enter the bank   ID : ");
						long code4 = scanner.nextLong();
						System.out.print("Enter the Branch ID : ");
						long code5 = scanner.nextInt();
						try {
							branchDao.deleteBranch(code4, code5);
						} catch (BranchNotFoundException | BankNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 5:
						flag2=false;
						break;
					}
				}
				break;
			case 3:
				boolean flag3 = true;
				while(flag3) {
					System.out.println("--------Manage Customer----------");
					System.out.println("1. Add Customer");
					System.out.println("2. View all customer");
					System.out.println("3. Update Customer");
					System.out.println("4. Delete Customer");
					System.out.println("5. Back to Main menu");
					System.out.print("Enter the Option : ");
					int customerOption = scanner.nextInt();
					switch(customerOption) {
					case 1:
						System.out.println(customerDao.addCustomer(CustomerUtility.readCustomerDetails(scanner)));
						break;
					case 2:
						System.out.println(customerDao.getAllCustomers());
						break;
					case 3:
						System.out.print("Enter the Customer ID : ");
						int id1 = scanner.nextInt();
						try {
							System.out.println(customerDao.updateCutomer(id1, scanner));
						} catch (CustomerNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 4:
						System.out.print("Enter the Customer ID : ");
						int id2 = scanner.nextInt();
						try {
							customerDao.deleteCustomer(id2);
						} catch (CustomerNotFoundException e) {
							System.out.println(e.getMessage());
						}
					case 5:
						flag3 = false;
						break;
					}
				}
				break;
			case 4:
				boolean flag4 = true;
				while(flag4) {
					System.out.println("------Manage Accounts------");
					System.out.println("1. Add Account");
					System.out.println("2. View all Account of a Customer");
					System.out.println("3. Update Account type");
					System.out.println("4. Deposite Amount");
					System.out.println("5. Withdraw Amount");
					System.out.println("6. Delete Account");
					System.out.println("7. Back to Main menu");
					System.out.print("Enter the Option : ");
					int accountOption = scanner.nextInt();
					switch(accountOption) {
					case 1: 
						System.out.print("Enter the Branch ID   : ");
						long branch_id = scanner.nextLong();
						System.out.print("Enter the Customer ID : ");
						long customer_id1 = scanner.nextLong();
						try {
							System.out.println(accountDao.addAccount(branch_id, customer_id1, AccountUtility.readAccountDetails(scanner)));
						} catch (BranchNotFoundException | CustomerNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 2:
						System.out.print("Enter the Customer ID : ");
						long customer_id2 = scanner.nextLong();
						try {
							System.out.println(accountDao.getAllAccounts(customer_id2));
						} catch (CustomerNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 3:
						System.out.print("Enter the Account Number : ");
						long account_no = scanner.nextLong();
						try {
							System.out.println(accountDao.updateAccount(account_no, scanner));
						} catch (AccountNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 4:
						System.out.print("Enter the Account Number : ");
						long account_no1 = scanner.nextLong();
						System.out.print("Enter the Amount : ");
						double amount1 = scanner.nextDouble();
						try {
							accountDao.deposite(account_no1, amount1);
						} catch (AccountNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 5:
						System.out.print("Enter the Account Number : ");
						long account_no2 = scanner.nextLong();
						System.out.print("Enter the Amount : ");
						double amount2 = scanner.nextDouble();
						try {
							accountDao.withdraw(account_no2, amount2);
						} catch (AccountNotFoundException e) {
							// TODO: handle exception
						}
						break;
					case 6:
						System.out.print("Enter the Branch ID   : ");
						long branch_id1 = scanner.nextLong();
						System.out.print("Enter the Customer ID : ");
						long customer_id3 = scanner.nextLong();
						System.out.print("Enter the Account Number : ");
						long account_no3 = scanner.nextLong();
						try {
							accountDao.deleteAccount(customer_id3, branch_id1, account_no3);
						} catch (BranchNotFoundException | CustomerNotFoundException | AccountNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 7:
						flag4 = false;
						break;
					}
				}
				break;
			case 5:
				boolean flag5 = true;
				while(flag5) {
					System.out.println("-----Manage Loans-----");
					System.out.println("1. Add Loan");
					System.out.println("2. View all Loans");
					System.out.println("3. Update Loan");
					System.out.println("4. Delete Loan");
					System.out.println("5. Back to Main menu");
					System.out.print("Enter the Option : ");
					int loanOption = scanner.nextInt();
					switch(loanOption) {
					case 1:
						System.out.print("Enter the Branch ID   : ");
						long branch_id1 = scanner.nextLong();
						System.out.print("Enter the Customer ID : ");
						long customer_id1 = scanner.nextLong();
						try {
							System.out.println(loanDao.addLoan(branch_id1, customer_id1, LoanUtility.readLoanDetails(scanner)));
						} catch (BranchNotFoundException | CustomerNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 2:
						System.out.print("Enter the Customer ID : ");
						long customer_id2 = scanner.nextLong();
						try {
							System.out.println(loanDao.getAllLoans(customer_id2));
						} catch (CustomerNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 3:
						System.out.print("Enter the Loan ID : ");
						long loan_id1 = scanner.nextLong();
						try {
							System.out.println(loanDao.updateLoan(loan_id1, scanner));
						} catch (LoanNotFoundException e) {
							System.out.println(e.getMessage());
						}
						break;
					case 4:
						System.out.print("Enter the Branch ID   : ");
						long branch_id2 = scanner.nextLong();
						System.out.print("Enter the Customer ID : ");
						long customer_id3 = scanner.nextLong();
						System.out.print("Enter the Loan ID : ");
						long loan_id2 = scanner.nextLong();
						try {
							loanDao.deleteLoan(branch_id2, customer_id3, loan_id2);
						} catch (BranchNotFoundException | CustomerNotFoundException | LoanNotFoundException e) {
							System.out.println();
						}
						break;
					case 5:
						flag5 = false;
						break;
					}
				}
				break;
			case 6:
				System.exit(0);
			}
		}
	}
}
