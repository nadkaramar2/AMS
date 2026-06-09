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

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@Entity
@Table(name = "processor_batch_summary_master")
public class ProcessorBatchSummaryMaster implements Serializable
{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "processor_batch_id")
	private String processorBatchId;
	
	@Column(name = "processor_id")
	private String processorId;
	
	@Column(name = "txn_type")
	private String txnType;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "batch_date")
	private Date batchDate;
	
	@Column(name = "total_txn_count")
	private int totalTxnCount;
	
	@Column(name = "total_txn_amount")
	private BigDecimal totalTxnAmount  = new BigDecimal("0.00") ;
	

	@Column(name = "total_fees_amount")
	private BigDecimal totalFeesAmount  = new BigDecimal("0.00") ;
	
	@Column(name = "total_settled_amount")
	private BigDecimal totalSettledAmount  = new BigDecimal("0.00") ;
	
	@Column(name = "is_processor_batch_settled") //DEFAULT 'N',
	private Character isProcessorBatchSettled;
	
	@Column(name = "processor_batch_settled_txn_id") 
	private String processorBatchSettledTxnId;
	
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

	public String getProcessorBatchId()
	{
		return processorBatchId;
	}

	public void setProcessorBatchId(String processorBatchId)
	{
		this.processorBatchId = processorBatchId;
	}

	public String getProcessorId()
	{
		return processorId;
	}

	public void setProcessorId(String processorId)
	{
		this.processorId = processorId;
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

	public BigDecimal getTotalFeesAmount()
	{
		return totalFeesAmount;
	}

	public void setTotalFeesAmount(BigDecimal totalFeesAmount)
	{
		this.totalFeesAmount = totalFeesAmount;
	}

	public BigDecimal getTotalSettledAmount()
	{
		return totalSettledAmount;
	}

	public void setTotalSettledAmount(BigDecimal totalSettledAmount)
	{
		this.totalSettledAmount = totalSettledAmount;
	}

	public Character getIsProcessorBatchSettled()
	{
		return isProcessorBatchSettled;
	}

	public void setIsProcessorBatchSettled(Character isProcessorBatchSettled)
	{
		this.isProcessorBatchSettled = isProcessorBatchSettled;
	}

	public String getProcessorBatchSettledTxnId()
	{
		return processorBatchSettledTxnId;
	}

	public void setProcessorBatchSettledTxnId(String processorBatchSettledTxnId)
	{
		this.processorBatchSettledTxnId = processorBatchSettledTxnId;
	}

	public Date getCreatedDate()
	{
		return createdDate;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	public void setCreatedDate(Date createdDate)
	{
		this.createdDate = createdDate;
	}
	
	
}
