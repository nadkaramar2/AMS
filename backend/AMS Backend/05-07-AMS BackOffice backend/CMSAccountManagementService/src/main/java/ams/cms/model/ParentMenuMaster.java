package ams.cms.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "parent_menu_master")
public class ParentMenuMaster implements Serializable{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "menu_name")
	private String strParentMenuName;
	
	@Column(name = "description")
	private String strMenuNameDesc;
	
	@Column(name = "parentmenu_id")
	private String strMenuId;
	
	@Column(name = "status")
	private String strStatus;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "created_date")
	private String strCreatedDate;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrMenuNameDesc() {
		return strMenuNameDesc;
	}

	public void setStrMenuNameDesc(String strMenuNameDesc) {
		this.strMenuNameDesc = strMenuNameDesc;
	}

	public String getStrMenuId() {
		return strMenuId;
	}

	public void setStrMenuId(String strMenuId) {
		this.strMenuId = strMenuId;
	}

	public String getStrStatus() {
		return strStatus;
	}

	public void setStrStatus(String strStatus) {
		this.strStatus = strStatus;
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

	public String getStrParentMenuName() {
		return strParentMenuName;
	}

	public void setStrParentMenuName(String strParentMenuName) {
		this.strParentMenuName = strParentMenuName;
	}
	
}
