package ams.cms.model;

import java.util.Date;

import javax.persistence.Transient;

public class SummaryModel 
{
	private String startDate;
	private String endDate;
	private String controlAccountBlance;
	private String poolAccountBlance;
	private AccountTypeData accountTypeWiseList;
	private AccountTypeData glAccountTypeWiseList;
	private String totalDebit;
	private String totalCredit;
	private String Status;
	
	
	
	public String getEndDate() {
		return endDate;
	}
	
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	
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
	
	public AccountTypeData getAccountTypeWiseList() {
		return accountTypeWiseList;
	}
	public void setAccountTypeWiseList(AccountTypeData accountTypeWiseList) {
		this.accountTypeWiseList = accountTypeWiseList;
	}
	public AccountTypeData getGlAccountTypeWiseList() {
		return glAccountTypeWiseList;
	}
	public void setGlAccountTypeWiseList(AccountTypeData glAccountTypeWiseList) {
		this.glAccountTypeWiseList = glAccountTypeWiseList;
	}
	public String getTotalDebit() {
		return totalDebit;
	}
	public void setTotalDebit(String totalDebit) {
		this.totalDebit = totalDebit;
	}
	public String getTotalCredit() {
		return totalCredit;
	}
	public void setTotalCredit(String totalCredit) {
		this.totalCredit = totalCredit;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	

}
