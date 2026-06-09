package ams.cms.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "role_master")
public class RoleMaster implements Serializable
{
	
private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strId;
	
	@Column(name = "role_id")
	private String strRoleId;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "description")
	private String strDescription;
	
	@Column(name = "role_name")
	private String strRoleName;
	
	@Column(name = "menu_config_id")
	private String strMenuConfigId;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "created_date")
	private String strCreatedDate;
	
	//crated new 
	@Transient
	private String strFromDate;
	
	@Transient
	private String strToDate;
	//crated new 
	
	
	
	public String getStrId() {
		return strId;
	}

	public String getStrFromDate() {
		return strFromDate;
	}

	public void setStrFromDate(String strFromDate) {
		this.strFromDate = strFromDate;
	}

	public String getStrToDate() {
		return strToDate;
	}

	public void setStrToDate(String strToDate) {
		this.strToDate = strToDate;
	}

	public void setStrId(String strId) {
		this.strId = strId;
	}

	public String getStrRoleId() {
		return strRoleId;
	}

	public void setStrRoleId(String strRoleId) {
		this.strRoleId = strRoleId;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStrDescription() {
		return strDescription;
	}

	public void setStrDescription(String strDescription) {
		this.strDescription = strDescription;
	}

	public String getStrRoleName() {
		return strRoleName;
	}

	public void setStrRoleName(String strRoleName) {
		this.strRoleName = strRoleName;
	}

	public String getStrMenuConfigId() {
		return strMenuConfigId;
	}

	public void setStrMenuConfigId(String strMenuConfigId) {
		this.strMenuConfigId = strMenuConfigId;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public String getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(String strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}
	
}
