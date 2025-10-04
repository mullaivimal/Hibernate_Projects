package com.exe.bank_management_system.utility;

import java.util.Scanner;

import com.exe.bank_management_system.entity.Address;
import com.exe.bank_management_system.entity.Customer;

public class CustomerUtility {
	
	public static Customer readCustomerDetails(Scanner scanner) {
		Customer customer = new Customer();
		System.out.print("Enter the Customer ID   : ");
		customer.setCustomer_id(scanner.nextLong());
		System.out.print("Enter the Customer Name : ");
		customer.setName(scanner.next());
		System.out.print("Enter the Customer Phone: ");
		customer.setPhone_no(scanner.nextLong());
		
		Address address = BankUtility.getAddress(scanner);
		
		customer.setAddress(address);
		
		return customer;
	}

}
