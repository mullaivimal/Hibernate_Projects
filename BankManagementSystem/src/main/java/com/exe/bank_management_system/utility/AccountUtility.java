package com.exe.bank_management_system.utility;

import java.util.Scanner;

import com.exe.bank_management_system.entity.Account;

public class AccountUtility {

	public static Account readAccountDetails(Scanner scanner) {
		System.out.print("Enter the Account No   : ");
		long acc_no = scanner.nextLong();
		System.out.print("Enter the Account Type : ");
		String type = scanner.next();
		System.out.print("Enter the Balance      : ");
		double balance = scanner.nextDouble();
		
		Account account = new Account(balance);
		account.setAccount_no(acc_no);
		account.setAccount_type(type);
		
		return account;
	}
}
