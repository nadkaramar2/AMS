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

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;

import ams.cms.util.PersonalInfo;

@JsonAutoDetect
@Entity
@Table(name = "till_manager_account_master")
public class TillManager implements Serializable  
{
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "cust_id")
	private String custId;
	
	@Column(name = "cid")
	private String cid;
	
	@Column(name = "bid")
	private String bid;
	
	@Column(name = "mcc_code")
	private String mccCode;
	
	@Column(name = "parent_account_type")
	private String parentAccountType;
	
	@Column(name = "parent_account_number")
	private String parentAccountNumber;
	
	@Column(name = "till_manager_account_type")
	private String tillMangerAccountType;
	
	@Column(name = "till_manager_account_number")
	private String tillMangerAccountNo;
	
	@Column(name = "closing_balance")
	private BigDecimal closingBalance = new BigDecimal("0.00");
	
	@Column(name = "title")
	private String strTitle;
	
	@Column(name = "first_name")
	private String strFirstName;
	
	@Column(name = "middle_name")
	private String strMiddleName;
	
	@Column(name = "last_name")
	private String strLastName;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd ")
	@Column(name = "dob")
	private Date strDob;
	
	@Column(name = "gender")
	private String strGender;
	
	@Column(name = "email")
	private String strEmail;
	
	@Column(name = "mobile_no")
	private String strMobileNo;
	
	@Column(name = "address1")
	private String strAddress1;
	
	@Column(name = "address2")
	private String strAddress2;
	
	@Column(name = "address3")
	private String strAddress3;
	
	@Column(name = "pincode")
	private String strPincode;
	
	@Column(name = "city")
	private String strCity;
	
	@Column(name = "state")
	private String strState;
	
	@Column(name = "country")
	private String strCountry;
	
	@Column(name = "phone_no")
	private String strPhoneNo;
	
	@Column(name = "till_manager_account_status")
	private String strTillMangerAccStatus;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd ")
	@Column(name = "date_of_account_closure")
	private Date strDateAccClosure;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd ")
	@Column(name = "dormant_marked_date")
	private Date strDormantMarkedDate;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd ")
	@Column(name = "dormant_released_date")
	private Date strDormantReleasedDate;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd ")
	@Column(name = "till_manager_account_creation_date")
	private Date strTillMangrAccCreationDate;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd ")
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd ")
	@Column(name = "updated_date")
	private Date strUpdateDate;
	
	@Transient
	private PersonalInfo personalInfo;
	
	@Transient
	private String strAccountHolderName;
	
	@Transient 
	private double strTotalCount;
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public String getBid() {
		return bid;
	}

	public void setBid(String bid) {
		this.bid = bid;
	}

	public String getMccCode() {
		return mccCode;
	}

	public void setMccCode(String mccCode) {
		this.mccCode = mccCode;
	}

	public String getParentAccountType() {
		return parentAccountType;
	}

	public void setParentAccountType(String parentAccountType) {
		this.parentAccountType = parentAccountType;
	}

	public String getParentAccountNumber() {
		return parentAccountNumber;
	}

	public void setParentAccountNumber(String parentAccountNumber) {
		this.parentAccountNumber = parentAccountNumber;
	}

	public String getTillMangerAccountType() {
		return tillMangerAccountType;
	}

	public void setTillMangerAccountType(String tillMangerAccountType) {
		this.tillMangerAccountType = tillMangerAccountType;
	}

	public String getTillMangerAccountNo() {
		return tillMangerAccountNo;
	}

	public void setTillMangerAccountNo(String tillMangerAccountNo) {
		this.tillMangerAccountNo = tillMangerAccountNo;
	}

	public BigDecimal getClosingBalance() {
		return closingBalance;
	}

	public void setClosingBalance(BigDecimal closingBalance) {
		this.closingBalance = closingBalance;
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

	public Date getStrDob() {
		return strDob;
	}

	public void setStrDob(Date strDob) {
		this.strDob = strDob;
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

	public String getStrTillMangerAccStatus() {
		return strTillMangerAccStatus;
	}

	public void setStrTillMangerAccStatus(String strTillMangerAccStatus) {
		this.strTillMangerAccStatus = strTillMangerAccStatus;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public Date getStrDateAccClosure() {
		return strDateAccClosure;
	}

	public void setStrDateAccClosure(Date strDateAccClosure) {
		this.strDateAccClosure = strDateAccClosure;
	}

	public Date getStrDormantMarkedDate() {
		return strDormantMarkedDate;
	}

	public void setStrDormantMarkedDate(Date strDormantMarkedDate) {
		this.strDormantMarkedDate = strDormantMarkedDate;
	}

	public Date getStrDormantReleasedDate() {
		return strDormantReleasedDate;
	}

	public void setStrDormantReleasedDate(Date strDormantReleasedDate) {
		this.strDormantReleasedDate = strDormantReleasedDate;
	}

	public Date getStrTillMangrAccCreationDate() {
		return strTillMangrAccCreationDate;
	}

	public void setStrTillMangrAccCreationDate(Date strTillMangrAccCreationDate) {
		this.strTillMangrAccCreationDate = strTillMangrAccCreationDate;
	}

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

	public Date getStrUpdateDate() {
		return strUpdateDate;
	}

	public void setStrUpdateDate(Date strUpdateDate) {
		this.strUpdateDate = strUpdateDate;
	}

	public PersonalInfo getPersonalInfo() {
		return personalInfo;
	}

	public void setPersonalInfo(PersonalInfo personalInfo) {
		this.personalInfo = personalInfo;
	}

	public String getStrAccountHolderName() {
		return strAccountHolderName;
	}

	public void setStrAccountHolderName(String strAccountHolderName) {
		this.strAccountHolderName = strAccountHolderName;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	
}
