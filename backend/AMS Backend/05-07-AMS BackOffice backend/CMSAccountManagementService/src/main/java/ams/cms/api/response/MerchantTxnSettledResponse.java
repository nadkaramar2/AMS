package ams.cms.api.response;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class MerchantTxnSettledResponse implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	private String cid;
	private String pgTxnId;
	private String entityInfo;
	private String settledDate;
	private String entityNumber;
	private String transactionId;
	private String transactionType;
	private String transactionStatus;
	private String acccountNumber;
	private String associateAccountNumber;
	
	private Double  settledAmount;
	
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public String getTransactionStatus() {
		return transactionStatus;
	}
	public void setTransactionStatus(String transactionStatus) {
		this.transactionStatus = transactionStatus;
	}
	public String getPgTxnId() {
		return pgTxnId;
	}
	public void setPgTxnId(String pgTxnId) {
		this.pgTxnId = pgTxnId;
	}	
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public String getEntityInfo() {
		return entityInfo;
	}
	public void setEntityInfo(String entityInfo) {
		this.entityInfo = entityInfo;
	}
	public String getEntityNumber() {
		return entityNumber;
	}
	public void setEntityNumber(String entityNumber) {
		this.entityNumber = entityNumber;
	}
	public String getCid() {
		return cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}	
	public Double getSettledAmount() {
		return settledAmount;
	}
	public void setSettledAmount(Double settledAmount) {
		this.settledAmount = settledAmount;
	}
	public String getSettledDate() {
		return settledDate;
	}
	public void setSettledDate(String settledDate) {
		this.settledDate = settledDate;
	}
	public String getAcccountNumber() {
		return acccountNumber;
	}
	public void setAcccountNumber(String acccountNumber) {
		this.acccountNumber = acccountNumber;
	}
	public String getAssociateAccountNumber() {
		return associateAccountNumber;
	}
	public void setAssociateAccountNumber(String associateAccountNumber) {
		this.associateAccountNumber = associateAccountNumber;
	}
}
