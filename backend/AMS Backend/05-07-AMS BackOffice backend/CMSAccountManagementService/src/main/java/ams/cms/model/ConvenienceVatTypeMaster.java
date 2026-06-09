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
@Table(name = "convenience_vat_type_master")
public class ConvenienceVatTypeMaster 
{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "convenience_vat_type")
	private String convenienceVatType;
	
	@Column(name = "description")
	private String convenienceVatTypeDescription;
	
	@Column (name = "convenience_vat_gl_type")
	private String convenienceVatGlType;
	
	@Column(name = "convenience_vat_gl_account_number")
	private String convenienceVatglAccountNumber;
	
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

	public String getConvenienceVatType() {
		return convenienceVatType;
	}

	public void setConvenienceVatType(String convenienceVatType) {
		this.convenienceVatType = convenienceVatType;
	}

	public String getConvenienceVatTypeDescription() {
		return convenienceVatTypeDescription;
	}

	public void setConvenienceVatTypeDescription(String convenienceVatTypeDescription) {
		this.convenienceVatTypeDescription = convenienceVatTypeDescription;
	}

	public String getConvenienceVatGlType() {
		return convenienceVatGlType;
	}

	public void setConvenienceVatGlType(String convenienceVatGlType) {
		this.convenienceVatGlType = convenienceVatGlType;
	}

	public String getConvenienceVatglAccountNumber() {
		return convenienceVatglAccountNumber;
	}

	public void setConvenienceVatglAccountNumber(String convenienceVatglAccountNumber) {
		this.convenienceVatglAccountNumber = convenienceVatglAccountNumber;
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
