package ams.cms.api.response;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class DashboardTransactionTypeResponse implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//Account Tran Master Data
	private String txnTypeKeyword;
	private String totalTransactionAmount;
	private String tranTypeCount;
	
	// Acc + GL (Debit)
	private String totalDebitTxnAmount;
	
	// Acc + GL (Credit)
	private String totalCreditTxnAmount;
	
	//Account Related Data
	//private String accStmtTxnTypeKeyword;
	private String accStmtTxnTypeKeywordCount;
	private BigDecimal totalAccStmtDebitTxnAmount;
	private BigDecimal totalAccStmtCreditTxnAmount;
	
	//GL Realted Data
	//private String glStmtTxnTypeKeyword;
	private String glStmtTxnTypeKeywordCount;
	private BigDecimal totalGLStmtDebitTxnAmount;
	private BigDecimal totalGLStmtCreditTxnAmount;
	

	public String getTxnTypeKeyword() {
		return txnTypeKeyword;
	}
	public void setTxnTypeKeyword(String txnTypeKeyword) {
		this.txnTypeKeyword = txnTypeKeyword;
	}
	public String getTotalTransactionAmount() {
		return totalTransactionAmount;
	}
	public void setTotalTransactionAmount(String totalTransactionAmount) {
		this.totalTransactionAmount = totalTransactionAmount;
	}
	public String getTranTypeCount() {
		return tranTypeCount;
	}
	public void setTranTypeCount(String tranTypeCount) {
		this.tranTypeCount = tranTypeCount;
	}
	public String getTotalDebitTxnAmount() {
		return totalDebitTxnAmount;
	}
	public void setTotalDebitTxnAmount(String totalDebitTxnAmount) {
		this.totalDebitTxnAmount = totalDebitTxnAmount;
	}
	public String getTotalCreditTxnAmount() {
		return totalCreditTxnAmount;
	}
	public void setTotalCreditTxnAmount(String totalCreditTxnAmount) {
		this.totalCreditTxnAmount = totalCreditTxnAmount;
	}
	public String getAccStmtTxnTypeKeywordCount() {
		return accStmtTxnTypeKeywordCount;
	}
	public void setAccStmtTxnTypeKeywordCount(String accStmtTxnTypeKeywordCount) {
		this.accStmtTxnTypeKeywordCount = accStmtTxnTypeKeywordCount;
	}
	public BigDecimal getTotalAccStmtDebitTxnAmount() {
		return totalAccStmtDebitTxnAmount;
	}
	public void setTotalAccStmtDebitTxnAmount(BigDecimal totalAccStmtDebitTxnAmount) {
		this.totalAccStmtDebitTxnAmount = totalAccStmtDebitTxnAmount;
	}
	public BigDecimal getTotalAccStmtCreditTxnAmount() {
		return totalAccStmtCreditTxnAmount;
	}
	public void setTotalAccStmtCreditTxnAmount(BigDecimal totalAccStmtCreditTxnAmount) {
		this.totalAccStmtCreditTxnAmount = totalAccStmtCreditTxnAmount;
	}
	public String getGlStmtTxnTypeKeywordCount() {
		return glStmtTxnTypeKeywordCount;
	}
	public void setGlStmtTxnTypeKeywordCount(String glStmtTxnTypeKeywordCount) {
		this.glStmtTxnTypeKeywordCount = glStmtTxnTypeKeywordCount;
	}
	public BigDecimal getTotalGLStmtDebitTxnAmount() {
		return totalGLStmtDebitTxnAmount;
	}
	public void setTotalGLStmtDebitTxnAmount(BigDecimal totalGLStmtDebitTxnAmount) {
		this.totalGLStmtDebitTxnAmount = totalGLStmtDebitTxnAmount;
	}
	public BigDecimal getTotalGLStmtCreditTxnAmount() {
		return totalGLStmtCreditTxnAmount;
	}
	public void setTotalGLStmtCreditTxnAmount(BigDecimal totalGLStmtCreditTxnAmount) {
		this.totalGLStmtCreditTxnAmount = totalGLStmtCreditTxnAmount;
	}
	
}
