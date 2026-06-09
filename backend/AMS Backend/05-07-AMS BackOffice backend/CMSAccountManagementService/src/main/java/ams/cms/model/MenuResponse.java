package ams.cms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class MenuResponse implements Serializable {
	
	private String parentMenuId;
	private String parentMenuName;
	private List<UserAccessMenuMaster> userMenuList = new ArrayList<UserAccessMenuMaster>();
	private UserAccessMenuMaster userAccessMenuMaster;
	
	public UserAccessMenuMaster getUserAccessMenuMaster() {
		return userAccessMenuMaster;
	}
	public void setUserAccessMenuMaster(UserAccessMenuMaster userAccessMenuMaster) {
		this.userAccessMenuMaster = userAccessMenuMaster;
	}
	public String getParentMenuId() {
		return parentMenuId;
	}
	public void setParentMenuId(String parentMenuId) {
		this.parentMenuId = parentMenuId;
	}
	public String getParentMenuName() {
		return parentMenuName;
	}
	public void setParentMenuName(String parentMenuName) {
		this.parentMenuName = parentMenuName;
	}
	public List<UserAccessMenuMaster> getUserMenuList() {
		return userMenuList;
	}
	public void setUserMenuList(List<UserAccessMenuMaster> userMenuList) {
		this.userMenuList = userMenuList;
	}
	
	

}
