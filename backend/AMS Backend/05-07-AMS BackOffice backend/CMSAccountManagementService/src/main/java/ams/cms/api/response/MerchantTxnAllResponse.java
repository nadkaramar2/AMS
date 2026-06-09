package ams.cms.api.response;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

public class MerchantTxnAllResponse implements Serializable
{

private static final long serialVersionUID = 1L;
	
	private String cid;
	private String pgTxnId;
	private String entityInfo;
	
	private String entityNumber;
	private String transactionId;
	private String transactionType;
	
	//private String settledDate;
	//private String transactionStatus;
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	private Date tranDate;
	private String tranMode;
	//added variables
	private String transactionAmount;
	
	private String authCode;
	private String bankRefNo;
	private String paymentProcessSource;
	private String processorSource;
	
	private Double mscAmount;
	private BigDecimal mscVatAmount;
	private BigDecimal levyFeeAmount;
	private BigDecimal convenienceFeeAmount;
	private BigDecimal convenienceFeeVatAmount;
	
	private String associateAccountNumber;
	
	private String tranHold;
	private Double tranHoldAmount;
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	private Date tranHoldDate;
	
	private String tranSettled;
	private String tranSettlementStatus;
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	private Date tranSettlementDate;
	private String settledAmount;
	private String tapAndPayTxnId;
	//added variables
	
	
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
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
	public String getSettledAmount() {
		return settledAmount;
	}
	public void setSettledAmount(String settledAmount) {
		this.settledAmount = settledAmount;
	}
	
	public BigDecimal getConvenienceFeeVatAmount() {
		return convenienceFeeVatAmount;
	}
	public void setConvenienceFeeVatAmount(BigDecimal convenienceFeeVatAmount) {
		this.convenienceFeeVatAmount = convenienceFeeVatAmount;
	}
	public String getBankRefNo() {
		return bankRefNo;
	}
	public void setBankRefNo(String bankRefNo) {
		this.bankRefNo = bankRefNo;
	}
	public String getPaymentProcessSource() {
		return paymentProcessSource;
	}
	public void setPaymentProcessSource(String paymentProcessSource) {
		this.paymentProcessSource = paymentProcessSource;
	}
	public String getProcessorSource() {
		return processorSource;
	}
	public void setProcessorSource(String processorSource) {
		this.processorSource = processorSource;
	}
	public Double getMscAmount() {
		return mscAmount;
	}
	public void setMscAmount(Double mscAmount) {
		this.mscAmount = mscAmount;
	}
	public BigDecimal getMscVatAmount() {
		return mscVatAmount;
	}
	public void setMscVatAmount(BigDecimal mscVatAmount) {
		this.mscVatAmount = mscVatAmount;
	}
	public BigDecimal getLevyFeeAmount() {
		return levyFeeAmount;
	}
	public void setLevyFeeAmount(BigDecimal levyFeeAmount) {
		this.levyFeeAmount = levyFeeAmount;
	}
	public BigDecimal getConvenienceFeeAmount() {
		return convenienceFeeAmount;
	}
	public void setConvenienceFeeAmount(BigDecimal convenienceFeeAmount) {
		this.convenienceFeeAmount = convenienceFeeAmount;
	}
	public String getAssociateAccountNumber() {
		return associateAccountNumber;
	}
	public void setAssociateAccountNumber(String associateAccountNumber) {
		this.associateAccountNumber = associateAccountNumber;
	}
	public Date getTranDate() {
		return tranDate;
	}
	public void setTranDate(Date tranDate) {
		this.tranDate = tranDate;
	}
	public String getTranHold() {
		return tranHold;
	}
	public void setTranHold(String tranHold) {
		this.tranHold = tranHold;
	}
	public Double getTranHoldAmount() {
		return tranHoldAmount;
	}
	public void setTranHoldAmount(Double tranHoldAmount) {
		this.tranHoldAmount = tranHoldAmount;
	}
	public Date getTranHoldDate() {
		return tranHoldDate;
	}
	public void setTranHoldDate(Date tranHoldDate) {
		this.tranHoldDate = tranHoldDate;
	}
	public String getTranSettled() {
		return tranSettled;
	}
	public void setTranSettled(String tranSettled) {
		this.tranSettled = tranSettled;
	}
	public String getTranSettlementStatus() {
		return tranSettlementStatus;
	}
	public void setTranSettlementStatus(String tranSettlementStatus) {
		this.tranSettlementStatus = tranSettlementStatus;
	}
	public Date getTranSettlementDate() {
		return tranSettlementDate;
	}
	public void setTranSettlementDate(Date tranSettlementDate) {
		this.tranSettlementDate = tranSettlementDate;
	}
	public String getTranMode() {
		return tranMode;
	}
	public void setTranMode(String tranMode) {
		this.tranMode = tranMode;
	}
	public String getTransactionAmount() {
		return transactionAmount;
	}
	public void setTransactionAmount(String transactionAmount) {
		this.transactionAmount = transactionAmount;
	}
	public String getAuthCode() {
		return authCode;
	}
	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}
	public String getTapAndPayTxnId() {
		return tapAndPayTxnId;
	}
	public void setTapAndPayTxnId(String tapAndPayTxnId) {
		this.tapAndPayTxnId = tapAndPayTxnId;
	}
	
}
