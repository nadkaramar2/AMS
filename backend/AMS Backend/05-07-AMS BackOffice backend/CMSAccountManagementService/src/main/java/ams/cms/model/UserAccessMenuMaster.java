package ams.cms.model;



import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "user_access_menu")
public class UserAccessMenuMaster 
{	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	
	private String strID;
	@Column(name = "menu_id")
	private String strMenuId;
	
	@Column(name = "menu_name")
	private String strMenuName;
	
	@Column(name = "user_id")
	private String strUserId;
	
	@Column(name = "menu_role_id")
	private String strMenuRoleId;
	
	@Column(name = "parent_menu_id")
	private String strparentMenuId;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@Transient
	private String strParentMenu;
	
	@Transient
	private String strMenuDescription;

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

	public String getStrUserId() {
		return strUserId;
	}

	public void setStrUserId(String strUserId) {
		this.strUserId = strUserId;
	}

	public String getStrMenuRoleId() {
		return strMenuRoleId;
	}

	public void setStrMenuRoleId(String strMenuRoleId) {
		this.strMenuRoleId = strMenuRoleId;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public String getStrparentMenuId() {
		return strparentMenuId;
	}

	public void setStrparentMenuId(String strparentMenuId) {
		this.strparentMenuId = strparentMenuId;
	}

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

	public String getStrParentMenu() {
		return strParentMenu;
	}

	public void setStrParentMenu(String strParentMenu) {
		this.strParentMenu = strParentMenu;
	}

	public String getStrMenuDescription() {
		return strMenuDescription;
	}

	public void setStrMenuDescription(String strMenuDescription) {
		this.strMenuDescription = strMenuDescription;
	}
	
	}
