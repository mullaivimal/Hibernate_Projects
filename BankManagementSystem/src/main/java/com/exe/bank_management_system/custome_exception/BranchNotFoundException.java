package com.exe.bank_management_system.custome_exception;

public class BranchNotFoundException extends RuntimeException{
	
	public BranchNotFoundException(String message) {
		super(message);
	}
}
