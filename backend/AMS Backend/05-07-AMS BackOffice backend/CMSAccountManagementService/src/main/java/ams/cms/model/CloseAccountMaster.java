package ams.cms.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Time;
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


@JsonAutoDetect
@Entity
@DynamicUpdate
@Table(name = "account_close_master")
public class CloseAccountMaster implements Serializable
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;	
	
	@Column(name = "transaction_id")
	private String transactionId;
	
	@Column(name = "closure_req_date")
	private Date closureReqDate;
	
	@Column(name = "closure_req_time")
	private Time closureReqTime;
	
	@Column(name = "account_type")
	private String strAccountType;
	
	@Column(name = "account_no")
	private String strAccountNumber;
	
	@Column(name = "account_holder_name")
	private String accountHolderName;
	
	@Column(name = "cust_id")
	private String strCustId;
	
	@Column(name = "current_account_balance")
//	private String currentAccountBalance;
	private BigDecimal currentAccountBalance = new BigDecimal("0.00");
	
	@Column(name = "current_account_tier")
	private String currentAccountTier;
	
	@Column(name = "closure_initiated_by")
	private String closureInitiatedBy;
	
	@Column(name = "closure_reason")
	private String closureReason;
	
	@Column(name = "maker_user_id")
	private String makerUserId;
	
	@Column(name = "cheker_user_id")
	private String chekerUserId;
	
	@Column(name = "request_status")
	private String requestStatus;
	
	@Column(name = "reason_for_rejection")
	private String reasonForRejection;
	
	@Column(name = "account_closure_rejected_date")
	private Date accountClosureRejectedDate;
	
	@Column(name = "account_closure_rejected_time")
	private Time accountClosureRejectedTime;
	
	@Column(name = "account_closed_date")
	private Date accountClosedDate;
	
	@Column(name = "account_closed_time")
	private Time accountClosedTime;
	
	@Column(name = "balance_transfer_to")
	private String balanceTransferTo;
	
	@Column(name = "recipient_bank_id")
	private String recipientBankId;
	
	@Column(name = "recipient_account_type")
	private String recipientAccountType;
	
	@Column(name = "recipient_account_no")
	private String recipientAccountNo;
	
	@Column(name = "recipient_account_holder_name")
	private String recipientAccountHolderName;
	
	@Column(name = "transfer_amount")
