package ams.cms.api.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@Entity(name = "merchant_transaction_master")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MerchantTransactionMaster implements Serializable
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "cid")
	private String cid;
	
	@Column(name = "mid")
	private String mid;
	
	@Column(name = "account_number")
	private String accountNumber;
	
	@Column(name = "pg_txn_id")
	private String pgTxnId;
	
	@Column(name = "tap_and_pay_txn_id")
	private String tapAndPayTxnId;
	
	@Column(name = "montra_txn_id", nullable = true)
	private String montraTxnId;
	
	@Column(name = "txn_id")  //ams_txn_id
	private String txnId;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+05:30")
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "tran_date")
	private Date tranDate;	
	
	@Column(name = "transaction_amount")
//	private Double transactionAmount;
	private BigDecimal transactionAmount = new BigDecimal("0.00");
	
	@Column(name = "msc_amount")
//	private Double mscAmount;
	private BigDecimal mscAmount = new BigDecimal("0.00");
	
	@Column(name = "tran_type")
	private String tranType;
	
	//for new Process
	@Column(name = "tran_hold")
	private String tranHold;
	
	@Column(name = "tran_hold_amount")
//	private Double tranHoldAmount;
	private BigDecimal tranHoldAmount = new BigDecimal("0.00");
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "tran_hold_date")
	private Date tranHoldDate;
	
	@Column(name = "tran_mode") //pg_txn_status
	private String tranMode;
	
	//flag to check settled or not
	@Column(name = "tran_settled")
	private String tranSettled;

	@Column(name = "tran_settled_amount")  //@Column(name = "settled_amount")
