package com.jsp.Bankwithmvc.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class bank {
	@Id
	private int id;
	
	private String bankName;
	
	private String branch;
	
	private String ifsc;
	
	private String accountHolderName;
	
	private long accountNumber;
	
	private double balance;

	public bank() {
		super();
	}

	public bank(int id, String bankName, String branch, String ifsc,
			String accountHolderName, long accountNumber, double balance) {
		super();
		this.id = id;
		this.bankName = bankName;
		this.branch = branch;
		this.ifsc = ifsc;
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getIfsc() {
		return ifsc;
	}

	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "Bank [id=" + id + ", bankName=" + bankName + ", branch=" + branch
				+ ", ifsc=" + ifsc + ", accountHolderName=" + accountHolderName
				+ ", accountNumber=" + accountNumber + ", balance=" + balance + "]";
	}

}
