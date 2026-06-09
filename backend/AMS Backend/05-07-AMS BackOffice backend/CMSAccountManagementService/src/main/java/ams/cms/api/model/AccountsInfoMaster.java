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
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@JsonAutoDetect
@Entity
@DynamicUpdate
@Table(name = "accounts_info_master")
public class AccountsInfoMaster implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strId;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "cust_id")
	private String custId;
	
	@Column(name = "account_type")
	private String accountType;
	
	@Column(name = "account_number")
	private String accountNumber;
	
	@Column(name = "is_gl_account")
	private String isGlAccount = "N";
	
	@Column(name = "tran_type")
	private String tranType;
	
	@Column(name = "first_credit_tran_type")
	private String firstCreditTranType;
	
	@Column(name = "first_debit_tran_type")
	private String firstDebitTranType;
	
	@Column(name = "total_credit_txn_counts")
	private Integer totalCreditTxnCounts = 0;
	
	@Column(name = "total_debit_txn_counts")
	private Integer totalDebitTxnCounts = 0;
	
	@Column(name = "total_settled_txn_count")
	private Integer totalSettledTxnCount = 0;
	
	@Column(name = "closing_balance")
	private BigDecimal closingBalance = new BigDecimal("0.00");
	
	@Column(name = "first_credit_amount")
	private BigDecimal firstCreditAmount = new BigDecimal("0.00");
	
	@Column(name = "last_credit_amount")
	private BigDecimal lastCreditAmount = new BigDecimal("0.00");
	
	@Column(name = "first_debit_amount")
	private BigDecimal firstDebitAmount = new BigDecimal("0.00");
	
	@Column(name = "last_debit_amount")
	private BigDecimal lastDebitAmount = new BigDecimal("0.00");
	
	@Column(name = "total_credit_txn_amounts")
	private BigDecimal totalCreditTxnAmounts = new BigDecimal("0.00");
	
	@Column(name = "total_debit_txn_amounts")
	private BigDecimal totalDebitTxnAmounts = new BigDecimal("0.00");
	
	@Column(name = "total_settled_amount")
	private BigDecimal totalSettledAmount = new BigDecimal("0.00");
	
	// Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024 -Start.
	@Column(name = "total_collected_balance")
	private BigDecimal totalCollectedBalance = new BigDecimal("0.00");
	
	@Column(name = "total_txn_balance")
	private BigDecimal totalTxnBalance = new BigDecimal("0.00");
	
	@Column(name = "last_debit_tran_type")
	private String lastDebitTranType;
	
	@Column(name = "last_credit_tran_type")
	private String lastCreditTranType;
	
	@Column(name = "total_hold_balance")
	private BigDecimal totalHoldBalance = new BigDecimal("0.00");
	// Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024 -End.
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "account_opened_date")
	private Date accountOpenedDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "first_credit_date")
	private Date firstCreditDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "last_credit_date")
	private Date lastCreditDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "first_debit_date")
	private Date firstDebitDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "last_debit_date")
	private Date lastDebitDate;
	
	@Column(name = "account_status")
	private String accountStatus = "A";
	
	@Column(name = "dormant_status")
	private String dormantStatus;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "dormant_date")
	private Date dormantDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "created_date")
	private Date createdDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "updated_date")
	private Date updatedDate;
	
	@Transient
	private String txnAmount;
	
	@Transient
	private String tranMode;
	
	@Transient
	private double strTotalCount;
	
	@Transient
	private String accountName;

	public String getStrId() {
		return strId;
	}

	public void setStrId(String strId) {
		this.strId = strId;
	}

	public String getParticipantId() {
		return participantId;
	}

	public void setParticipantId(String participantId) {
		this.participantId = participantId;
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

	public String getIsGlAccount() {
		return isGlAccount;
	}

	public void setIsGlAccount(String isGlAccount) {
		this.isGlAccount = isGlAccount;
	}

	public String getTranType() {
		return tranType;
	}

	public void setTranType(String tranType) {
		this.tranType = tranType;
	}

	public Integer getTotalCreditTxnCounts() {
		return totalCreditTxnCounts;
	}

	public void setTotalCreditTxnCounts(Integer totalCreditTxnCounts) {
		this.totalCreditTxnCounts = totalCreditTxnCounts;
	}

	public Integer getTotalDebitTxnCounts() {
		return totalDebitTxnCounts;
	}

	public void setTotalDebitTxnCounts(Integer totalDebitTxnCounts) {
		this.totalDebitTxnCounts = totalDebitTxnCounts;
	}

	public BigDecimal getClosingBalance() {
		return closingBalance;
	}

	public void setClosingBalance(BigDecimal closingBalance) {
		this.closingBalance = closingBalance;
	}

	public BigDecimal getFirstCreditAmount() {
		return firstCreditAmount;
	}
	public void setFirstCreditAmount(BigDecimal firstCreditAmount) {
		this.firstCreditAmount = firstCreditAmount;
	}	

	public BigDecimal getLastCreditAmount() {
		return lastCreditAmount;
	}

	public void setLastCreditAmount(BigDecimal lastCreditAmount) {
		this.lastCreditAmount = lastCreditAmount;
	}

	public BigDecimal getFirstDebitAmount() {
		return firstDebitAmount;
	}

	public void setFirstDebitAmount(BigDecimal firstDebitAmount) {
		this.firstDebitAmount = firstDebitAmount;
	}

	public BigDecimal getLastDebitAmount() {
		return lastDebitAmount;
	}

	public void setLastDebitAmount(BigDecimal lastDebitAmount) {
		this.lastDebitAmount = lastDebitAmount;
	}

	public BigDecimal getTotalCreditTxnAmounts() {
		return totalCreditTxnAmounts;
	}

	public void setTotalCreditTxnAmounts(BigDecimal totalCreditTxnAmounts) {
		this.totalCreditTxnAmounts = totalCreditTxnAmounts;
	}

	public BigDecimal getTotalDebitTxnAmounts() {
		return totalDebitTxnAmounts;
	}

	public void setTotalDebitTxnAmounts(BigDecimal totalDebitTxnAmounts) {
		this.totalDebitTxnAmounts = totalDebitTxnAmounts;
	}

	public Date getAccountOpenedDate() {
		return accountOpenedDate;
	}

	public void setAccountOpenedDate(Date accountOpenedDate) {
		this.accountOpenedDate = accountOpenedDate;
	}

	public Date getFirstCreditDate() {
		return firstCreditDate;
	}

	public void setFirstCreditDate(Date firstCreditDate) {
		this.firstCreditDate = firstCreditDate;
	}

	public Date getLastCreditDate() {
		return lastCreditDate;
	}

	public void setLastCreditDate(Date lastCreditDate) {
		this.lastCreditDate = lastCreditDate;
	}

	public Date getFirstDebitDate() {
		return firstDebitDate;
	}

	public void setFirstDebitDate(Date firstDebitDate) {
		this.firstDebitDate = firstDebitDate;
	}

	public Date getLastDebitDate() {
		return lastDebitDate;
	}

	public void setLastDebitDate(Date lastDebitDate) {
		this.lastDebitDate = lastDebitDate;
	}

	public String getTxnAmount() {
		return txnAmount;
	}

	public void setTxnAmount(String txnAmount) {
		this.txnAmount = txnAmount;
	}

	public String getTranMode() {
		return tranMode;
	}

	public void setTranMode(String tranMode) {
		this.tranMode = tranMode;
	}

	public String getFirstCreditTranType() {
		return firstCreditTranType;
	}

	public void setFirstCreditTranType(String firstCreditTranType) {
		this.firstCreditTranType = firstCreditTranType;
	}

	public String getFirstDebitTranType() {
		return firstDebitTranType;
	}

	public void setFirstDebitTranType(String firstDebitTranType) {
		this.firstDebitTranType = firstDebitTranType;
	}

	public Integer getTotalSettledTxnCount() {
		return totalSettledTxnCount;
	}

	public void setTotalSettledTxnCount(Integer totalSettledTxnCount) {
		this.totalSettledTxnCount = totalSettledTxnCount;
	}

	public BigDecimal getTotalSettledAmount() {
		return totalSettledAmount;
	}

	public void setTotalSettledAmount(BigDecimal totalSettledAmount) {
		this.totalSettledAmount = totalSettledAmount;
	}

	public String getAccountStatus() {
		return accountStatus;
	}

	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}

	public String getDormantStatus() {
		return dormantStatus;
	}

	public void setDormantStatus(String dormantStatus) {
		this.dormantStatus = dormantStatus;
	}

	public Date getDormantDate() {
		return dormantDate;
	}

	public void setDormantDate(Date dormantDate) {
		this.dormantDate = dormantDate;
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

	public BigDecimal getTotalCollectedBalance() {
		return totalCollectedBalance;
	}

	public void setTotalCollectedBalance(BigDecimal totalCollectedBalance) {
		this.totalCollectedBalance = totalCollectedBalance;
	}

	public BigDecimal getTotalTxnBalance() {
		return totalTxnBalance;
	}

	public void setTotalTxnBalance(BigDecimal totalTxnBalance) {
		this.totalTxnBalance = totalTxnBalance;
	}

	public String getLastDebitTranType() {
		return lastDebitTranType;
	}

	public void setLastDebitTranType(String lastDebitTranType) {
		this.lastDebitTranType = lastDebitTranType;
	}

	public String getLastCreditTranType() {
		return lastCreditTranType;
	}

	public void setLastCreditTranType(String lastCreditTranType) {
		this.lastCreditTranType = lastCreditTranType;
	}
	
	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	
	public BigDecimal getTotalHoldBalance() {
		return totalHoldBalance;
	}

	public void setTotalHoldBalance(BigDecimal totalHoldBalance) {
		this.totalHoldBalance = totalHoldBalance;
	}
	
	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("AccountsInfoMaster [strId=").append(strId).append(", participantId=").append(participantId)
				.append(", strCustId=").append(custId).append(", accountType=").append(accountType)
				.append(", accountNumber=").append(accountNumber).append(", isGlAccount=").append(isGlAccount)
				.append(", tranType=").append(tranType).append(", firstCreditTranType=").append(firstCreditTranType)
				.append(", firstDebitTranType=").append(firstDebitTranType).append(", totalCreditTxnCounts=")
				.append(totalCreditTxnCounts).append(", totalDebitTxnCounts=").append(totalDebitTxnCounts)
				.append(", totalSettledTxnCount=").append(totalSettledTxnCount).append(", closingBalance=")
				.append(closingBalance).append(", firstCreditAmount=").append(firstCreditAmount)
				.append(", lastCreditAmount=").append(lastCreditAmount).append(", firstDebitAmount=")
				.append(firstDebitAmount).append(", lastDebitAmount=").append(lastDebitAmount)
				.append(", totalCreditTxnAmounts=").append(totalCreditTxnAmounts).append(", totalDebitTxnAmounts=")
				.append(totalDebitTxnAmounts).append(", totalSettledAmount=").append(totalSettledAmount)
				.append(", totalCollectedBalance=").append(totalCollectedBalance).append(", totalTxnBalance=")
				.append(totalTxnBalance).append(", lastDebitTranType=").append(lastDebitTranType)
				.append(", lastCreditTranType=").append(lastCreditTranType).append(", accountOpenedDate=")
				.append(accountOpenedDate).append(", firstCreditDate=").append(firstCreditDate)
				.append(", lastCreditDate=").append(lastCreditDate).append(", firstDebitDate=").append(firstDebitDate)
				.append(", lastDebitDate=").append(lastDebitDate).append(", accountStatus=").append(accountStatus)
				.append(", dormantStatus=").append(dormantStatus).append(", dormantDate=").append(dormantDate)
				.append(", createdDate=").append(createdDate).append(", updatedDate=").append(updatedDate)
				.append(", txnAmount=").append(txnAmount).append(", tranMode=").append(tranMode).append("]");
		return builder.toString();
	}

		
}
