package com.BankDetails;

import java.util.ArrayList;
import java.util.List;

import com.NomineeDetails.NomineeDetails;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
public class AccountDeatils {
	
	@Id
	private int AcountNumber;
	private String AccountName;
	private String email;
	private String PAN;
	private String Branch;
	private long phone;
	private Double Balance;
	
//	@OneToMany(mappedBy ="account")
//	private List <NomineeDetails> nominee=new ArrayList<>();
	
	@ManyToOne
	private NomineeDetails nominee;
	
	public AccountDeatils () {
		
	}

	public AccountDeatils (int acountNumber, String accountName, String email, String pAN, String branch, long phone,
			Double balance) {
		
		this.AcountNumber = acountNumber;
		this.AccountName = accountName;
		this.email = email;
		this.PAN = pAN;
		this.Branch = branch;
		this.phone = phone;
		this.Balance = balance;
	}
    
	public int getAcountNumber() {
		return AcountNumber;
	}

	public void setAcountNumber(int acountNumber) {
		AcountNumber = acountNumber;
	}

	public String getAccountName() {
		return AccountName;
	}

	public void setAccountName(String accountName) {
		AccountName = accountName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPAN() {
		return PAN;
	}

	public void setPAN(String pAN) {
		PAN = pAN;
	}

	public String getBranch() {
		return Branch;
	}

	public void setBranch(String branch) {
		Branch = branch;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public Double getBalance() {
		return Balance;
	}

	public void setBalance(Double balance) {
		Balance = balance;
	}
	

	public NomineeDetails getNominee() {
		return nominee;
	}

	public void setNominee(NomineeDetails nominee) {
		this.nominee = nominee;
	}

	@Override
	public String toString() {
		return "AccountInfo [AcountNumber=" + AcountNumber + ", AccountName=" + AccountName + ", email=" + email
				+ ", PAN=" + PAN + ", Branch=" + Branch + ", phone=" + phone + ", Balance=" + Balance + "]";
	}
	
	
	

}
