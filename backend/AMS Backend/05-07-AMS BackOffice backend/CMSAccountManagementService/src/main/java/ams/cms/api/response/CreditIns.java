package ams.cms.api.response;

import java.io.Serializable;
import java.math.BigDecimal;

public class CreditIns implements Serializable
{
	
	private static final long serialVersionUID = 1L;
	
	private String accountNumber;
	private BigDecimal tranAmount = BigDecimal.ZERO;
	
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public BigDecimal getTranAmount() {
		return tranAmount;
	}
	public void setTranAmount(BigDecimal tranAmount) {
		this.tranAmount = tranAmount;
	}
}
