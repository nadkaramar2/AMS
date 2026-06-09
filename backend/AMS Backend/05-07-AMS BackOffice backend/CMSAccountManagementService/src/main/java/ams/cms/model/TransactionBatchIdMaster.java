package ams.cms.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "transaction_batch_id_master")
public class TransactionBatchIdMaster implements Serializable
{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "tran_type")
	private String tranType;
	
	@Column(name = "current_batch_id")
	private String currentBatchId;
	
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@Column(name = "updated_date")
	private Date updateDate;
   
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

	public String getParticipantId()
	{
		return participantId;
	}

	public void setParticipantId(String participantId)
	{
		this.participantId = participantId;
	}

	public String getTranType()
	{
		return tranType;
	}

	public void setTranType(String tranType)
	{
		this.tranType = tranType;
	}

	public String getCurrentBatchId()
	{
		return currentBatchId;
	}

	public void setCurrentBatchId(String currentBatchId)
	{
		this.currentBatchId = currentBatchId;
	}

	public Date getUpdateDate()
	{
		return updateDate;
	}

	public void setUpdateDate(Date updateDate)
	{
		this.updateDate = updateDate;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	
	
	
}
