package ams.cms.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@JsonAutoDetect
@Entity
@Table(name = "msc_vat_type_master")
public class MscVatTypeMaster 
{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "msc_vat_type")
	private String mscVatType;
	
	@Column(name = "description")
	private String mscTypeDescription;
	
	@Column (name = "msc_vat_gl_type")
	private String mscVatGlType;
	
	@Column(name = "msc_vat_gl_account_number")
	private String mscVatglAccountNumber;
	
	@Column(name = "created_date")
	private Date createdDate;
	
	@Column(name = "updated_date")
	private Date updatedDate;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getParticipantId() {
		return participantId;
	}

	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}

	public String getMscVatType() {
		return mscVatType;
	}

	public void setMscVatType(String mscVatType) {
		this.mscVatType = mscVatType;
	}

	public String getMscTypeDescription() {
		return mscTypeDescription;
	}

	public void setMscTypeDescription(String mscTypeDescription) {
		this.mscTypeDescription = mscTypeDescription;
	}

	public String getMscVatGlType() {
		return mscVatGlType;
	}

	public void setMscVatGlType(String mscVatGlType) {
		this.mscVatGlType = mscVatGlType;
	}

	public String getMscVatglAccountNumber() {
		return mscVatglAccountNumber;
	}

	public void setMscVatglAccountNumber(String mscVatglAccountNumber) {
		this.mscVatglAccountNumber = mscVatglAccountNumber;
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
	
}