//	private Double transferAmount;
	private BigDecimal transferAmount = new BigDecimal("0.00");
	
	@Column(name = "txn_type")
	private String txnType;

	@Transient
	private String strClosureReqDate;
	
	@Transient
	private String custPin;
	
	@Transient
	private String strCurrentTier;
	
	@Transient
	private String strBvnNumber;
	
	@Transient
	private String strTier1PassportPhotograph;
	
	@Transient
	private String strTier2PassportPhotograph;
	
	@Transient
	private String strAddressProofDocumentId;
	
	@Transient
	private String strAddressProofDocumentValue;
	
	@Transient
	private String strAddressProofImage;
	
	@Transient
	private String strIdentityProofDocumentId;
	
	@Transient
	private String strIdentityProofDocumentValue;
	
	@Transient
	private String strIdentityProofImage;
	
	@Transient
	private String strClouserReqDate;
	
	@Transient
	private String strClouserReqTime;
	
	@Transient
	private String upgradeAction;
	
	@Transient
	private String strRejectedReason;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public Date getClosureReqDate() {
		return closureReqDate;
	}

	public void setClosureReqDate(Date closureReqDate) {
		this.closureReqDate = closureReqDate;
	}

	public Time getClosureReqTime() {
		return closureReqTime;
	}

	public void setClosureReqTime(Time closureReqTime) {
		this.closureReqTime = closureReqTime;
	}

	public String getStrAccountType() {
		return strAccountType;
	}

	public void setStrAccountType(String strAccountType) {
		this.strAccountType = strAccountType;
	}


	public String getStrAccountNumber() {
		return strAccountNumber;
	}

	public void setStrAccountNumber(String strAccountNumber) {
		this.strAccountNumber = strAccountNumber;
	}

	public String getStrCurrentTier() {
		return strCurrentTier;
	}

	public void setStrCurrentTier(String strCurrentTier) {
		this.strCurrentTier = strCurrentTier;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public String getStrCustId() {
		return strCustId;
	}

	public void setStrCustId(String strCustId) {
		this.strCustId = strCustId;
	}
	public String getCurrentAccountTier() {
		return currentAccountTier;
	}

	public void setCurrentAccountTier(String currentAccountTier) {
		this.currentAccountTier = currentAccountTier;
	}

	public String getClosureInitiatedBy() {
		return closureInitiatedBy;
	}

	public void setClosureInitiatedBy(String closureInitiatedBy) {
		this.closureInitiatedBy = closureInitiatedBy;
	}

	public String getClosureReason() {
		return closureReason;
	}

	public void setClosureReason(String closureReason) {
		this.closureReason = closureReason;
	}

	public String getMakerUserId() {
		return makerUserId;
	}

	public void setMakerUserId(String makerUserId) {
		this.makerUserId = makerUserId;
	}

	public String getChekerUserId() {
		return chekerUserId;
	}

	public void setChekerUserId(String chekerUserId) {
		this.chekerUserId = chekerUserId;
	}

	public String getRequestStatus() {
		return requestStatus;
	}

	public void setRequestStatus(String requestStatus) {
		this.requestStatus = requestStatus;
	}

	public String getReasonForRejection() {
		return reasonForRejection;
	}

	public void setReasonForRejection(String reasonForRejection) {
		this.reasonForRejection = reasonForRejection;
	}

	public Date getAccountClosureRejectedDate() {
		return accountClosureRejectedDate;
	}

	public void setAccountClosureRejectedDate(Date accountClosureRejectedDate) {
		this.accountClosureRejectedDate = accountClosureRejectedDate;
	}

	public Time getAccountClosureRejectedTime() {
		return accountClosureRejectedTime;
	}

	public void setAccountClosureRejectedTime(Time accountClosureRejectedTime) {
		this.accountClosureRejectedTime = accountClosureRejectedTime;
	}

	public Date getAccountClosedDate() {
		return accountClosedDate;
	}

	public void setAccountClosedDate(Date accountClosedDate) {
		this.accountClosedDate = accountClosedDate;
	}

	public Time getAccountClosedTime() {
		return accountClosedTime;
	}

	public void setAccountClosedTime(Time accountClosedTime) {
		this.accountClosedTime = accountClosedTime;
	}

	public String getBalanceTransferTo() {
		return balanceTransferTo;
	}

	public void setBalanceTransferTo(String balanceTransferTo) {
		this.balanceTransferTo = balanceTransferTo;
	}

	public String getRecipientBankId() {
		return recipientBankId;
	}

	public void setRecipientBankId(String recipientBankId) {
		this.recipientBankId = recipientBankId;
	}

	public String getRecipientAccountType() {
		return recipientAccountType;
	}

	public void setRecipientAccountType(String recipientAccountType) {
		this.recipientAccountType = recipientAccountType;
	}

	public String getRecipientAccountNo() {
		return recipientAccountNo;
	}

	public void setRecipientAccountNo(String recipientAccountNo) {
		this.recipientAccountNo = recipientAccountNo;
	}

	public String getRecipientAccountHolderName() {
		return recipientAccountHolderName;
	}

	public void setRecipientAccountHolderName(String recipientAccountHolderName) {
		this.recipientAccountHolderName = recipientAccountHolderName;
	}

	public String getStrClosureReqDate() {
		return strClosureReqDate;
	}

	public void setStrClosureReqDate(String strClosureReqDate) {
		this.strClosureReqDate = strClosureReqDate;
	}
	
	public String getCustPin() {
		return custPin;
	}

	public void setCustPin(String custPin) {
		this.custPin = custPin;
	}	
	
	public String getStrBvnNumber() {
		return strBvnNumber;
	}

	public void setStrBvnNumber(String strBvnNumber) {
		this.strBvnNumber = strBvnNumber;
	}

	public String getStrTier1PassportPhotograph() {
		return strTier1PassportPhotograph;
	}

	public void setStrTier1PassportPhotograph(String strTier1PassportPhotograph) {
		this.strTier1PassportPhotograph = strTier1PassportPhotograph;
	}

	public String getStrTier2PassportPhotograph() {
		return strTier2PassportPhotograph;
	}

	public void setStrTier2PassportPhotograph(String strTier2PassportPhotograph) {
		this.strTier2PassportPhotograph = strTier2PassportPhotograph;
	}

	
	
	public String getStrAddressProofDocumentId() {
		return strAddressProofDocumentId;
	}

	public void setStrAddressProofDocumentId(String strAddressProofDocumentId) {
		this.strAddressProofDocumentId = strAddressProofDocumentId;
	}

	public String getStrAddressProofDocumentValue() {
		return strAddressProofDocumentValue;
	}

	public void setStrAddressProofDocumentValue(String strAddressProofDocumentValue) {
		this.strAddressProofDocumentValue = strAddressProofDocumentValue;
	}

	public String getStrAddressProofImage() {
		return strAddressProofImage;
	}

	public void setStrAddressProofImage(String strAddressProofImage) {
		this.strAddressProofImage = strAddressProofImage;
	}

	public String getStrIdentityProofDocumentId() {
		return strIdentityProofDocumentId;
	}

	public void setStrIdentityProofDocumentId(String strIdentityProofDocumentId) {
		this.strIdentityProofDocumentId = strIdentityProofDocumentId;
	}

	public String getStrIdentityProofDocumentValue() {
		return strIdentityProofDocumentValue;
	}

	public void setStrIdentityProofDocumentValue(String strIdentityProofDocumentValue) {
		this.strIdentityProofDocumentValue = strIdentityProofDocumentValue;
	}

	public String getStrIdentityProofImage() {
		return strIdentityProofImage;
	}

	public void setStrIdentityProofImage(String strIdentityProofImage) {
		this.strIdentityProofImage = strIdentityProofImage;
	}
	
	
	public String getStrClouserReqDate() {
		return strClouserReqDate;
	}

	public void setStrClouserReqDate(String strClouserReqDate) {
		this.strClouserReqDate = strClouserReqDate;
	}

	public String getStrClouserReqTime() {
		return strClouserReqTime;
	}

	public void setStrClouserReqTime(String strClouserReqTime) {
		this.strClouserReqTime = strClouserReqTime;
	}


	public String getUpgradeAction() {
		return upgradeAction;
	}

	public void setUpgradeAction(String upgradeAction) {
		this.upgradeAction = upgradeAction;
	}	
	
	public String getStrRejectedReason() {
		return strRejectedReason;
	}

	public void setStrRejectedReason(String strRejectedReason) {
		this.strRejectedReason = strRejectedReason;
	}

	public String getTxnType() {
		return txnType;
	}

	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
    	
	public BigDecimal getCurrentAccountBalance() {
		return currentAccountBalance;
	}

	public void setCurrentAccountBalance(BigDecimal currentAccountBalance) {
		this.currentAccountBalance = currentAccountBalance;
	}

	public BigDecimal getTransferAmount() {
		return transferAmount;
	}

	public void setTransferAmount(BigDecimal transferAmount) {
		this.transferAmount = transferAmount;
	}

	@Override
	public String toString() 
	{
		return "CloseAccountMaster [strID=" + strID + ", transactionId=" + transactionId + ", closureReqDate="
				+ closureReqDate + ", closureReqTime=" + closureReqTime + ", strAccountType=" + strAccountType
				+ ", accountNo=" + strAccountNumber + ", accountHolderName=" + accountHolderName + ", strCustId=" + strCustId
				+ ", currentAccountBalance=" + currentAccountBalance + ", currentAccountTier=" + currentAccountTier
				+ ", closureInitiatedBy=" + closureInitiatedBy + ", closureReason=" + closureReason + ", makerUserId="
				+ makerUserId + ", chekerUserId=" + chekerUserId + ", requestStatus=" + requestStatus
				+ ", reasonForRejection=" + reasonForRejection + ", accountClosureRejectedDate="
				+ accountClosureRejectedDate + ", accountClosureRejectedTime=" + accountClosureRejectedTime
				+ ", accountClosedDate=" + accountClosedDate + ", accountClosedTime=" + accountClosedTime
				+ ", balanceTransferTo=" + balanceTransferTo + ", recipientBankId=" + recipientBankId
				+ ", recipientAccountType=" + recipientAccountType + ", recipientAccountNo=" + recipientAccountNo
				+ ", recipientAccountHolderName=" + recipientAccountHolderName + ", transferAmount=" + transferAmount
				+ "]";
	}
}
