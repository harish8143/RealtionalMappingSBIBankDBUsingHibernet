package com.NomineeDetails;

import java.util.ArrayList;
import java.util.List;

import com.BankDetails.AccountDeatils;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;



@Entity
public class NomineeDetails {
	
    @Id
	private int nominee_Id;
	private String nominee_Name;
	private String relation;
	private String proof;
//	@OneToOne
//	private AccountDeatils account;
	
//	@ManyToOne
//	private AccountDeatils account;
	
	@OneToMany(mappedBy ="nominee")
	private List<AccountDeatils>account=new ArrayList<>();
	
	public NomineeDetails() {
		
	}
	
	public NomineeDetails(int nominee_Id, String nominee_Name, String relation, String proof) {
		
		this.nominee_Id = nominee_Id;
		this.nominee_Name = nominee_Name;
		this.relation = relation;
		this.proof = proof;
	}


	public int getNominee_Id() {
		return nominee_Id;
	}

	public void setNominee_Id(int nominee_Id) {
		this.nominee_Id = nominee_Id;
	}

	public String getNominee_Name() {
		return nominee_Name;
	}

	public void setNominee_Name(String nominee_Name) {
		this.nominee_Name = nominee_Name;
	}

	public String getRelation() {
		return relation;
	}

	public void setRelation(String relation) {
		this.relation = relation;
	}

	public String getProof() {
		return proof;
	}

	public void setProof(String proof) {
		this.proof = proof;
	}
	

	

	public List<AccountDeatils> getAccount() {
		return account;
	}

	public void setAccount(List<AccountDeatils> account) {
		this.account = account;
	}

	@Override
	public String toString() {
		return "Nominee [nominee_Id=" + nominee_Id + ", nominee_Name=" + nominee_Name + ", relation=" + relation
				+ ", proof=" + proof + "]";
	}
	

}
