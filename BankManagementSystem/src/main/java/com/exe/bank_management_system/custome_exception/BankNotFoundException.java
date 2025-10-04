package com.exe.bank_management_system.custome_exception;

public class BankNotFoundException extends RuntimeException{

	public BankNotFoundException(String message) {
		super(message);
	}
}
