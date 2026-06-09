package ams.cms.api.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class CashbackAccountStatementResponse 
{
	
	private String code;
	private boolean success;
	private String message;
	private String transactionCount;
	private String totalAvailableCashbackAmount;
	private List<CashbackAccountStatementObject> transactions;
	

	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	public String getTransactionCount() {
		return transactionCount;
	}
	public void setTransactionCount(String transactionCount) {
		this.transactionCount = transactionCount;
	}
	public String getTotalAvailableCashbackAmount() {
		return totalAvailableCashbackAmount;
	}
	public void setTotalAvailableCashbackAmount(String totalAvailableCashbackAmount) {
		this.totalAvailableCashbackAmount = totalAvailableCashbackAmount;
	}
	public List<CashbackAccountStatementObject> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<CashbackAccountStatementObject> transactions) {
		this.transactions = transactions;
	}
	
	
	
	
	
	

}
