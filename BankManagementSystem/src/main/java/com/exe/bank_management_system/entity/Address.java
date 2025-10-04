package com.exe.bank_management_system.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Address {
	
	@Id
	private long door_no;
	private String city;
	private int pincode;
	
	public long getDoor_no() {
		return door_no;
	}
	public void setDoor_no(long door_no) {
		this.door_no = door_no;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "Address [door_no=" + door_no + ", city=" + city + ", pincode=" + pincode + "]";
	}
}
