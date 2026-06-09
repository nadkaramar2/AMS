package ams.cms.api.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class RewardPointAccountStatementResponse {
	
	private String code;
	private boolean success;
	private String message;
	private String transactioncount;
	private String totalAvailablePoints;
	private List<PointsAccountStatementResponse> transactions;
	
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
	public String getTransactioncount() {
		return transactioncount;
	}
	public void setTransactioncount(String transactioncount) {
		this.transactioncount = transactioncount;
	}
	public String getTotalAvailablePoints() {
		return totalAvailablePoints;
	}
	public void setTotalAvailablePoints(String totalAvailablePoints) {
		this.totalAvailablePoints = totalAvailablePoints;
	}
	public List<PointsAccountStatementResponse> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<PointsAccountStatementResponse> transactions) {
		this.transactions = transactions;
	}
	
	

}
