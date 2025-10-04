package com.exe.bank_management_system.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import com.exe.bank_management_system.custome_exception.CustomerNotFoundException;
import com.exe.bank_management_system.entity.Customer;
import com.exe.bank_management_system.utility.BankUtility;

public class CustomerDao {
	
	private EntityManagerFactory factory = BankUtility.getEntityManagerFactory();
	private EntityManager manager = factory.createEntityManager();
	private EntityTransaction transaction = manager.getTransaction();
	
	public Customer addCustomer(Customer customer) {
		transaction.begin();
		manager.persist(customer);
		transaction.commit();
		System.out.println("Customer is Saved...");
		return customer;
	}
	
	public List<Customer> getAllCustomers(){
		Query query =  manager.createQuery("select c from Customer c");
		return query.getResultList();
	}
	
	public Customer getCustomer(long id) {
		Customer customer = manager.find(Customer.class, id);
		if(customer!=null)
			return customer;
		throw new CustomerNotFoundException("Customer with "+id+" is not Found");
	}
	
	public Customer updateCutomer(long id, Scanner scanner) {
		
		Customer customer = getCustomer(id);
		System.out.print("Enter the name     : ");
		customer.setName(scanner.next());
		System.out.print("Enter the Phone No : ");
		customer.setPhone_no(scanner.nextLong());
		
		transaction.begin();
		manager.merge(customer);
		transaction.commit();
		System.out.println("Customer details are update...");
		return customer;
	}
	
	public void deleteCustomer(int id) {
		Customer customer = getCustomer(id);
		transaction.begin();
		manager.remove(customer);
		transaction.commit();
		System.out.println("Customer is Removed...");
	}
}
