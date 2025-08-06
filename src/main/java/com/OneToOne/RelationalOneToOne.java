package com.OneToOne;

import org.hibernate.Session;

import com.BankDetails.AccountDeatils;
import com.NomineeDetails.NomineeDetails;
import com.SessionObject.SessionCreator;

public class RelationalOneToOne {
	public static void main (String[]args) {
		
		AccountDeatils account =new AccountDeatils();
		account.setAcountNumber(101);
		account.setAccountName("Tony Stark");
		account.setBalance(6767.9);
		account.setBranch("Gachibowli");
		account.setEmail("tony@gmail.com");
		account.setPAN("hyg8789ij");
		account.setPhone(8976789878l);
		
		
		NomineeDetails nominee =new NomineeDetails();
		nominee.setNominee_Id(1);
		nominee.setNominee_Name("Rohith Sharma");
		nominee.setProof("Aadhar Card");
		nominee.setRelation("Captain");
//		nominee.setAccount(account);
		
		Session session =SessionCreator.getSession();
		System.out.println("Session Created Sucessfull...");
		
		session.beginTransaction();
		
		session.persist(account);
		session.persist(nominee);
		
		session.getTransaction().commit();
		session.close();
	}

}
