package ams.cms.api.model;

import java.io.Serializable;

public class AccountTypeMaster implements Serializable 
{
	private static final long serialVersionUID = 1L;
	private String strAccountType;
	
	public String getStrAccountType() {
		return strAccountType;
	}
	public void setStrAccountType(String strAccountType) {
		this.strAccountType = strAccountType;
	}
}
