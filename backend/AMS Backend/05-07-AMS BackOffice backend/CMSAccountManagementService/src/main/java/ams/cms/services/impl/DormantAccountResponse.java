package ams.cms.services.impl;

import javax.persistence.Transient;

public class DormantAccountResponse {
	
	private String accountNumber;
	private String accountOpenedDate;
	private String accountDormantDate;
	private String custId;
	private String accountType;
	private String closingBalance;
	private String accountHolderName;
	
	@Transient
	private double strTotalCount;
	
	
	public double getStrTotalCount() {
		return strTotalCount;
	}
	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getAccountOpenedDate() {
		return accountOpenedDate;
	}
	public void setAccountOpenedDate(String accountOpenedDate) {
		this.accountOpenedDate = accountOpenedDate;
	}
	public String getAccountDormantDate() {
		return accountDormantDate;
	}
	public void setAccountDormantDate(String accountDormantDate) {
		this.accountDormantDate = accountDormantDate;
	}
	public String getCustId() {
		return custId;
	}
	public void setCustId(String custId) {
		this.custId = custId;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public String getClosingBalance() {
		return closingBalance;
	}
	public void setClosingBalance(String closingBalance) {
		this.closingBalance = closingBalance;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	
	

}
