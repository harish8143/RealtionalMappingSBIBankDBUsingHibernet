package com.ManyToOne;

import org.hibernate.Session;

import com.BankDetails.AccountDeatils;
import com.NomineeDetails.NomineeDetails;
import com.SessionObject.SessionCreator;

public class RelationsManyToOne {
	public static void main (String[]args) {
		
		AccountDeatils account =new AccountDeatils();
		account.setAcountNumber(1002);
		account.setAccountName("John doe");
		account.setBalance(87909.9);
		account.setBranch("Hitech");
		account.setEmail("john@gmail.com");
		account.setPAN("ijhg6776hj");
		account.setPhone(6797668688l);
		
		
		NomineeDetails nominee =new NomineeDetails ();
		nominee.setNominee_Id(1);
		nominee.setNominee_Name("Hardik Pandya");
		nominee.setProof("Aadhar Card");
		nominee.setRelation("Vice Capatin");
		account.setNominee(nominee);
		nominee.getAccount().add(account);
		
		Session session =SessionCreator.getSession();
		System.out.println("Session Created Suvcessfull...");
		
		session.beginTransaction();
		
		session.persist(account);
//		session.persist(nominee);
		
		session.getTransaction().commit();
		session.close();
	}

}
