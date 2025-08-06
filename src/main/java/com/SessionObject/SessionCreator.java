package com.SessionObject;

import org.hibernate.Session;

import org.hibernate.cfg.Configuration;

import com.BankDetails.AccountDeatils;
import com.NomineeDetails.NomineeDetails;




public class SessionCreator {
	public static Session session=null;
       public static Session getSession() {
		if(session==null) {
			Configuration config =new Configuration();
			config.configure();
			System.out.println("Configuration Sucessfull...");
			
			config.addAnnotatedClass(AccountDeatils.class);
			config.addAnnotatedClass(NomineeDetails.class);
			
			 session =config.buildSessionFactory().openSession();
		}
		return session;
		
    	   
       }
		
	
}
