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
@Table(name = "response_code_participant_wise_master")
public class ResponseCodeMaster 
{
private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "resp_code")
	private String strRespCode;
	
	@Column(name = "linked_resp_code")
	private String strLinkedRespCode;
	
	@Column(name = "is_third_party_based_resp_code")
	private String strThirdParty;
	
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@Column(name = "created_by")
	private String strCreatedBy;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStrRespCode() {
		return strRespCode;
	}

	public void setStrRespCode(String strRespCode) {
		this.strRespCode = strRespCode;
	}

	public String getStrLinkedRespCode() {
		return strLinkedRespCode;
	}

	public void setStrLinkedRespCode(String strLinkedRespCode) {
		this.strLinkedRespCode = strLinkedRespCode;
	}

	public String getStrThirdParty() {
		return strThirdParty;
	}

	public void setStrThirdParty(String strThirdParty) {
		this.strThirdParty = strThirdParty;
	}

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}
}
