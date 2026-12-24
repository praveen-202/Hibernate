package com.pk.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {

	private Integer pinCode;
	private String city;
	private String state;
	
	public Address() {
		super();
	}

	public Address(Integer pinCode, String city, String state) {
		super();
		this.pinCode = pinCode;
		this.city = city;
		this.state = state;
	}

	public Integer getPinCode() {
		return pinCode;
	}

	public void setPinCode(Integer pinCode) {
		this.pinCode = pinCode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	@Override
	public String toString() {
		return "Address [pinCode=" + pinCode + ", city=" + city + ", state=" + state + "]";
	}
	
	
	
	
}
