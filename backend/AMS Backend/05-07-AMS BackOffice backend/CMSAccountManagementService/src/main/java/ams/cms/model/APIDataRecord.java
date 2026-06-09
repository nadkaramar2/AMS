package ams.cms.model;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;


@Entity
@Table(name = "api_data_record")
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class APIDataRecord implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss.SSS")
	//private LocalDateTime date;
	private Date date;
	
	@Column(name = "tran_code")
	private String tranCode; 
	
	@Column(name = "tran_id")
	private String tranId;
	
	@Column(name = "montra_tran_id")
	private String montraTranId;
	
	@Column(name = "total_amount")
	private BigDecimal totalAmount = BigDecimal.ZERO;
	
	@Column(name = "transfer_in_amount")
	private BigDecimal transferInAmount = BigDecimal.ZERO;
	
	@Column(name = "transfer_out_amount")
	private BigDecimal transferOutAmount = BigDecimal.ZERO;
	
	@Column(name = "tran_amount")
	private BigDecimal tranAmount = BigDecimal.ZERO;
	
	@Column(name = "fee_amount")
	private BigDecimal feeAmount = BigDecimal.ZERO;
	
	@Column(name = "vat_amount")
	private BigDecimal vatAmount = BigDecimal.ZERO;
	
	@Column(name = "levy_amount")
	private BigDecimal levyAmount = BigDecimal.ZERO;
	
	@Column(name = "msc_fee_amount")
	private BigDecimal mscFeeAmount = BigDecimal.ZERO;
	
	@Column(name = "msc_vat_amount")
	private BigDecimal mscVatAmount = BigDecimal.ZERO;
	
	@Column(name = "convenience_fee_amount")
	private BigDecimal convenienceFeeAmount = BigDecimal.ZERO;
	
	@Column(name = "convenience_vat_amount")
	private BigDecimal convenienceVatAmount = BigDecimal.ZERO;
	
	@Column(name = "agent_parked_amount")
	private BigDecimal agentParkedAmount = BigDecimal.ZERO;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "sender_account")
	private String senderAccount;
	
	@Column(name = "recipient_account")
	private String recipientAccount;
	
	@Column(name = "is_two_leg_txn")
	private String isTwoLegTxn = "N";
	
	@Column(name = "tran_resp_code")
  //private String tranRespCode = null;
	private String tranRespCode;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "created_date")
	private Date createdDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "updated_date")
	private Date updatedDate;
	
	@Transient
	private String fromDate;
	
	@Transient
	private String toDate;
	
	@Transient 
	private Double strTotalCount = 0d;
	
	@Transient
	private String txnDate;
	
	@Transient
	private String txnTime;
	
	
	public APIDataRecord() {}

	public APIDataRecord(Date date, String tranCode, String tranId, String montraTranId,
			BigDecimal totalAmount, BigDecimal transferInAmount, BigDecimal transferOutAmount, BigDecimal tranAmount,
			BigDecimal feeAmount, BigDecimal vatAmount, BigDecimal levyAmount, BigDecimal mscFeeAmount,
			BigDecimal mscVatAmount, BigDecimal convenienceFeeAmount, BigDecimal convenienceVatAmount, String status) 
	{
		super();
		this.date = date;
		this.tranCode = tranCode;
		this.tranId = tranId;
		this.montraTranId = montraTranId;
		this.totalAmount = totalAmount;
		
		this.transferInAmount = transferInAmount;
		this.transferOutAmount = transferOutAmount;
		
		this.tranAmount = tranAmount;
		this.feeAmount = feeAmount;
		this.vatAmount = vatAmount;
		this.levyAmount = levyAmount;
		
		this.mscFeeAmount = mscFeeAmount;
		this.mscVatAmount = mscVatAmount;
		this.convenienceFeeAmount = convenienceFeeAmount;
		this.convenienceVatAmount = convenienceVatAmount;
		this.status = status;
	}

	public APIDataRecord(Date date, String tranCode, String tranId, String montraTranId, BigDecimal totalAmount, BigDecimal tranAmount, BigDecimal feeAmount, BigDecimal vatAmount, String status) 
	{
		super();
		this.date = date;
		this.tranCode = tranCode;
		this.tranId = tranId;
		this.montraTranId = montraTranId;
		this.totalAmount = totalAmount;
		this.tranAmount = tranAmount;
		this.feeAmount = feeAmount;
		this.vatAmount = vatAmount;
		this.status = status;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	
	
	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getTranCode() {
		return tranCode;
	}

	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	public String getTranId() {
		return tranId;
	}

	public void setTranId(String tranId) {
		this.tranId = tranId;
	}

	public String getMontraTranId() {
		return montraTranId;
	}

	public void setMontraTranId(String montraTranId) {
		this.montraTranId = montraTranId;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public BigDecimal getTranAmount() {
		return tranAmount;
	}

	public void setTranAmount(BigDecimal tranAmount) {
		this.tranAmount = tranAmount;
	}

	public BigDecimal getFeeAmount() {
		return feeAmount;
	}

	public void setFeeAmount(BigDecimal feeAmount) {
		this.feeAmount = feeAmount;
	}

	public BigDecimal getVatAmount() {
		return vatAmount;
	}

	public void setVatAmount(BigDecimal vatAmount) {
		this.vatAmount = vatAmount;
	}

	public BigDecimal getLevyAmount() {
		return levyAmount;
	}

	public void setLevyAmount(BigDecimal levyAmount) {
		this.levyAmount = levyAmount;
	}

	public BigDecimal getMscFeeAmount() {
		return mscFeeAmount;
	}

	public void setMscFeeAmount(BigDecimal mscFeeAmount) {
		this.mscFeeAmount = mscFeeAmount;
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

	public BigDecimal getConvenienceVatAmount() {
		return convenienceVatAmount;
	}

	public void setConvenienceVatAmount(BigDecimal convenienceVatAmount) {
		this.convenienceVatAmount = convenienceVatAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSenderAccount() {
		return senderAccount;
	}

	public void setSenderAccount(String senderAccount) {
		this.senderAccount = senderAccount;
	}

	public String getRecipientAccount() {
		return recipientAccount;
	}

	public void setRecipientAccount(String recipientAccount) {
		this.recipientAccount = recipientAccount;
	}

	public BigDecimal getTransferInAmount() {
		return transferInAmount;
	}

	public void setTransferInAmount(BigDecimal transferInAmount) {
		this.transferInAmount = transferInAmount;
	}

	public BigDecimal getTransferOutAmount() {
		return transferOutAmount;
	}

	public void setTransferOutAmount(BigDecimal transferOutAmount) {
		this.transferOutAmount = transferOutAmount;
	}

	public String getIsTwoLegTxn() {
		return isTwoLegTxn;
	}

	public void setIsTwoLegTxn(String isTwoLegTxn) {
		this.isTwoLegTxn = isTwoLegTxn;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getTranRespCode() {
		return tranRespCode;
	}

	public void setTranRespCode(String tranRespCode) {
		this.tranRespCode = tranRespCode;
	}

	public BigDecimal getAgentParkedAmount() {
		return agentParkedAmount;
	}

	public void setAgentParkedAmount(BigDecimal agentParkedAmount) {
		this.agentParkedAmount = agentParkedAmount;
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
    
	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	
	public String getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}

	public String getTxnTime() {
		return txnTime;
	}

	public void setTxnTime(String txnTime) {
		this.txnTime = txnTime;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public void setStrTotalCount(Double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	@Override
	public String toString() {
		return String.format(
				"APIDataRecord [id=%s, date=%s, tranCode=%s, tranId=%s, montraTranId=%s, totalAmount=%s, transferInAmount=%s, transferOutAmount=%s, tranAmount=%s, feeAmount=%s, vatAmount=%s, levyAmount=%s, mscFeeAmount=%s, mscVatAmount=%s, convenienceFeeAmount=%s, convenienceVatAmount=%s, agentParkedAmount=%s, status=%s, senderAccount=%s, recipientAccount=%s, isTwoLegTxn=%s, tranRespCode=%s, createdDate=%s, updatedDate=%s]",
				id, date, tranCode, tranId, montraTranId, totalAmount, transferInAmount, transferOutAmount, tranAmount,
				feeAmount, vatAmount, levyAmount, mscFeeAmount, mscVatAmount, convenienceFeeAmount,
				convenienceVatAmount, agentParkedAmount, status, senderAccount, recipientAccount, isTwoLegTxn,
				tranRespCode, createdDate, updatedDate);
	}			
}
