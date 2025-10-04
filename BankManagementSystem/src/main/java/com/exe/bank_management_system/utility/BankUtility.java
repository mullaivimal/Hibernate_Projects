package com.exe.bank_management_system.utility;

import java.util.Scanner;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.exe.bank_management_system.entity.Address;
import com.exe.bank_management_system.entity.Bank;
import com.exe.bank_management_system.entity.Branch;

public class BankUtility {

	public static Bank readBankDetails(Scanner sc) {
		Bank bank = new Bank();
		System.out.print("Enter the Code : ");
		bank.setCode(sc.nextLong());
		System.out.print("Enter the Name : ");
		bank.setName(sc.next());
		Address address = getAddress(sc);
		bank.setAddress(address);
		return bank;
	}
	
	public static Address getAddress(Scanner sc) {
		Address address = new Address();
		System.out.print("Enter the door No : ");
		address.setDoor_no(sc.nextLong());
		System.out.print("Enter the city    : ");
		address.setCity(sc.next());
		System.out.print("Enter the Pincode : ");
		address.setPincode(sc.nextInt());
		return address;
	}
	
	public static EntityManagerFactory getEntityManagerFactory() {
		return Persistence.createEntityManagerFactory("vimal");
	}
	
	public static Branch getBranch(Scanner sc) {
		Branch branch = new Branch();
		System.out.print("Enter the Branch Id   : ");
		branch.setBranch_id(sc.nextLong());
		System.out.print("Enter the Branch Name : ");
		branch.setName(sc.next());
		Address address = getAddress(sc);
		branch.setAddress(address);
		return branch;
	}
}
