package com.exe.bank_management_system.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Bank {
	
	@Id
	private long code;
	private String name;
	@OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
	private Address address;
	
	@OneToMany(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
	private List<Branch> branches = new ArrayList<Branch>();
	
	public long getCode() {
		return code;
	}
	public List<Branch> getBranches() {
		return branches;
	}
	public void addBranch(Branch branch) {
		this.branches.add(branch);
	}
	public void setBranches(List<Branch> branches) {
		this.branches = branches;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public void setCode(long code) {
		this.code = code;
	}
	@Override
	public String toString() {
		return "Bank [code=" + code + ", name=" + name + ", address=" + address + "]";
	}
}
