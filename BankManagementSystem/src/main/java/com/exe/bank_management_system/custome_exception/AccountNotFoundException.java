package com.exe.bank_management_system.custome_exception;

public class AccountNotFoundException extends RuntimeException{

	public AccountNotFoundException(String message) {
		super(message);
	}
}
