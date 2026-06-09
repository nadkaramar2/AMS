package ams.cms.model;

public class TallyDetails 
{
	private String accountType;
	private String creditNoOfTxn;
	private String creditNoOfTxnAmt;
	private String debitNoOfTxn;
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	
	
	public String getCreditNoOfTxnAmt() {
		return creditNoOfTxnAmt;
	}
	public void setCreditNoOfTxnAmt(String creditNoOfTxnAmt) {
		this.creditNoOfTxnAmt = creditNoOfTxnAmt;
	}
	
	
	public String getCreditNoOfTxn() {
		return creditNoOfTxn;
	}
	public void setCreditNoOfTxn(String creditNoOfTxn) {
		this.creditNoOfTxn = creditNoOfTxn;
	}
	public String getDebitNoOfTxn() {
		return debitNoOfTxn;
	}
	public void setDebitNoOfTxn(String debitNoOfTxn) {
		this.debitNoOfTxn = debitNoOfTxn;
	}
	public String getDebitNoOfTxnAmt() {
		return debitNoOfTxnAmt;
	}
	public void setDebitNoOfTxnAmt(String debitNoOfTxnAmt) {
		this.debitNoOfTxnAmt = debitNoOfTxnAmt;
	}

	private String debitNoOfTxnAmt;
	
	
	
}
