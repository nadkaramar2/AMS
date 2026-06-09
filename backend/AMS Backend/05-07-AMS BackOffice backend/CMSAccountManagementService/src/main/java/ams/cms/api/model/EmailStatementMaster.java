package ams.cms.api.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.DynamicUpdate;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

/**
 * 
 */
@Entity
@DynamicUpdate
@Table(name = "email_statement_request_response_master")
public class EmailStatementMaster implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "statement_request_id")
	private String StatementRequestId;
	
	@Column(name = "cid")
	private String cid;
	
	@Column(name = "bid")
	private String bid;	
	
	@Column(name = "cust_id")
	private String custId;
	
	@Column(name = "account_type")
	private String accountType;
	
	@Column(name = "account_number")
	private String  accountNumber;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "from_date")
	private Date fromDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "to_date")
	private Date toDate;
	
	@Column(name = "file_name")
	private String fileName;
	
	@Column(name = "failed_reason")
	private String failedReason;
	
	@Column(name = "email_id")
	private String emailId;
	
	@Column(name = "statement_email_status")
	private String statementEmailStatus;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "statement_emailed_date")
	private Date statementEmailedDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "statement_request_date")
	private Date statementRequestDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "created_date")
	private Date createdDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "updated_date")
	private Date updatedDate;
	
	@Transient
	private String frDate;
	
	@Transient
	private String frTime;
	
	@Transient
	private String tDate;
	
	@Transient
	private String toTime;
	
	@Transient
	private double strCount;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStatementRequestId() {
		return StatementRequestId;
	}

	public void setStatementRequestId(String statementRequestId) {
		StatementRequestId = statementRequestId;
	}

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public String getBid() {
		return bid;
	}

	public void setBid(String bid) {
		this.bid = bid;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFailedReason() {
		return failedReason;
	}

	public void setFailedReason(String failedReason) {
		this.failedReason = failedReason;
	}

	public String getStatementEmailStatus() {
		return statementEmailStatus;
	}

	public void setStatementEmailStatus(String statementEmailStatus) {
		this.statementEmailStatus = statementEmailStatus;
	}
    
	public Date getStatementEmailedDate() {
		return statementEmailedDate;
	}

	public void setStatementEmailedDate(Date statementEmailedDate) {
		this.statementEmailedDate = statementEmailedDate;
	}

	public Date getStatementRequestDate() {
		return statementRequestDate;
	}

	public void setStatementRequestDate(Date statementRequestDate) {
		this.statementRequestDate = statementRequestDate;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	
	public String getFrDate() {
		return frDate;
	}

	public void setFrDate(String frDate) {
		this.frDate = frDate;
	}

	public String getFrTime() {
		return frTime;
	}

	public void setFrTime(String frTime) {
		this.frTime = frTime;
	}

	public String gettDate() {
		return tDate;
	}

	public void settDate(String tDate) {
		this.tDate = tDate;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}
	
	public double getStrCount() {
		return strCount;
	}

	public void setStrCount(double strCount) {
		this.strCount = strCount;
	}

	@Override
	public String toString() {
		return "EmailStatementMaster [strID=" + strID + ", strParticipantId=" + strParticipantId
				+ ", StatementRequestId=" + StatementRequestId + ", cid=" + cid + ", bid=" + bid + ", custId=" + custId
				+ ", accountType=" + accountType + ", accountNumber=" + accountNumber + ", fromDate=" + fromDate
				+ ", toDate=" + toDate + ", fileName=" + fileName + ", failedReason=" + failedReason + ", emailId="
				+ emailId + ", statementEmailStatus=" + statementEmailStatus + ", statementEmailDate="
				+ statementEmailedDate + ", statementRequestDate=" + statementRequestDate + ", createdDate=" + createdDate
				+ ", updatedDate=" + updatedDate + "]";
	}
			
}