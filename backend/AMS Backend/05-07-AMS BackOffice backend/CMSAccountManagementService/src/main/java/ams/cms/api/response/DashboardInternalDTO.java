package ams.cms.api.response;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class DashboardInternalDTO implements Serializable
{
	private static final long serialVersionUID = 1L;

	private Long totalTxnCount;
	private Long totalSuccessTxnCount;
	private Long totalDeclinedTxnCount;
	
	private String totalStatementCount;
	private Long totalAccountCreditTxnCount;
	private Long totalAccountDebitTxnCount;
	private BigDecimal totalAccountCreditTxnAmount;
	private BigDecimal totalAccountDebitTxnAmount;
	
	private Long totalGLStatementCount;
	private Long totalGLCreditTxnCount;
	private Long totalGLDebitTxnCount;
	private BigDecimal totalGLCreditTxnAmount;
	private BigDecimal totalGLDebitTxnAmount;
	
	private Long totalLinkedGLStatementCount;
	private Long totalLinkedGLCreditTxnCount;
	private Long totalLinkedGLDebitTxnCount;
	private BigDecimal totalLinkedGLCreditTxnAmount;
	private BigDecimal totalLinkedGLDebitTxnAmount;
	
	//added for transacting Transaction Types
	private String txnTypeKeyword;
	private String totalTransactionAmount;
	private String tranTypeCount;
	private String totalDebitTxnAmount;
	private String totalCreditTxnAmount;
	//added for transacting Transaction Types
	
	//added for transaction entries
	private Long totalTxnEntries;
	private Long totalSuccessTxnEntries;
	private Long totalDeclinedTxnEntries; 
	//added for transaction entries
	
	public Long getTotalTxnCount() {
		return totalTxnCount;
	}
	public void setTotalTxnCount(Long totalTxnCount) {
		this.totalTxnCount = totalTxnCount;
	}
	public Long getTotalSuccessTxnCount() {
		return totalSuccessTxnCount;
	}
	public void setTotalSuccessTxnCount(Long totalSuccessTxnCount) {
		this.totalSuccessTxnCount = totalSuccessTxnCount;
	}
	public Long getTotalDeclinedTxnCount() {
		return totalDeclinedTxnCount;
	}
	public void setTotalDeclinedTxnCount(Long totalDeclinedTxnCount) {
		this.totalDeclinedTxnCount = totalDeclinedTxnCount;
	}
	public String getTotalStatementCount() {
		return totalStatementCount;
	}
	public void setTotalStatementCount(String totalStatementCount) {
		this.totalStatementCount = totalStatementCount;
	}
	public Long getTotalAccountCreditTxnCount() {
		return totalAccountCreditTxnCount;
	}
	public void setTotalAccountCreditTxnCount(Long totalAccountCreditTxnCount) {
		this.totalAccountCreditTxnCount = totalAccountCreditTxnCount;
	}
	public Long getTotalAccountDebitTxnCount() {
		return totalAccountDebitTxnCount;
	}
	public void setTotalAccountDebitTxnCount(Long totalAccountDebitTxnCount) {
		this.totalAccountDebitTxnCount = totalAccountDebitTxnCount;
	}
	public BigDecimal getTotalAccountCreditTxnAmount() {
		return totalAccountCreditTxnAmount;
	}
	public void setTotalAccountCreditTxnAmount(BigDecimal totalAccountCreditTxnAmount) {
		this.totalAccountCreditTxnAmount = totalAccountCreditTxnAmount;
	}
	public BigDecimal getTotalAccountDebitTxnAmount() {
		return totalAccountDebitTxnAmount;
	}
	public void setTotalAccountDebitTxnAmount(BigDecimal totalAccountDebitTxnAmount) {
		this.totalAccountDebitTxnAmount = totalAccountDebitTxnAmount;
	}
	public Long getTotalGLStatementCount() {
		return totalGLStatementCount;
	}
	public void setTotalGLStatementCount(Long totalGLStatementCount) {
		this.totalGLStatementCount = totalGLStatementCount;
	}
	public Long getTotalGLCreditTxnCount() {
		return totalGLCreditTxnCount;
	}
	public void setTotalGLCreditTxnCount(Long totalGLCreditTxnCount) {
		this.totalGLCreditTxnCount = totalGLCreditTxnCount;
	}
	public Long getTotalGLDebitTxnCount() {
		return totalGLDebitTxnCount;
	}
	public void setTotalGLDebitTxnCount(Long totalGLDebitTxnCount) {
		this.totalGLDebitTxnCount = totalGLDebitTxnCount;
	}
	public BigDecimal getTotalGLCreditTxnAmount() {
		return totalGLCreditTxnAmount;
	}
	public void setTotalGLCreditTxnAmount(BigDecimal totalGLCreditTxnAmount) {
		this.totalGLCreditTxnAmount = totalGLCreditTxnAmount;
	}
	public BigDecimal getTotalGLDebitTxnAmount() {
		return totalGLDebitTxnAmount;
	}
	public void setTotalGLDebitTxnAmount(BigDecimal totalGLDebitTxnAmount) {
		this.totalGLDebitTxnAmount = totalGLDebitTxnAmount;
	}
	public Long getTotalLinkedGLStatementCount() {
		return totalLinkedGLStatementCount;
	}
	public void setTotalLinkedGLStatementCount(Long totalLinkedGLStatementCount) {
		this.totalLinkedGLStatementCount = totalLinkedGLStatementCount;
	}
	public Long getTotalLinkedGLCreditTxnCount() {
		return totalLinkedGLCreditTxnCount;
	}
	public void setTotalLinkedGLCreditTxnCount(Long totalLinkedGLCreditTxnCount) {
		this.totalLinkedGLCreditTxnCount = totalLinkedGLCreditTxnCount;
	}
	public Long getTotalLinkedGLDebitTxnCount() {
		return totalLinkedGLDebitTxnCount;
	}
	public void setTotalLinkedGLDebitTxnCount(Long totalLinkedGLDebitTxnCount) {
		this.totalLinkedGLDebitTxnCount = totalLinkedGLDebitTxnCount;
	}
	public BigDecimal getTotalLinkedGLCreditTxnAmount() {
		return totalLinkedGLCreditTxnAmount;
	}
	public void setTotalLinkedGLCreditTxnAmount(BigDecimal totalLinkedGLCreditTxnAmount) {
		this.totalLinkedGLCreditTxnAmount = totalLinkedGLCreditTxnAmount;
	}
	public BigDecimal getTotalLinkedGLDebitTxnAmount() {
		return totalLinkedGLDebitTxnAmount;
	}
	public void setTotalLinkedGLDebitTxnAmount(BigDecimal totalLinkedGLDebitTxnAmount) {
		this.totalLinkedGLDebitTxnAmount = totalLinkedGLDebitTxnAmount;
	}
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
	public Long getTotalTxnEntries() {
		return totalTxnEntries;
	}
	public void setTotalTxnEntries(Long totalTxnEntries) {
		this.totalTxnEntries = totalTxnEntries;
	}
	public Long getTotalSuccessTxnEntries() {
		return totalSuccessTxnEntries;
	}
	public void setTotalSuccessTxnEntries(Long totalSuccessTxnEntries) {
		this.totalSuccessTxnEntries = totalSuccessTxnEntries;
	}
	public Long getTotalDeclinedTxnEntries() {
		return totalDeclinedTxnEntries;
	}
	public void setTotalDeclinedTxnEntries(Long totalDeclinedTxnEntries) {
		this.totalDeclinedTxnEntries = totalDeclinedTxnEntries;
	}
}
