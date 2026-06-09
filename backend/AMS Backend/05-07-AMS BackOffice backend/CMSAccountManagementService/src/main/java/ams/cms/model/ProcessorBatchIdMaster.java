package ams.cms.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "processor_batch_id_master")
public class ProcessorBatchIdMaster implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "processor_id")
	private String processorId;
	
	@Column(name = "current_batch_id")
	private String currentBatchId;
	
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createdDate;
	
	@Transient
	private double StrTotalCount;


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

	public String getProcessorId()
	{
		return processorId;
	}

	public void setProcessorId(String processorId)
	{
		this.processorId = processorId;
	}

	public String getCurrentBatchId()
	{
		return currentBatchId;
	}

	public void setCurrentBatchId(String currentBatchId)
	{
		this.currentBatchId = currentBatchId;
	}

	public String getCreatedDate()
	{
		return createdDate;
	}

	public void setCreatedDate(String createdDate)
	{
		this.createdDate = createdDate;
	}

	public double getStrTotalCount() {
		return StrTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		StrTotalCount = strTotalCount;
	}
	

}
