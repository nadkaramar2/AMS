package ams.cms.api.response;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class DashboardAccountTypeResponse implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String accountType;
	private Map<String, Object> accountTypeData = new HashMap<>();
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public Map<String, Object> getAccountTypeData() {
		return accountTypeData;
	}
	public void setAccountTypeData(Map<String, Object> accountTypeData) {
		this.accountTypeData = accountTypeData;
	}
}
