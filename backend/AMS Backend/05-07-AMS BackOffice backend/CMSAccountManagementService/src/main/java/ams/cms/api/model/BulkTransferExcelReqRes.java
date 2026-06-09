package ams.cms.api.model;

import java.io.Serializable;
import java.sql.Time;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(content = Include.NON_NULL)
public class BulkTransferExcelReqRes implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private Integer strId;
	private Double strAmount;
	
	private String strFromAccountNo;
	private String strFromAccountType;
	private String strFromAccountName;
	private String strToAccountNo;
	private String strToAccountType;
	private String strToAccountName;
	private String strBulkMode;
	private String strMakerId;
	private String strNarration;
	private String strFromGLAccountNo;
	private String strFromGLAccountType;
	private String strFromGLAccountDescription;
	private String strToGLAccountNo;
	private String strToGLAccountType;
	private String strToGLAccountDescription;
	
	public String getStrFromAccountNo()
	{
		return strFromAccountNo;
	}

	public void setStrFromAccountNo(String strFromAccountNo)
	{
		this.strFromAccountNo = strFromAccountNo;
	}

	public String getStrFromAccountType()
	{
		return strFromAccountType;
	}

	public void setStrFromAccountType(String strFromAccountType)
	{
		this.strFromAccountType = strFromAccountType;
	}

	public String getStrToAccountNo()
	{
		return strToAccountNo;
	}

	public void setStrToAccountNo(String strToAccountNo)
	{
		this.strToAccountNo = strToAccountNo;
	}

	public String getStrToAccountType()
	{
		return strToAccountType;
	}

	public void setStrToAccountType(String strToAccountType)
	{
		this.strToAccountType = strToAccountType;
	}

	public Integer getStrId()
	{
		return strId;
	}

	public void setStrId(Integer strId)
	{
		this.strId = strId;
	}

	public Double getStrAmount()
	{
		return strAmount;
	}

	public void setStrAmount(Double strAmount)
	{
		this.strAmount = strAmount;
	}

	public String getStrFromAccountName()
	{
		return strFromAccountName;
	}

	public void setStrFromAccountName(String strFromAccountName)
	{
		this.strFromAccountName = strFromAccountName;
	}

	public String getStrToAccountName()
	{
		return strToAccountName;
	}

	public void setStrToAccountName(String strToAccountName)
	{
		this.strToAccountName = strToAccountName;
	}

	public String getStrBulkMode() {
		return strBulkMode;
	}

	public void setStrBulkMode(String strBulkMode) {
		this.strBulkMode = strBulkMode;
	}

	public String getStrMakerId() {
		return strMakerId;
	}

	public void setStrMakerId(String strMakerId) {
		this.strMakerId = strMakerId;
	}

	public String getStrNarration() {
		return strNarration;
	}

	public void setStrNarration(String strNarration) {
		this.strNarration = strNarration;
	}

	public String getStrFromGLAccountNo() {
		return strFromGLAccountNo;
	}

	public void setStrFromGLAccountNo(String strFromGLAccountNo) {
		this.strFromGLAccountNo = strFromGLAccountNo;
	}

	public String getStrFromGLAccountDescription() {
		return strFromGLAccountDescription;
	}

	public void setStrFromGLAccountDescription(String strFromGLAccountDescription) {
		this.strFromGLAccountDescription = strFromGLAccountDescription;
	}

	public String getStrFromGLAccountType() {
		return strFromGLAccountType;
	}

	public void setStrFromGLAccountType(String strFromGLAccountType) {
		this.strFromGLAccountType = strFromGLAccountType;
	}

	public String getStrToGLAccountNo() {
		return strToGLAccountNo;
	}

	public void setStrToGLAccountNo(String strToGLAccountNo) {
		this.strToGLAccountNo = strToGLAccountNo;
	}

	public String getStrToGLAccountType() {
		return strToGLAccountType;
	}

	public void setStrToGLAccountType(String strToGLAccountType) {
		this.strToGLAccountType = strToGLAccountType;
	}

	public String getStrToGLAccountDescription() {
		return strToGLAccountDescription;
	}

	public void setStrToGLAccountDescription(String strToGLAccountDescription) {
		this.strToGLAccountDescription = strToGLAccountDescription;
	}
    
	
}
