package ams.cms.api.model;

import java.util.Date;

public class PointsAccountStatementResponse
{
	
	private String txnMode;
	private String transactionStatus;
	private String points;
	private String transactionType;
	private String transactionDate;
	private String transactionId;
	private String pointstype;
	private String pointsdescr;
	private String entityInfo;
	
	public String getTxnMode() {
		return txnMode;
	}
	public void setTxnMode(String txnMode) {
		this.txnMode = txnMode;
	}
	public String getTransactionStatus() {
		return transactionStatus;
	}
	public void setTransactionStatus(String transactionStatus) {
		this.transactionStatus = transactionStatus;
	}
	public String getPoints() {
		return points;
	}
	public void setPoints(String points) {
		this.points = points;
	}
	public String getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public String getPointstype() {
		return pointstype;
	}
	public void setPointstype(String pointstype) {
		this.pointstype = pointstype;
	}
	public String getPointsdescr() {
		return pointsdescr;
	}
	public void setPointsdescr(String pointsdescr) {
		this.pointsdescr = pointsdescr;
	}
	public String getEntityInfo() {
		return entityInfo;
	}
	public void setEntityInfo(String entityInfo) {
		this.entityInfo = entityInfo;
	}
	

	
}
