package ams.cms.model;

import java.util.List;

public class AccountTypeData 
{
	private List<TallyDetails> tallydetails;
	private String totalCreditNoOfTxn;
	private String totalCreditNoOfTxnAmt;
	private String totalDebitNoOfTxn;
	private String totalDebitNoOfTxnAmt;
	
	public String getTotalCreditNoOfTxnAmt() {
		return totalCreditNoOfTxnAmt;
	}
	public void setTotalCreditNoOfTxnAmt(String totalCreditNoOfTxnAmt) {
		this.totalCreditNoOfTxnAmt = totalCreditNoOfTxnAmt;
	}
	public String getTotalDebitNoOfTxnAmt() {
		return totalDebitNoOfTxnAmt;
	}
	public void setTotalDebitNoOfTxnAmt(String totalDebitNoOfTxnAmt) {
		this.totalDebitNoOfTxnAmt = totalDebitNoOfTxnAmt;
	}
	public List<TallyDetails> getTallydetails() {
		return tallydetails;
	}
	public void setTallydetails(List<TallyDetails> tallydetails) {
		this.tallydetails = tallydetails;
	}
	public String getTotalCreditNoOfTxn() {
		return totalCreditNoOfTxn;
	}
	public void setTotalCreditNoOfTxn(String totalCreditNoOfTxn) {
		this.totalCreditNoOfTxn = totalCreditNoOfTxn;
	}
	public String getTotalDebitNoOfTxn() {
		return totalDebitNoOfTxn;
	}
	public void setTotalDebitNoOfTxn(String totalDebitNoOfTxn) {
		this.totalDebitNoOfTxn = totalDebitNoOfTxn;
	}
	

	

}
