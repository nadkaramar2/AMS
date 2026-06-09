package ams.cms.api.request;

import java.io.Serializable;


import ams.cms.api.response.CustomerInfo;

public class OnBoardingRequest implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private CustomerInfo customerInfo;
	private String cid;
	private String bid;
	private String mccCode;
	private String accountType;	
	
	private String redemptionAccountType;
	private String rewardPointAccountType;

	public String getCid() {
		return cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public CustomerInfo getCustomerInfo() {
		return customerInfo;
	}
	public void setCustomerInfo(CustomerInfo customerInfo) {
		this.customerInfo = customerInfo;
	}
	public String getBid() {
		return bid;
	}
	public void setBid(String bid) {
		this.bid = bid;
	}
	public String getRedemptionAccountType() {
		return redemptionAccountType;
	}
	public void setRedemptionAccountType(String redemptionAccountType) {
		this.redemptionAccountType = redemptionAccountType;
	}
	public String getRewardPointAccountType() {
		return rewardPointAccountType;
	}
	public void setRewardPointAccountType(String rewardPointAccountType) {
		this.rewardPointAccountType = rewardPointAccountType;
	}
	public String getMccCode() {
		return mccCode;
	}
	public void setMccCode(String mccCode) {
		this.mccCode = mccCode;
	}
}
