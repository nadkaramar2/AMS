package ams.cms.api.response;

import java.io.Serializable;
import java.math.BigDecimal;


public class InternalOperationTallyDTO implements Serializable
{
	private static final long serialVersionUID = 1L;
	private String tableName;

	private BigDecimal totalAmount; //old variable needs to be removed
	private BigDecimal debitAmount;
	private BigDecimal creditAmount;
	private BigDecimal transactionAmount;
	
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public BigDecimal getTransactionAmount() {
		return transactionAmount;
	}
	public void setTransactionAmount(BigDecimal transactionAmount) {
		this.transactionAmount = transactionAmount;
	}
	public BigDecimal getCreditAmount() {
		return creditAmount;
	}
	public void setCreditAmount(BigDecimal creditAmount) {
		this.creditAmount = creditAmount;
	}
	public BigDecimal getDebitAmount() {
		return debitAmount;
	}
	public void setDebitAmount(BigDecimal debitAmount) {
		this.debitAmount = debitAmount;
	}
	
	@Override
	public String toString() {
		return String.format(
				"InternalOperationTallyDTO [tableName=%s, totalAmount=%s, debitAmount=%s, creditAmount=%s, transactionAmount=%s]",
				tableName, totalAmount, debitAmount, creditAmount, transactionAmount);
	}	
	
}
