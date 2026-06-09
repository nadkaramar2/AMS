package ams.cms.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class MenuListResponse
{

	private String strParticipantId;
	private String strRoleId;
	private String strRoleName;
	private String strUserId;
	private String strUserName;
	private String strMenuConfigId;
	private String strMenuName;
	
	private String strParentMenuName;
	private String strParentMenuId;
	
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

	public String getStrMenuName() {
		return strMenuName;
	}

	public void setStrMenuName(String strMenuName) {
		this.strMenuName = strMenuName;
	}

	public String getStrParentMenuName() {
		return strParentMenuName;
	}

	public void setStrParentMenuName(String strParentMenuName) {
		this.strParentMenuName = strParentMenuName;
	}

	public String getStrParentMenuId() {
		return strParentMenuId;
	}

	public void setStrParentMenuId(String strParentMenuId) {
		this.strParentMenuId = strParentMenuId;
	}

}
