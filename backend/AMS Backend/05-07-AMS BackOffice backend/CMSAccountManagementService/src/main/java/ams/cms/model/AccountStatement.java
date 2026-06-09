package ams.cms.model;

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

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "account_statement")
public class AccountStatement implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "account_number")
	private String strAccountNumber;
	
	@Column(name = "account_type")
	private String strAccountType;
	
	@Column(name = "closing_balance")
	private BigDecimal strClosingBalance = new BigDecimal("0.00") ;
	
	@Column(name = "is_gl_type")
	private String strIsGLType;
	
	@Column(name = "transaction_amount")
	private BigDecimal strTransactionAmount = new BigDecimal("0.00") ;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss.SSS")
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
	
	@Transient
	private Double transactionAmount;
	
	@Transient
	private String fromDate;
	
	@Transient
	private String toDate;
	
	@Transient
	private String strTransactionDetails;
	
	@Transient
	private String strTransactionDate;
	
	@Transient
	private String strTranMode;
	
	@Transient
	private String strAccountHolderName;
	
	@Transient
	private String strTranType;
	
	@Transient
	private String strTxnDate;
	
	@Transient
	private String strTxnTime;
	
	@Transient
	private Double strTotalCount;
	
	@Transient
	private Double dailyAssignCummulativelimit;
	
	@Transient
	private Double availabledailyCummulativelimit;
	
	@Transient
	private Double assignCummulativeBalance;
	
	@Transient
	private String strActiveTier;
	
	@Transient
	private String tableName;
	
	@Transient
	private String accountNumber;
	
	@Transient
	private BigDecimal txnAmount = BigDecimal.ZERO;
	
	@Transient
	private String txnMode;
	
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

	public String getStrIsGLType() {
		return strIsGLType;
	}

	public void setStrIsGLType(String strIsGLType) {
		this.strIsGLType = strIsGLType;
	}

	public BigDecimal getStrClosingBalance() {
		return strClosingBalance;
	}

	public void setStrClosingBalance(BigDecimal strClosingBalance) {
		this.strClosingBalance = strClosingBalance;
	}

	public BigDecimal getStrTransactionAmount() {
		return strTransactionAmount;
	}

	public void setStrTransactionAmount(BigDecimal strTransactionAmount) {
		this.strTransactionAmount = strTransactionAmount;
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

	public String getStrTransactionDetails() {
		return strTransactionDetails;
	}

	public void setStrTransactionDetails(String strTransactionDetails) {
		this.strTransactionDetails = strTransactionDetails;
	}

	public String getStrTransactionDate() {
		return strTransactionDate;
	}

	public void setStrTransactionDate(String strTransactionDate) {
		this.strTransactionDate = strTransactionDate;
	}

	public String getStrTranMode() {
		return strTranMode;
	}

	public void setStrTranMode(String strTranMode) {
		this.strTranMode = strTranMode;
	}

	public String getStrAccountHolderName() {
		return strAccountHolderName;
	}

	public void setStrAccountHolderName(String strAccountHolderName) {
		this.strAccountHolderName = strAccountHolderName;
	}

	public String getStrTranType() {
		return strTranType;
	}

	public void setStrTranType(String strTranType) {
		this.strTranType = strTranType;
	}

	public Double getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(Double transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public String getStrTxnDate() {
		return strTxnDate;
	}

	public void setStrTxnDate(String strTxnDate) {
		this.strTxnDate = strTxnDate;
	}

	public String getStrTxnTime() {
		return strTxnTime;
	}

	public void setStrTxnTime(String strTxnTime) {
		this.strTxnTime = strTxnTime;
	}

	public Double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(Double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	public Double getDailyAssignCummulativelimit() {
		return dailyAssignCummulativelimit;
	}

	public void setDailyAssignCummulativelimit(Double dailyAssignCummulativelimit) {
		this.dailyAssignCummulativelimit = dailyAssignCummulativelimit;
	}

	public Double getAvailabledailyCummulativelimit() {
		return availabledailyCummulativelimit;
	}

	public void setAvailabledailyCummulativelimit(Double availabledailyCummulativelimit) {
		this.availabledailyCummulativelimit = availabledailyCummulativelimit;
	}

	public Double getAssignCummulativeBalance() {
		return assignCummulativeBalance;
	}

	public void setAssignCummulativeBalance(Double assignCummulativeBalance) {
		this.assignCummulativeBalance = assignCummulativeBalance;
	}

	public String getStrActiveTier() {
		return strActiveTier;
	}

	public void setStrActiveTier(String strActiveTier) {
		this.strActiveTier = strActiveTier;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public BigDecimal getTxnAmount() {
		return txnAmount;
	}

	public void setTxnAmount(BigDecimal txnAmount) {
		this.txnAmount = txnAmount;
	}

	public String getTxnMode() {
		return txnMode;
	}

	public void setTxnMode(String txnMode) {
		this.txnMode = txnMode;
	}
}
