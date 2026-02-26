package com.Onetoone;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Hibernate_Config {

	
	
	public static SessionFactory hibernate_configuration() {
		Configuration cfg=new Configuration();
	    cfg.configure("hibernate.cfg.xml");
	    cfg.addAnnotatedClass(Person.class);
	    cfg.addAnnotatedClass(Voterdetails.class);
	    cfg.addAnnotatedClass(Address.class);
	    return cfg.buildSessionFactory();
	    
	                   
	
	
	}
}
