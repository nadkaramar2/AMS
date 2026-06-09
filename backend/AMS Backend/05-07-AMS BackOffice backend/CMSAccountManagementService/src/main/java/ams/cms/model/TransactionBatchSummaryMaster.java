package ams.cms.model;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@Entity
@Table(name = "transaction_batch_summary_master")
public class TransactionBatchSummaryMaster
{
	  
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "txn_batch_id")
	private String txnBatchId;

	@Column(name = "txn_type")
	private String txnType;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "batch_date")
	private Date batchDate;

	@Column(name = "total_txn_count")
	private int totalTxnCount;

	@Column(name = "total_txn_amount")
	private BigDecimal totalTxnAmount = new BigDecimal("0.00") ;

	@Column(name = "is_txn_batch_settled") //
	private Character isTxnBatchSettled;

	@Column(name = "txn_batch_settled_txn_id")
	private String txnBatchSettledTxnId;

	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private Date createdDate;
	
	
	
	@Transient 
	private double strTotalCount;

	public int getId()
	{
		return id;
	}

	public void setId(int id)
	{
		this.id = id;
	}

	public String getTxnBatchId()
	{
		return txnBatchId;
	}

	public void setTxnBatchId(String txnBatchId)
	{
		this.txnBatchId = txnBatchId;
	}

	public String getTxnType()
	{
		return txnType;
	}

	public void setTxnType(String txnType)
	{
		this.txnType = txnType;
	}

	public Date getBatchDate()
	{
		return batchDate;
	}

	public void setBatchDate(Date batchDate)
	{
		this.batchDate = batchDate;
	}

	public int getTotalTxnCount()
	{
		return totalTxnCount;
	}

	public void setTotalTxnCount(int totalTxnCount)
	{
		this.totalTxnCount = totalTxnCount;
	}

	public BigDecimal getTotalTxnAmount()
	{
		return totalTxnAmount;
	}

	public void setTotalTxnAmount(BigDecimal totalTxnAmount)
	{
		this.totalTxnAmount = totalTxnAmount;
	}

	public Character getIsTxnBatchSettled()
	{
		return isTxnBatchSettled;
	}

	public void setIsTxnBatchSettled(Character isTxnBatchSettled)
	{
		this.isTxnBatchSettled = isTxnBatchSettled;
	}

	public String getTxnBatchSettledTxnId()
	{
		return txnBatchSettledTxnId;
	}

	public void setTxnBatchSettledTxnId(String txnBatchSettledTxnId)
	{
		this.txnBatchSettledTxnId = txnBatchSettledTxnId;
	}

	public Date getCreatedDate()
	{
		return createdDate;
	}

	public void setCreatedDate(Date createdDate)
	{
		this.createdDate = createdDate;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	
	

}
