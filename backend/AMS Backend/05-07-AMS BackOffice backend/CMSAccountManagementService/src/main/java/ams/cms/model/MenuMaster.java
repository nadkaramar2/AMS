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

@Entity
@Table(name = "menu_master")
public class MenuMaster implements Serializable{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "menu_id")
	private String strMenuId;
	
	@Column(name = "menu_name")
	private String strMenuName;
	
	@Column(name = "menu_description")
	private String strMenuDescription;
	
	@Column(name = "parent_menu_id")
	private String strParentMenuId;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@Transient
	private String strParticipantId;
	
	@Transient
	private String strRoleId;
	
	@Transient
	private String strRoleName;
	
	@Transient
	private String strUserId;
	
	@Transient
	private String strUserName;
	
	@Transient
	private String strMenuConfigId;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrMenuId() {
		return strMenuId;
	}

	public void setStrMenuId(String strMenuId) {
		this.strMenuId = strMenuId;
	}

	public String getStrMenuName() {
		return strMenuName;
	}

	public void setStrMenuName(String strMenuName) {
		this.strMenuName = strMenuName;
	}

	public String getStrMenuDescription() {
		return strMenuDescription;
	}

	public void setStrMenuDescription(String strMenuDescription) {
		this.strMenuDescription = strMenuDescription;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStrRoleId() {
		return strRoleId;
	}

	public void setStrRoleId(String strRoleId) {
		this.strRoleId = strRoleId;
	}

	public String getStrRoleName() {
		return strRoleName;
	}

	public void setStrRoleName(String strRoleName) {
		this.strRoleName = strRoleName;
	}

	public String getStrUserId() {
		return strUserId;
	}

	public void setStrUserId(String strUserId) {
		this.strUserId = strUserId;
	}

	public String getStrUserName() {
		return strUserName;
	}

	public void setStrUserName(String strUserName) {
		this.strUserName = strUserName;
	}

	public String getStrMenuConfigId() {
		return strMenuConfigId;
	}

	public void setStrMenuConfigId(String strMenuConfigId) {
		this.strMenuConfigId = strMenuConfigId;
	}

	public String getStrParentMenuId() {
		return strParentMenuId;
	}

	public void setStrParentMenuId(String strParentMenuId) {
		this.strParentMenuId = strParentMenuId;
	}

	
}
