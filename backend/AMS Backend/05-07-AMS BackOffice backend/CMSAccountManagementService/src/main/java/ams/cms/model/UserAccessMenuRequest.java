package ams.cms.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import ams.cms.model.MenuMaster;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class UserAccessMenuRequest 
{

	private String strRoleId;
	private String strUserId;
	private List<UserAccessMenuMaster> menuMasterList;
	private String createdBy;
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getStrRoleId() {
		return strRoleId;
	}
	public void setStrRoleId(String strRoleId) {
		this.strRoleId = strRoleId;
	}
	
	public String getStrUserId() {
		return strUserId;
	}
	public void setStrUserId(String strUserId) {
		this.strUserId = strUserId;
	}
	public List<UserAccessMenuMaster> getMenuMasterList() {
		return menuMasterList;
	}
	public void setMenuMasterList(List<UserAccessMenuMaster> menuMasterList) {
		this.menuMasterList = menuMasterList;
	}
}