//	private String tranSettledAmount;
	private BigDecimal tranSettledAmount = new BigDecimal("0.00");
	
	@Column(name = "tran_settlement_status")
	private String tranSettlementStatus;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "tran_settlement_date")
	private Date tranSettlementDate;
	
	@Column(name = "entity_info")
	private String entityInfo;
	
	@Column(name = "entity_number")
	private String entityNumber;
	
	@Column(name = "response_code")
	private String responseCode;
	
	@Column(name = "auth_code")
	private String authCode;
	
	@Column(name = "mode_of_transaction")
	private String modeOfTxn;
	
	@Column(name = "bank_ref_no")
	private String bankRefNo;	
	
	@Column(name = "payment_process_source")
	private String paymentProcessSource;
	
	@Column(name = "processor_source")
	private String processorSource;
	
	@Column(name = "msc_vat_amount")
	private BigDecimal mscVatAmount;
	
	@Column(name = "convenience_fee_amount")
	private BigDecimal convenienceFeeAmount;
	
	@Column(name = "convenience_fee_vat_amount")
	private BigDecimal convenienceFeeVatAmount;

	//added parameter
	@Transient
	private String tillAccountNumber;
	//added parameter
	
	@Transient
	private String totalCount;	
	
	@Transient
	private String totalCollectedAmount;
	
	@Transient
	private String fromDate;
	
	@Transient
	private String toDate;
	
	@Transient
	private String pageSize;
	
	@Transient
	private String pageNumber;
	
	@Transient
	private String totalSettledAmount;
	
	@Transient
	private String totalAmount;
	
	@Transient
	private Double strTotalCount;
	
	
	//added parameter
	@Column(name = "levy_fee_amount")
	private BigDecimal levyFeeAmount;
		
	@Column(name = "associate_account_number")
	private String associateAccountNumber;
	//added parameter
	
	public String getModeOfTxn() {
		return modeOfTxn;
	}
	public void setModeOfTxn(String modeOfTxn) {
		this.modeOfTxn = modeOfTxn;
	}
	public String getParticipantId()
	{
		return participantId;
	}
	public void setParticipantId(String participantId)
	{
		this.participantId = participantId;
	}
	public String getAccountNumber()
	{
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber)
	{
		this.accountNumber = accountNumber;
	}
	public String getTxnId()
	{
		return txnId;
	}
	public void setTxnId(String txnId)
	{
		this.txnId = txnId;
	}
	public String getPgTxnId()
	{
		return pgTxnId;
	}
	public void setPgTxnId(String pgTxnId)
	{
		this.pgTxnId = pgTxnId;
	}
	public String getMontraTxnId()
	{
		return montraTxnId;
	}
	public void setMontraTxnId(String montraTxnId)
	{
		this.montraTxnId = montraTxnId;
	}	
	public String getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id = id;
	}
	public String getMid()
	{
		return mid;
	}
	public void setMid(String mid)
	{
		this.mid = mid;
	}
	public Date getTranDate()
	{
		return tranDate;
	}
	public void setTranDate(Date tranDate)
	{
		this.tranDate = tranDate;
	}
	
	public BigDecimal getTransactionAmount() {
		return transactionAmount;
	}
	public void setTransactionAmount(BigDecimal transactionAmount) {
		this.transactionAmount = transactionAmount;
	}
	public BigDecimal getMscAmount() {
		return mscAmount;
	}
	public void setMscAmount(BigDecimal mscAmount) {
		this.mscAmount = mscAmount;
	}
	public void setTranHoldAmount(BigDecimal tranHoldAmount) {
		this.tranHoldAmount = tranHoldAmount;
	}
	public void setTranSettledAmount(BigDecimal tranSettledAmount) {
		this.tranSettledAmount = tranSettledAmount;
	}
	public String getTranType()
	{
		return tranType;
	}
	public void setTranType(String tranType)
	{
		this.tranType = tranType;
	}
	public String getTranMode()
	{
		return tranMode;
	}
	public void setTranMode(String tranMode)
	{
		this.tranMode = tranMode;
	}
	public String getTranSettlementStatus()
	{
		return tranSettlementStatus;
	}
	public void setTranSettlementStatus(String tranSettlementStatus)
	{
		this.tranSettlementStatus = tranSettlementStatus;
	}
	public Date getTranSettlementDate()
	{
		return tranSettlementDate;
	}
	public void setTranSettlementDate(Date tranSettlementDate)
	{
		this.tranSettlementDate = tranSettlementDate;
	}
	public String getEntityInfo()
	{
		return entityInfo;
	}
	public void setEntityInfo(String entityInfo)
	{
		this.entityInfo = entityInfo;
	}
	public String getEntityNumber()
	{
		return entityNumber;
	}
	public void setEntityNumber(String entityNumber)
	{
		this.entityNumber = entityNumber;
	}
	public String getResponseCode()
	{
		return responseCode;
	}
	public void setResponseCode(String responseCode)
	{
		this.responseCode = responseCode;
	}
	public String getAuthCode()
	{
		return authCode;
	}
	public void setAuthCode(String authCode)
	{
		this.authCode = authCode;
	}
	public String getCid() {
		return cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}
	public String getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(String totalCount) {
		this.totalCount = totalCount;
	}
	public String getTotalCollectedAmount() {
		return totalCollectedAmount;
	}
	public void setTotalCollectedAmount(String totalCollectedAmount) {
		this.totalCollectedAmount = totalCollectedAmount;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getPageSize() {
		return pageSize;
	}
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}
	public String getPageNumber() {
		return pageNumber;
	}
	public void setPageNumber(String pageNumber) {
		this.pageNumber = pageNumber;
	}

	public String getTotalSettledAmount() {
		return totalSettledAmount;
	}
	public void setTotalSettledAmount(String totalSettledAmount) {
		this.totalSettledAmount = totalSettledAmount;
	}
	public String getBankRefNo()
	{
		return bankRefNo;
	}
	public void setBankRefNo(String bankRefNo)
	{
		this.bankRefNo = bankRefNo;
	}
	public String getPaymentProcessSource()
	{
		return paymentProcessSource;
	}
	public void setPaymentProcessSource(String paymentProcessSource)
	{
		this.paymentProcessSource = paymentProcessSource;
	}
	public String getProcessorSource()
	{
		return processorSource;
	}
	public void setProcessorSource(String processorSource)
	{
		this.processorSource = processorSource;
	}
	public String getTranHold()
	{
		return tranHold;
	}
	public void setTranHold(String tranHold)
	{
		this.tranHold = tranHold;
	}
	public Date getTranHoldDate()
	{
		return tranHoldDate;
	}
	public void setTranHoldDate(Date tranHoldDate)
	{
		this.tranHoldDate = tranHoldDate;
	}
	public String getTranSettled()
	{
		return tranSettled;
	}
	public void setTranSettled(String tranSettled)
	{
		this.tranSettled = tranSettled;
	}
	
	public BigDecimal getTranHoldAmount() {
		return tranHoldAmount;
	}
	public BigDecimal getTranSettledAmount() {
		return tranSettledAmount;
	}
	public String getTapAndPayTxnId()
	{
		return tapAndPayTxnId;
	}
	public void setTapAndPayTxnId(String tapAndPayTxnId)
	{
		this.tapAndPayTxnId = tapAndPayTxnId;
	}	
	public BigDecimal getMscVatAmount() {
		return mscVatAmount;
	}
	public void setMscVatAmount(BigDecimal mscVatAmount) {
		this.mscVatAmount = mscVatAmount;
	}
	public BigDecimal getConvenienceFeeAmount() {
		return convenienceFeeAmount;
	}
	public void setConvenienceFeeAmount(BigDecimal convenienceFeeAmount) {
		this.convenienceFeeAmount = convenienceFeeAmount;
	}
	public BigDecimal getConvenienceFeeVatAmount() {
		return convenienceFeeVatAmount;
	}
	public void setConvenienceFeeVatAmount(BigDecimal convenienceFeeVatAmount) {
		this.convenienceFeeVatAmount = convenienceFeeVatAmount;
	}
	
	public BigDecimal getLevyFeeAmount() {
		return levyFeeAmount;
	}
	public void setLevyFeeAmount(BigDecimal levyFeeAmount) {
		this.levyFeeAmount = levyFeeAmount;
	}
	public String getAssociateAccountNumber() {
		return associateAccountNumber;
	}
	public void setAssociateAccountNumber(String associateAccountNumber) {
		this.associateAccountNumber = associateAccountNumber;
	}
	public String getTillAccountNumber() {
		return tillAccountNumber;
	}
	public void setTillAccountNumber(String tillAccountNumber) {
		this.tillAccountNumber = tillAccountNumber;
	}
	
	public Double getStrTotalCount() {
		return strTotalCount;
	}
	public void setStrTotalCount(Double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("MerchantTransactionMaster [id=");
		builder.append(id);
		builder.append(", participantId=");
		builder.append(participantId);
		builder.append(", cid=");
		builder.append(cid);
		builder.append(", mid=");
		builder.append(mid);
		builder.append(", accountNumber=");
		builder.append(accountNumber);
		builder.append(", pgTxnId=");
		builder.append(pgTxnId);
		builder.append(", tapAndPayTxnId=");
		builder.append(tapAndPayTxnId);
		builder.append(", montraTxnId=");
		builder.append(montraTxnId);
		builder.append(", txnId=");
		builder.append(txnId);
		builder.append(", tranDate=");
		builder.append(tranDate);
		builder.append(", transactionAmount=");
		builder.append(transactionAmount);
		builder.append(", mscAmount=");
		builder.append(mscAmount);
		builder.append(", tranType=");
		builder.append(tranType);
		builder.append(", tranHold=");
		builder.append(tranHold);
		builder.append(", tranHoldAmount=");
		builder.append(tranHoldAmount);
		builder.append(", tranHoldDate=");
		builder.append(tranHoldDate);
		builder.append(", tranMode=");
		builder.append(tranMode);
		builder.append(", tranSettled=");
		builder.append(tranSettled);
		builder.append(", tranSettledAmount=");
		builder.append(tranSettledAmount);
		builder.append(", tranSettlementStatus=");
		builder.append(tranSettlementStatus);
		builder.append(", tranSettlementDate=");
		builder.append(tranSettlementDate);
		builder.append(", entityInfo=");
		builder.append(entityInfo);
		builder.append(", entityNumber=");
		builder.append(entityNumber);
		builder.append(", responseCode=");
		builder.append(responseCode);
		builder.append(", authCode=");
		builder.append(authCode);
		builder.append(", modeOfTxn=");
		builder.append(modeOfTxn);
		builder.append(", bankRefNo=");
		builder.append(bankRefNo);
		builder.append(", paymentProcessSource=");
		builder.append(paymentProcessSource);
		builder.append(", processorSource=");
		builder.append(processorSource);		
		builder.append(", mscVatAmount=");
		builder.append(mscVatAmount);
		builder.append(", convenienceFeeAmount=");
		builder.append(convenienceFeeAmount);
		builder.append(", convenienceFeeVatAmount=");
		builder.append(convenienceFeeVatAmount);
		builder.append(", totalCount=");
		builder.append(totalCount);
		builder.append(", totalCollectedAmount=");
		builder.append(totalCollectedAmount);
		builder.append(", fromDate=");
		builder.append(fromDate);
		builder.append(", toDate=");
		builder.append(toDate);
		builder.append(", pageSize=");
		builder.append(pageSize);
		builder.append(", pageNumber=");
		builder.append(pageNumber);
		builder.append(", totalSettedAmount=");
		builder.append(totalSettledAmount);
		builder.append("]");
		return builder.toString();
	}
		
}
