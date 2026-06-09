package ams.cms.api.request;

import java.io.Serializable;

public class DashboardRequest implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	String fromDate;
	String toDate;
	String txnTypeKeyword;
	String participantId;
	
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getTxnTypeKeyword() {
		return txnTypeKeyword;
	}
	public void setTxnTypeKeyword(String txnTypeKeyword) {
		this.txnTypeKeyword = txnTypeKeyword;
	}
	public String getParticipantId() {
		return participantId;
	}
	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}
	
}
