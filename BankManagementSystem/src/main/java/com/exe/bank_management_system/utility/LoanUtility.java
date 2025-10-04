package com.exe.bank_management_system.utility;

import java.util.Scanner;

import com.exe.bank_management_system.entity.Loan;

public class LoanUtility {

	public static Loan readLoanDetails(Scanner scanner) {
		Loan loan = new Loan();
		System.out.print("Enter the Loan ID   : ");
		loan.setLoan_id(scanner.nextLong());
		System.out.print("Enter the Loan Type : ");
		loan.setLoan_type(scanner.next());
		System.out.print("Enter the Amount    : ");
		loan.setAmount(scanner.nextDouble());
		
		return loan;
	}
}
