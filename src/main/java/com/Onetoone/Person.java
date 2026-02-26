package com.Onetoone;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Person {

    @Id
    private int id;
    private String name;
    private String city;

    @OneToOne
    @JoinColumn(name = "vid", unique = true)
    private Voterdetails voterdet;

    @OneToMany(mappedBy="person",cascade=CascadeType.ALL)
    private List<Address> address;

	public Person(int id, String name, String city, Voterdetails voterdet, List<Address> address) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.voterdet = voterdet;
		this.address = address;
	}

	public Person() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Voterdetails getVoterdet() {
		return voterdet;
	}

	public void setVoterdet(Voterdetails voterdet) {
		this.voterdet = voterdet;
	}

	public List<Address> getAddress() {
		return address;
	}

	public void setAddress(List<Address> address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", city=" + city + ", voterdet=" + voterdet + ", address="
				+ address + "]";
	}
   
    
    
}
