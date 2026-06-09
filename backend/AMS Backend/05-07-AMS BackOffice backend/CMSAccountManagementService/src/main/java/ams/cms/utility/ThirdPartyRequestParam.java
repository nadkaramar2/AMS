package ams.cms.utility;

import java.io.Serializable;

public class ThirdPartyRequestParam implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String bankIFSC;
	private String bankName;
	
	private String custId;
	private String custAccountType;	
	private String custAccountNo;
	private String custPIN;
	private String txnType;
	private String txnAmount;
	
	private String beneficiaryBankName;
	private String beneficiaryBankIFSC;
	private String beneficiaryBankAccountNo;
	private String beneficiaryName;
	private String beneficiaryVPAId;
	
	//Added by Sunny Soni on 12-Dec-23 Start
		private String narration;
		private String auditId;
		private String responseJson;
		private String responseCode;
		private String accountNumber;
		private String paymentAuditId;
		private String strParticipantId;
		private String bankDebitAccount;
		//Added by Sunny Soni on 12-Dec-23 End
	
	public String getBankIFSC() {
		return bankIFSC;
	}
	public void setBankIFSC(String bankIFSC) {
		this.bankIFSC = bankIFSC;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getCustId() {
		return custId;
	}
	public void setCustId(String custId) {
		this.custId = custId;
	}
	public String getCustAccountType() {
		return custAccountType;
	}
	public void setCustAccountType(String custAccountType) {
		this.custAccountType = custAccountType;
	}
	public String getCustAccountNo() {
		return custAccountNo;
	}
	public void setCustAccountNo(String custAccountNo) {
		this.custAccountNo = custAccountNo;
	}
	public String getCustPIN() {
		return custPIN;
	}
	public void setCustPIN(String custPIN) {
		this.custPIN = custPIN;
	}
	public String getTxnType() {
		return txnType;
	}
	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}
	public String getTxnAmount() {
		return txnAmount;
	}
	public void setTxnAmount(String txnAmount) {
		this.txnAmount = txnAmount;
	}
	public String getBeneficiaryBankName() {
		return beneficiaryBankName;
	}
	public void setBeneficiaryBankName(String beneficiaryBankName) {
		this.beneficiaryBankName = beneficiaryBankName;
	}
	public String getBeneficiaryBankIFSC() {
		return beneficiaryBankIFSC;
	}
	public void setBeneficiaryBankIFSC(String beneficiaryBankIFSC) {
		this.beneficiaryBankIFSC = beneficiaryBankIFSC;
	}
	public String getBeneficiaryBankAccountNo() {
		return beneficiaryBankAccountNo;
	}
	public void setBeneficiaryBankAccountNo(String beneficiaryBankAccountNo) {
		this.beneficiaryBankAccountNo = beneficiaryBankAccountNo;
	}
	public String getBeneficiaryVPAId() {
		return beneficiaryVPAId;
	}
	public void setBeneficiaryVPAId(String beneficiaryVPAId) {
		this.beneficiaryVPAId = beneficiaryVPAId;
	}
	public String getBeneficiaryName() {
		return beneficiaryName;
	}
	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getAuditId() {
		return auditId;
	}
	public void setAuditId(String auditId) {
		this.auditId = auditId;
	}
	public String getResponseJson() {
		return responseJson;
	}
	public void setResponseJson(String responseJson) {
		this.responseJson = responseJson;
	}
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getPaymentAuditId() {
		return paymentAuditId;
	}
	public void setPaymentAuditId(String paymentAuditId) {
		this.paymentAuditId = paymentAuditId;
	}
	public String getStrParticipantId() {
		return strParticipantId;
	}
	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}
	public String getBankDebitAccount() {
		return bankDebitAccount;
	}
	public void setBankDebitAccount(String bankDebitAccount) {
		this.bankDebitAccount = bankDebitAccount;
	}
	
	
}
