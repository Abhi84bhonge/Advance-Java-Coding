package com.Onetoone;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Address {

	
	@Id
	private int addid;
	private int pincode;
	private String state;
	
	@ManyToOne
	@JoinColumn(name="person")
	private Person person;

	@Override
	public String toString() {
		return "Address [addid=" + addid + ", pincode=" + pincode + ", state=" + state + ", person=" + person + "]";
	}

	public Address() {
		super();
	}

	public Address(int addid, int pincode, String state, Person person) {
		super();
		this.addid = addid;
		this.pincode = pincode;
		this.state = state;
		this.person = person;
	}

	public int getAddid() {
		return addid;
	}

	public void setAddid(int addid) {
		this.addid = addid;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	
	
	
}
