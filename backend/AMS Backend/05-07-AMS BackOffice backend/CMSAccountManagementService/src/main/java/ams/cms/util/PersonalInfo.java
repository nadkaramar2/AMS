package ams.cms.util;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonalInfo implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String strTitle;
	private String  strFirstName; 
	private String  strMiddleName; 
	private String  strLastName;
	private Date strDob; 
	private String  strGender; 
	private String  strEmail; 
	private String  strMobileNo; 
	private String  strAddress1; 
	private String  strAddress2; 
	private String  strAddress3; 
	private String  strPincode; 
	private String  strCity;
	private String  strState; 
	private String  strCountry; 
	private String  strPhoneNo;
	public String getStrTitle() {
		return strTitle;
	}
	public void setStrTitle(String strTitle) {
		this.strTitle = strTitle;
	}
	public String getStrFirstName() {
		return strFirstName;
	}
	public void setStrFirstName(String strFirstName) {
		this.strFirstName = strFirstName;
	}
	public String getStrMiddleName() {
		return strMiddleName;
	}
	public void setStrMiddleName(String strMiddleName) {
		this.strMiddleName = strMiddleName;
	}
	public String getStrLastName() {
		return strLastName;
	}
	public void setStrLastName(String strLastName) {
		this.strLastName = strLastName;
	}
	public String getStrGender() {
		return strGender;
	}
	public void setStrGender(String strGender) {
		this.strGender = strGender;
	}
	public String getStrEmail() {
		return strEmail;
	}
	public void setStrEmail(String strEmail) {
		this.strEmail = strEmail;
	}
	public String getStrMobileNo() {
		return strMobileNo;
	}
	public void setStrMobileNo(String strMobileNo) {
		this.strMobileNo = strMobileNo;
	}
	public String getStrAddress1() {
		return strAddress1;
	}
	public void setStrAddress1(String strAddress1) {
		this.strAddress1 = strAddress1;
	}
	public String getStrAddress2() {
		return strAddress2;
	}
	public void setStrAddress2(String strAddress2) {
		this.strAddress2 = strAddress2;
	}
	public String getStrAddress3() {
		return strAddress3;
	}
	public void setStrAddress3(String strAddress3) {
		this.strAddress3 = strAddress3;
	}
	public String getStrPincode() {
		return strPincode;
	}
	public void setStrPincode(String strPincode) {
		this.strPincode = strPincode;
	}
	public String getStrCity() {
		return strCity;
	}
	public void setStrCity(String strCity) {
		this.strCity = strCity;
	}
	public String getStrState() {
		return strState;
	}
	public void setStrState(String strState) {
		this.strState = strState;
	}
	public String getStrCountry() {
		return strCountry;
	}
	public void setStrCountry(String strCountry) {
		this.strCountry = strCountry;
	}
	public String getStrPhoneNo() {
		return strPhoneNo;
	}
	public void setStrPhoneNo(String strPhoneNo) {
		this.strPhoneNo = strPhoneNo;
	}
	public Date getStrDob() {
		return strDob;
	}
	public void setStrDob(Date strDob) {
		this.strDob = strDob;
	} 

}
