package ams.cms.api.model;

import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@Entity
@Table(name = "reward_point_account_statement")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RewardPointAccountStatement 
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "account_number")
	private String accountNumber;
	
	@Column(name = "account_type")
	private String accountType;
	
	@Column(name = "points")
//	private String points;
	private BigInteger points = new BigInteger("0");
	
	@Column(name = "is_gl_type")
	private String isGLType;
	
	@Column(name = "total_available_points")
//	private String totalAvailablePoints;
	private BigInteger totalAvailablePoints = new BigInteger("0");
	
	@Column(name = "transaction_date")
	private Date transactionDate;
	
	@Column(name = "naration")
	private String naration;
	
	@Column(name = "transaction_id")
	private String transactionId;
	
	@Column(name = "txn_type")
	private String transactionType;
	
	@Column(name = "txn_mode")
	private String transactionMode;
	
	@Column(name = "points_type")
	private String pointsType;
	
	@Column(name = "points_descr")
	private String pointsDescr;
	
	@Column(name = "entity_info")
	private String entityInfo;
	
	@Transient
	private String fromDate;
	
	@Transient
	private double strTotalCount;
	
	@Transient
	private String totalPointBalance;
	
	@Transient
	private String toDate;
	
	@Transient
	private String custId;
	
	@Transient
	private String cid;
	
	@Transient
	private String pageSize; //LIMIT
	
	@Transient
	private String pageNumber; //This is for OFFSET value
	
	@Transient
	private String totalCount; 
	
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

	public String getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(String totalCount) {
		this.totalCount = totalCount;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPointsType() {
		return pointsType;
	}

	public void setPointsType(String pointsType) {
		this.pointsType = pointsType;
	}

	public String getPointsDescr() {
		return pointsDescr;
	}

	public void setPointsDescr(String pointsDescr) {
		this.pointsDescr = pointsDescr;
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

	public String getTotalPointBalance() {
		return totalPointBalance;
	}

	public void setTotalPointBalance(String totalPointBalance) {
		this.totalPointBalance = totalPointBalance;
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

	public String getParticipantId() {
		return participantId;
	}

	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public BigInteger getPoints() {
		return points;
	}

	public void setPoints(BigInteger points) {
		this.points = points;
	}

	public void setTotalAvailablePoints(BigInteger totalAvailablePoints) {
		this.totalAvailablePoints = totalAvailablePoints;
	}

	public String getIsGLType() {
		return isGLType;
	}

	public void setIsGLType(String isGLType) {
		this.isGLType = isGLType;
	}

	public String getNaration() {
		return naration;
	}

	public void setNaration(String naration) {
		this.naration = naration;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getTransactionMode() {
		return transactionMode;
	}

	public void setTransactionMode(String transactionMode) {
		this.transactionMode = transactionMode;
	}

	public Date getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getEntityInfo() {
		return entityInfo;
	}

	public void setEntityInfo(String entityInfo) {
		this.entityInfo = entityInfo;
	}

	public BigInteger getTotalAvailablePoints() {
		return totalAvailablePoints;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	
	
}
