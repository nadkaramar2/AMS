package ams.cms.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "user_master")
public class UserMaster 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "role_id")
	private String strRoleId;
	
	@Column(name = "user_id")
	private String strUserId;
	
	@Column(name = "user_name")
	private String strUserName;
	
	@Column(name = "password")
	private String strPassword;
	
	@Column(name = "title")
	private String strTitle;
	
	@Column(name = "first_name")
	private String strFirstName;
	
	@Column(name = "middle_name")
	private String strMiddleName;
	
	@Column(name = "last_name")
	private String strLastName;
	
	@Column(name = "gender")
	private String strGender;	

	@Column(name = "email")
	private String strEmailID;
	
	@Column(name = "mobile_no")
	private String strMobileNo;
	
	@Column(name = "address1")
	private String strAddress1;
	
	@Column(name = "address2")
	private String strAddress2;
	
	@Column(name = "address3")
	private String strAddress3;
	
	@Column(name = "pincode")
	private String strPinCode;
	
	@Column(name = "city")
	private String strCity;
	
	@Column(name = "state")
	private String strState;
	
	@Column(name = "country")
	private String strCountry;	
	
	@Column(name = "jwtToken")
	private String strJwtToken;
	
	public String getStrJwtToken() {
		return strJwtToken;
	}

	public void setStrJwtToken(String strJwtToken) {
		this.strJwtToken = strJwtToken;
	}

	public String getStrUsername() {
		return strUsername;
	}

	public void setStrUsername(String strUsername) {
		this.strUsername = strUsername;
	}

	@Column(name = "created_date")
	private Date strCreatedDate;
	
	
	@Column(name = "session_id")
	private String strSessionId;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Transient
	private String strUsername;
	
	@Column(name = "last_login_date")
	private Date strLastLoginDate;
	
	
	@Transient
	private String strParticipantName;
		
	@Transient
	private String strCountryCode;
	
	//added
	@Transient
	private String strFromDate;
	
	@Transient
	private String strToDate;
	
	@Transient
	private String strLoginDateTime;
	
	@Transient
	private String strLoginAciveTime;
	
	@Transient
	private String strLogoutDateTime;
	
	@Transient
	private String strUserStatus;
	
	@Transient
	private Double strTotalCount;
	//added
	
	
	
	public Date getStrLastLoginDate() {
		return strLastLoginDate;
	}

	public String getStrFromDate() {
		return strFromDate;
	}

	public void setStrFromDate(String strFromDate) {
		this.strFromDate = strFromDate;
	}

	public String getStrToDate() {
		return strToDate;
	}

	public void setStrToDate(String strToDate) {
		this.strToDate = strToDate;
	}

	public void setStrLastLoginDate(Date strLastLoginDate) {
		this.strLastLoginDate = strLastLoginDate;
	}

	public String getStrSessionId() {
		return strSessionId;
	}

	public void setStrSessionId(String strSessionId) {
		this.strSessionId = strSessionId;
	}

	public String getStrPassword() {
		return strPassword;
	}

	public void setStrPassword(String strPassword) {
		this.strPassword = strPassword;
	}

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}
	
	public String getStrRoleId() {
		return strRoleId;
	}

	public void setStrRoleId(String strRoleId) {
		this.strRoleId = strRoleId;
	}

	public String getStrUserId() {
		return strUserId;
	}

	public void setStrUserId(String strUserId) {
		this.strUserId = strUserId;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStrUserName() {
		return strUserName;
	}

	public void setStrUserName(String strUserName) {
		this.strUserName = strUserName;
	}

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

	public String getStrEmailID() {
		return strEmailID;
	}

	public void setStrEmailID(String strEmailID) {
		this.strEmailID = strEmailID;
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

	public String getStrPinCode() {
		return strPinCode;
	}

	public void setStrPinCode(String strPinCode) {
		this.strPinCode = strPinCode;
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

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public String getStrParticipantName() {
		return strParticipantName;
	}

	public void setStrParticipantName(String strParticipantName) {
		this.strParticipantName = strParticipantName;
	}

	public String getStrCountryCode() {
		return strCountryCode;
	}

	public void setStrCountryCode(String strCountryCode) {
		this.strCountryCode = strCountryCode;
	}

	public Double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(Double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	public String getStrLoginDateTime() {
		return strLoginDateTime;
	}

	public void setStrLoginDateTime(String strLoginDateTime) {
		this.strLoginDateTime = strLoginDateTime;
	}

	public String getStrLoginAciveTime() {
		return strLoginAciveTime;
	}

	public void setStrLoginAciveTime(String strLoginAciveTime) {
		this.strLoginAciveTime = strLoginAciveTime;
	}

	public String getStrLogoutDateTime() {
		return strLogoutDateTime;
	}

	public void setStrLogoutDateTime(String strLogoutDateTime) {
		this.strLogoutDateTime = strLogoutDateTime;
	}

	public String getStrUserStatus() {
		return strUserStatus;
	}

	public void setStrUserStatus(String strUserStatus) {
		this.strUserStatus = strUserStatus;
	}
		
	
}
