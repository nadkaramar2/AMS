package ams.cms.api.model;

import java.io.Serializable;

public class AccountTranscationResponse implements Serializable 
{

	private static final long serialVersionUID = 1L;
	
	private String strAccountType;
	private String strClosingBalance;
	private Double strTransactionAmount;
	private String strTransactionDate;
	private String strTransactionID;
	private String strTransactionType;
	private String strTransactionMode;

	public String getStrAccountType() {
		return strAccountType;
	}

	public void setStrAccountType(String strAccountType) {
		this.strAccountType = strAccountType;
	}

	public String getStrClosingBalance() {
		return strClosingBalance;
	}

	public void setStrClosingBalance(String strClosingBalance) {
		this.strClosingBalance = strClosingBalance;
	}

	public Double getStrTransactionAmount() {
		return strTransactionAmount;
	}

	public void setStrTransactionAmount(Double strTransactionAmount) {
		this.strTransactionAmount = strTransactionAmount;
	}

	public String getStrTransactionID() {
		return strTransactionID;
	}

	public void setStrTransactionID(String strTransactionID) {
		this.strTransactionID = strTransactionID;
	}

	public String getStrTransactionType() {
		return strTransactionType;
	}

	public void setStrTransactionType(String strTransactionType) {
		this.strTransactionType = strTransactionType;
	}


	public String getStrTransactionMode() {
		return strTransactionMode;
	}

	public void setStrTransactionMode(String strTransactionMode) {
		this.strTransactionMode = strTransactionMode;
	}

	public String getStrTransactionDate() {
		return strTransactionDate;
	}

	public void setStrTransactionDate(String strTransactionDate) {
		this.strTransactionDate = strTransactionDate;
	}

}
