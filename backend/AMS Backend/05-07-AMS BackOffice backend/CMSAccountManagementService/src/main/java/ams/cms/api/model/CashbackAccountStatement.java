package ams.cms.api.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.DynamicUpdate;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@Entity
@DynamicUpdate
@Table(name = "cashback_account_statement")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CashbackAccountStatement implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strId;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "cust_id")
	private String custId;
	
	@Column(name = "cid")
	private String cid;
	
	@Column(name = "account_number")
	private String strAccountNumber;
	
	@Column(name = "account_type")
	private String strAccountType;
	
	@Column(name = "total_cashback")
	private BigDecimal totalCashback = new BigDecimal("0.00");
	
	@Column(name = "is_gl_type")
	private String strIsGLType;
	
	@Column(name = "cashback")
	private BigDecimal cashback = new BigDecimal("0.00");	
	
	@Column(name = "transaction_date")
	private Date transactionDate;
	
	@Column(name = "naration")
	private String strNaration;
	
	@Column(name = "transaction_id")
	private String strTransactionID;
	
	@Column(name = "txn_type")
	private String strTransactionType;	
	
	@Column(name = "txn_mode")
	private String strTransactionMode;
	
	@Column(name = "entity_info")
	private String entityInfo;
	
	@Transient
	private String fromDate;
	
	@Transient
	private String toDate;
	
	@Transient
	private String totalFinalcashback;
	
	@Transient
	private String pageSize; //LIMIT
	
	@Transient
	private String pageNumber; //This is for OFFSET value
	
	@Transient
	private String totalCount; 
	
	@Transient
	private Double strTotalCount;

	public String getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(String totalCount) {
		this.totalCount = totalCount;
	}

	public String getEntityInfo() {
		return entityInfo;
	}

	public void setEntityInfo(String entityInfo) {
		this.entityInfo = entityInfo;
	}
	
	public String getTotalFinalcashback() {
		return totalFinalcashback;
	}

	public void setTotalFinalcashback(String totalFinalcashback) {
		this.totalFinalcashback = totalFinalcashback;
	}

	public String getPageSize() {
		return pageSize;
	}

	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	public String getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(String pageNumber) {
		this.pageNumber = pageNumber;
	}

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

	public String getStrId() {
		return strId;
	}

	public void setStrId(String strId) {
		this.strId = strId;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStrAccountNumber() {
		return strAccountNumber;
	}

	public void setStrAccountNumber(String strAccountNumber) {
		this.strAccountNumber = strAccountNumber;
	}

	public String getStrAccountType() {
		return strAccountType;
	}

	public void setStrAccountType(String strAccountType) {
		this.strAccountType = strAccountType;
	}


	public BigDecimal getTotalCashback() {
		return totalCashback;
	}

	public void setTotalCashback(BigDecimal totalCashback) {
		this.totalCashback = totalCashback;
	}

	public BigDecimal getCashback() {
		return cashback;
	}

	public void setCashback(BigDecimal cashback) {
		this.cashback = cashback;
	}

	public String getStrIsGLType() {
		return strIsGLType;
	}

	public void setStrIsGLType(String strIsGLType) {
		this.strIsGLType = strIsGLType;
	}

	public Date getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getStrNaration() {
		return strNaration;
	}

	public void setStrNaration(String strNaration) {
		this.strNaration = strNaration;
	}

	public String getStrTransactionID() {
		return strTransactionID;
	}

	public void setStrTransactionID(String strTransactionID) {
		this.strTransactionID = strTransactionID;
	}

	public String getStrTransactionType() {
		return strTransactionType;
	}

	public void setStrTransactionType(String strTransactionType) {
		this.strTransactionType = strTransactionType;
	}

	public String getStrTransactionMode() {
		return strTransactionMode;
	}

	public void setStrTransactionMode(String strTransactionMode) {
		this.strTransactionMode = strTransactionMode;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
		
	}

	public Double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(Double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}		
}
