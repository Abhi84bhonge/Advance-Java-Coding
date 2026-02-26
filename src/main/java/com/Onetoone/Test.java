package com.Onetoone;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;

public class Test {

	
	public static void main(String[] args) {
		Session sn=Hibernate_Config.hibernate_configuration().openSession();
		
		Voterdetails vd=new Voterdetails();
		vd.setVid(100);
		vd.setVotercardnumber("73737esss");
//	
		Person p=new Person();
		p.setId(1);
		p.setName("abhijeet");
		p.setCity("shegaon");
		p.setVoterdet(vd);
		
		Address add=new Address();
		add.setAddid(1000);
		add.setPincode(42333);
		add.setState("Maharashtra");
	    add.setPerson(p);
		
		Address add1=new Address();
		add1.setAddid(1001);
		add1.setPincode(422789);
		add1.setState("Maharashtra");
		add1.setPerson(p);
		
		
		
		List<Address> lt=new ArrayList<>();
		lt.add(add);
		lt.add(add1);
		p.setAddress(lt);
		
		
		sn.save(vd);
		sn.save(p);
		
		
		
		
		sn.beginTransaction().commit();
		sn.close();
		System.err.println("data inserted successfully");
	}
}
