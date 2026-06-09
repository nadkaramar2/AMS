package ams.cms.api.model;

import java.io.Serializable;

public class TierUpdateDto implements Serializable
{
	private static final long serialVersionUID = 1L;
	public String strBvnNo;
	public String strPin;
	public String strCustId;
	public String strUpgradeTier;
	
	public String getStrBvnNo() {
		return strBvnNo;
	}
	public void setStrBvnNo(String strBvnNo) {
		this.strBvnNo = strBvnNo;
	}
	public String getStrPin() {
		return strPin;
	}
	public void setStrPin(String strPin) {
		this.strPin = strPin;
	}
	public String getStrCustId() {
		return strCustId;
	}
	public void setStrCustId(String strCustId) {
		this.strCustId = strCustId;
	}
	public String getStrUpgradeTier() {
		return strUpgradeTier;
	}
	public void setStrUpgradeTier(String strUpgradeTier) {
		this.strUpgradeTier = strUpgradeTier;
	}
}
