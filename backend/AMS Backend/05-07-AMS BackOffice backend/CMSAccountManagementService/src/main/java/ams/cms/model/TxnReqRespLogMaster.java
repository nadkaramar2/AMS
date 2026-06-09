
package ams.cms.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@JsonAutoDetect
@Entity
@Table(name = "transaction_request_response_log")
public class TxnReqRespLogMaster
{	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "montra_txn_id")
	private String montraTxnId;
	
	@Column(name = "txn_id")
	private String txnId;
	
	@Column(name = "txn_request")
	private String txnRequest;
	
	@Column(name = "txn_response")
	private String txnResponse;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "req_txn_date")
	private Date reqTxnDate;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "res_txn_date")
	private Date resTxnDate;
	
	@Transient
	private String fromDate;
	
	@Transient
	private String fromTime;
	
	@Transient
	private String toDate;
	
	@Transient
	private String toTime;
	
	@Transient
	private String reqTxnTime;
	
	@Transient
	private String resTxnTime;
	
	@Transient
	private double strTotalCount;
	
	public String getParticipantId() {
		return participantId;
	}

	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}

	public String getTxnId() {
		return txnId;
	}

	public void setTxnId(String txnId) {
		this.txnId = txnId;
	}

	public String getTxnRequest() {
		return txnRequest;
	}

	public void setTxnRequest(String txnRequest) {
		this.txnRequest = txnRequest;
	}

	public String getTxnResponse() {
		return txnResponse;
	}

	public void setTxnResponse(String txnResponse) {
		this.txnResponse = txnResponse;
	}

	public Date getReqTxnDate() {
		return reqTxnDate;
	}

	public void setReqTxnDate(Date reqTxnDate) {
		this.reqTxnDate = reqTxnDate;
	}

	public Date getResTxnDate() {
		return resTxnDate;
	}

	public String getMontraTxnId() {
		return montraTxnId;
	}

	public void setMontraTxnId(String montraTxnId) {
		this.montraTxnId = montraTxnId;
	}

	public void setResTxnDate(Date resTxnDate) {
		this.resTxnDate = resTxnDate;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getReqTxnTime() {
		return reqTxnTime;
	}

	public void setReqTxnTime(String reqTxnTime) {
		this.reqTxnTime = reqTxnTime;
	}

	public String getResTxnTime() {
		return resTxnTime;
	}

	public void setResTxnTime(String resTxnTime) {
		this.resTxnTime = resTxnTime;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

}
