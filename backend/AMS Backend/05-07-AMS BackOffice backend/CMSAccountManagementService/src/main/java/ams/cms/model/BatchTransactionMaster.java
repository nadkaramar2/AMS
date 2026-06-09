package ams.cms.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@Entity
@Table(name = "batch_transaction_master")
public class BatchTransactionMaster implements Serializable
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "txn_batch_id")
	private String txnBatchId;
	
	@Column(name = "txn_id")
	private String txnId;
	  
	@Column(name = "txn_type")
	private String txnType;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "txn_date")
	private Date txnDate;
	  
	@Column(name = "txn_amount")
	private BigDecimal txnAmount = new BigDecimal("0.00");
	  
	@Column(name = "is_txn_batch_setted") //DEFAULT 'N',
	private String isTxnBatchSettled = "N";
	
	@Column(name = "txn_batch_settled_txn_id") 
	private String txnBatchSettledTxnId;
	
	@Column(name = "processor_id") 
	private String processorId;
	
	@Column(name = "processor_batch_id") 
	private String processorBatchId;
	
	@Column(name = "is_processor_batch_settled") // DEFAULT 'N',
	private String isProcessorBatchSettled= "N";
	
	@Column(name = "processor_batch_settled_txn_id") 
	private String processorBatchSettledTxnId;
	
	@Transient 
	private double strTotalCount;
	
	@Transient 
	private double strTotalSum;
	

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	public double getStrTotalSum() {
		return strTotalSum;
	}

	public void setStrTotalSum(double strTotalSum) {
		this.strTotalSum = strTotalSum;
	}

	public int getId()
	{
		return id;
	}

	public void setId(int id)
	{
		this.id = id;
	}

	public String getParticipantId()
	{
		return participantId;
	}

	public void setParticipantId(String participantId)
	{
		this.participantId = participantId;
	}

	public String getTxnBatchId()
	{
		return txnBatchId;
	}

	public void setTxnBatchId(String txnBatchId)
	{
		this.txnBatchId = txnBatchId;
	}

	public String getTxnId()
	{
		return txnId;
	}

	public void setTxnId(String txnId)
	{
		this.txnId = txnId;
	}

	public String getTxnType()
	{
		return txnType;
	}

	public void setTxnType(String txnType)
	{
		this.txnType = txnType;
	}

	public Date getTxnDate()
	{
		return txnDate;
	}

	public void setTxnDate(Date txnDate)
	{
		this.txnDate = txnDate;
	}

	public BigDecimal getTxnAmount()
	{
		return txnAmount;
	}

	public void setTxnAmount(BigDecimal txnAmount)
	{
		this.txnAmount = txnAmount;
	}


	public String getTxnBatchSettledTxnId()
	{
		return txnBatchSettledTxnId;
	}

	public void setTxnBatchSettledTxnId(String txnBatchSettledTxnId)
	{
		this.txnBatchSettledTxnId = txnBatchSettledTxnId;
	}

	public String getProcessorId()
	{
		return processorId;
	}

	public void setProcessorId(String processorId)
	{
		this.processorId = processorId;
	}

	public String getProcessorBatchId()
	{
		return processorBatchId;
	}

	public void setProcessorBatchId(String processorBatchId)
	{
		this.processorBatchId = processorBatchId;
	}

	public String getIsTxnBatchSettled() {
		return isTxnBatchSettled;
	}

	public void setIsTxnBatchSettled(String isTxnBatchSettled) {
		this.isTxnBatchSettled = isTxnBatchSettled;
	}

	public String getIsProcessorBatchSettled() {
		return isProcessorBatchSettled;
	}

	public void setIsProcessorBatchSettled(String isProcessorBatchSettled) {
		this.isProcessorBatchSettled = isProcessorBatchSettled;
	}

	public String getProcessorBatchSettledTxnId() {
		return processorBatchSettledTxnId;
	}

	public void setProcessorBatchSettledTxnId(String processorBatchSettledTxnId) {
		this.processorBatchSettledTxnId = processorBatchSettledTxnId;
	}
	
}
