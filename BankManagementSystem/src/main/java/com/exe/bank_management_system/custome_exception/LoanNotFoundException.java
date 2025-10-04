package com.exe.bank_management_system.custome_exception;

public class LoanNotFoundException extends RuntimeException{

	public LoanNotFoundException(String message) {
		super(message);
	}
}
