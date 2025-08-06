package com.OneToMany;

import org.hibernate.Session;

import com.BankDetails.AccountDeatils;
import com.NomineeDetails.NomineeDetails;
import com.SessionObject.SessionCreator;

public class RelationsOneTonMany {
	public static void main (String[]args) {
		
		AccountDeatils account =new AccountDeatils();
		account.setAcountNumber(101);
		account.setAccountName("Tony Stark");
		account.setBalance(7867.9);
		account.setBranch("HitechCity");
		account.setEmail("tony@gmail.com");
		account.setPAN("hjg8789ij");
		account.setPhone(8986789878l);
		
		NomineeDetails nominee =new NomineeDetails();
		nominee.setNominee_Id(3);
		nominee.setNominee_Name("Ishanth Sharma ");
		nominee.setProof("Aadhar Card");
		nominee.setRelation("Brother");
//		nominee.setAccount(account);
//		account.getNominee().add(nominee);
		
		
		
		Session session =SessionCreator.getSession();
		System.out.println("Session Created Sucessfull...");
		session.beginTransaction();
		
//		session.persist(account);
		session.persist(nominee);
		
		session.getTransaction().commit();
		session.close();
	}

}
