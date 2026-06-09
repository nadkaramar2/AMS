package ams.cms.model;

import java.io.Serializable;

public class LoadBalanceModel implements Serializable
{
	
	private static final long serialVersionUID = 1L;
	private int strID;
	private String strParticipantId;
	private String strAccountType;
	private String strAccountNumber;
	private String strAccountCategory;
	private String strDateOfLoading; //added on 26th by ankit
	private String strLoadedBalance;
	private String strChannel;
	private String strTimeOfLoading; //added on 26th by ankit
	private String strTransactionId;
	private String strCreatedDate;
    private String strCreatedBy;
    private String strIsGLType;
	public int getStrID() {
		return strID;
	}
	public void setStrID(int strID) {
		this.strID = strID;
	}
	public String getStrParticipantId() {
		return strParticipantId;
	}
	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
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
	public String getStrAccountCategory() {
		return strAccountCategory;
	}
	public void setStrAccountCategory(String strAccountCategory) {
		this.strAccountCategory = strAccountCategory;
	}
	public String getStrDateOfLoading() {
		return strDateOfLoading;
	}
	public void setStrDateOfLoading(String strDateOfLoading) {
		this.strDateOfLoading = strDateOfLoading;
	}
	public String getStrLoadedBalance() {
		return strLoadedBalance;
	}
	public void setStrLoadedBalance(String strLoadedBalance) {
		this.strLoadedBalance = strLoadedBalance;
	}
	public String getStrChannel() {
		return strChannel;
	}
	public void setStrChannel(String strChannel) {
		this.strChannel = strChannel;
	}
	public String getStrTimeOfLoading() {
		return strTimeOfLoading;
	}
	public void setStrTimeOfLoading(String strTimeOfLoading) {
		this.strTimeOfLoading = strTimeOfLoading;
	}
	public String getStrTransactionId() {
		return strTransactionId;
	}
	public void setStrTransactionId(String strTransactionId) {
		this.strTransactionId = strTransactionId;
	}
	public String getStrCreatedDate() {
		return strCreatedDate;
	}
	public void setStrCreatedDate(String strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}
	public String getStrCreatedBy() {
		return strCreatedBy;
	}
	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}
	public String getStrIsGLType() {
		return strIsGLType;
	}
	public void setStrIsGLType(String strIsGLType) {
		this.strIsGLType = strIsGLType;
	}
   
    
}
