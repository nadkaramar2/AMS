package ams.cms.model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class FundTransferIn implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String code;
	private String success ;
	private String message;
	
	private String status;
	
	private String requestId;
	private String beneficiaryAccountNumber;
	private String beneficiaryAccountName;
	private String senderAccountNumber;
	private String senderAccountName;
	private String senderBankCode;
	private String senderBankName;
	private String Amount;
	private String Narration;
	private String SessionId;
	private String tranType;
	
	private String tranId;
	
	private String channelCode;
	
	private FundTransferResponse data;
	
	
	public String getChannelCode() {
		return channelCode;
	}
	public void setChannelCode(String channelCode) {
		this.channelCode = channelCode;
	}
	public String getTranId() {
		return tranId;
	}
	public void setTranId(String tranId) {
		this.tranId = tranId;
	}
	public String getTranType() {
		return tranType;
	}
	public void setTranType(String tranType) {
		this.tranType = tranType;
	}
	public FundTransferResponse getData() {
		return data;
	}
	public void setData(FundTransferResponse data) {
		this.data = data;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getSuccess() {
		return success;
	}
	public void setSuccess(String success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRequestId() {
		return requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getBeneficiaryAccountNumber() {
		return beneficiaryAccountNumber;
	}
	public void setBeneficiaryAccountNumber(String beneficiaryAccountNumber) {
		this.beneficiaryAccountNumber = beneficiaryAccountNumber;
	}
	public String getBeneficiaryAccountName() {
		return beneficiaryAccountName;
	}
	public void setBeneficiaryAccountName(String beneficiaryAccountName) {
		this.beneficiaryAccountName = beneficiaryAccountName;
	}
	public String getSenderAccountNumber() {
		return senderAccountNumber;
	}
	public void setSenderAccountNumber(String senderAccountNumber) {
		this.senderAccountNumber = senderAccountNumber;
	}
	public String getSenderAccountName() {
		return senderAccountName;
	}
	public void setSenderAccountName(String senderAccountName) {
		this.senderAccountName = senderAccountName;
	}
	public String getSenderBankCode() {
		return senderBankCode;
	}
	public void setSenderBankCode(String senderBankCode) {
		this.senderBankCode = senderBankCode;
	}
	public String getSenderBankName() {
		return senderBankName;
	}
	public void setSenderBankName(String senderBankName) {
		this.senderBankName = senderBankName;
	}
	public String getAmount() {
		return Amount;
	}
	public void setAmount(String amount) {
		Amount = amount;
	}
	public String getNarration() {
		return Narration;
	}
	public void setNarration(String narration) {
		Narration = narration;
	}
	public String getSessionId() {
		return SessionId;
	}
	public void setSessionId(String sessionId) {
		SessionId = sessionId;
	}
	
}
