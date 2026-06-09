package ams.cms.model;

public class CloseAccountMasterRequest 
{
	private String custId;
	private String strReason;
	private String markerBy;
	public String getCustId() {
		return custId;
	}
	public void setCustId(String custId) {
		this.custId = custId;
	}
	public String getStrReason() {
		return strReason;
	}
	public void setStrReason(String strReason) {
		this.strReason = strReason;
	}
	public String getMarkerBy() {
		return markerBy;
	}
	public void setMarkerBy(String markerBy) {
		this.markerBy = markerBy;
	}

}
