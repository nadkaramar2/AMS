package ams.cms.api.response;

import java.io.Serializable;
import java.util.Date;


public class PreviousTierLimitResponse implements Serializable 
{

	private static final long serialVersionUID = 1L;

	
	private Double AssignedDailyLimit;
	private Double AssignedCumulativeBalance;
	private String strTierType;
	private Date created_date;
	
	
	public Double getAssignedDailyLimit() {
		return AssignedDailyLimit;
	}
	public void setAssignedDailyLimit(Double assignedDailyLimit) {
		AssignedDailyLimit = assignedDailyLimit;
	}
	public Double getAssignedCumulativeBalance() {
		return AssignedCumulativeBalance;
	}
	public void setAssignedCumulativeBalance(Double assignedCumulativeBalance) {
		AssignedCumulativeBalance = assignedCumulativeBalance;
	}
	public String getStrTierType() {
		return strTierType;
	}
	public void setStrTierType(String strTierType) {
		this.strTierType = strTierType;
	}
	public Date getCreated_date() {
		return created_date;
	}
	public void setCreated_date(Date created_date) {
		this.created_date = created_date;
	}
	
	
	
}
