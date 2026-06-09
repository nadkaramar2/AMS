package ams.cms.model;

import java.util.List;

public class TallyControlAccount 
{

	private List<PreviousStatus> previousStatus;
	
	private String date;
	private String time;
	private String controlAccountBlance;
	private String poolAccountBlance;
	private List<AccountTypeBalanceDetails> accountTypeBlance;
	private String accountTypeBlanceTotal;
	private List<AccountTypeBalanceDetails> glAccountTypeWiseBlance;
	private String glAccountTypeWiseBlanceTotal;
	public String getControlAccountBlance() {
		return controlAccountBlance;
	}
	public void setControlAccountBlance(String controlAccountBlance) {
		this.controlAccountBlance = controlAccountBlance;
	}
	public String getPoolAccountBlance() {
		return poolAccountBlance;
	}
	public void setPoolAccountBlance(String poolAccountBlance) {
		this.poolAccountBlance = poolAccountBlance;
	}
	public List<AccountTypeBalanceDetails> getAccountTypeBlance() {
		return accountTypeBlance;
	}
	public void setAccountTypeBlance(List<AccountTypeBalanceDetails> accountTypeBlance) {
		this.accountTypeBlance = accountTypeBlance;
	}
	public String getAccountTypeBlanceTotal() {
		return accountTypeBlanceTotal;
	}
	public void setAccountTypeBlanceTotal(String accountTypeBlanceTotal) {
		this.accountTypeBlanceTotal = accountTypeBlanceTotal;
	}
	public List<AccountTypeBalanceDetails> getGlAccountTypeWiseBlance() {
		return glAccountTypeWiseBlance;
	}
	public void setGlAccountTypeWiseBlance(List<AccountTypeBalanceDetails> glAccountTypeWiseBlance) {
		this.glAccountTypeWiseBlance = glAccountTypeWiseBlance;
	}
	public String getGlAccountTypeWiseBlanceTotal() {
		return glAccountTypeWiseBlanceTotal;
	}
	public void setGlAccountTypeWiseBlanceTotal(String glAccountTypeWiseBlanceTotal) {
		this.glAccountTypeWiseBlanceTotal = glAccountTypeWiseBlanceTotal;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	
	public List<PreviousStatus> getPreviousStatus() {
		return previousStatus;
	}
	public void setPreviousStatus(List<PreviousStatus> previousStatus) {
		this.previousStatus = previousStatus;
	}
	
	
	

	
	
}
