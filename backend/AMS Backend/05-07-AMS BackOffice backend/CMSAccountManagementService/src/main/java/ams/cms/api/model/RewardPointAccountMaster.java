package ams.cms.api.model;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;


@JsonAutoDetect
@Entity
@Table(name = "reward_point_account_master")
public class RewardPointAccountMaster implements Serializable 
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

	@Column(name = "account_type")
	private String accountType;

	@Column(name = "reward_account_number")
	private String rewardAccountNumber;

	@Column(name = "point_balance")
//	private BigDecimal pointBalance = new BigDecimal("0.00");
	private BigInteger pointBalance = new BigInteger("0");

	@Column(name = "title")
	private String title;

	@Column(name = "first_name")
	private String firstName;

	@Column(name = "middle_name")
	private String middleName;

	@Column(name = "last_name")
	private String lastName;

	@Column(name = "gender")
	private String gender;

	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "dob")
	private Date birthDate;

	@Column(name = "email")
	private String email;

	@Column(name = "mobile_no")
	private String mobileNo;

	@Column(name = "address1")
	private String address1;

	@Column(name = "address2")
	private String address2;

	@Column(name = "address3")
	private String address3;

	@Column(name = "pincode")
	private String pinCode;

	@Column(name = "city")
	private String city;

	@Column(name = "state")
	private String state;

	@Column(name = "country")
	private String country;

	@Column(name = "phone_no")
	private String phoneNo;

	@Column(name = "pre_closure_date")
	private Date preClosureDate;

	@Column(name = "status")
	private String status;

	@Column(name = "date_of_account_closure")
	private String dateOfAccountClosure;

	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "dormant_marked_date")
	private Date dormantMarkedDate;

	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "dormant_released_date")
	private Date dormantReleasedDate;

	@Column(name = "created_by")
	private String createdBy;

	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "created_date")
	private Date createdDate;
	
	@Transient
	private Double strTotalCount;

	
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

	public String getRewardAccountNumber() {
		return rewardAccountNumber;
	}

	public void setRewardAccountNumber(String rewardAccountNumber) {
		this.rewardAccountNumber = rewardAccountNumber;
	}
    
	public BigInteger getPointBalance() {
		return pointBalance;
	}

	public void setPointBalance(BigInteger pointBalance) {
		this.pointBalance = pointBalance;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getAddress3() {
		return address3;
	}

	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public Date getPreClosureDate() {
		return preClosureDate;
	}

	public void setPreClosureDate(Date preClosureDate) {
		this.preClosureDate = preClosureDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDateOfAccountClosure() {
		return dateOfAccountClosure;
	}

	public void setDateOfAccountClosure(String dateOfAccountClosure) {
		this.dateOfAccountClosure = dateOfAccountClosure;
	}

	public Date getDormantMarkedDate() {
		return dormantMarkedDate;
	}

	public void setDormantMarkedDate(Date dormantMarkedDate) {
		this.dormantMarkedDate = dormantMarkedDate;
	}

	public Date getDormantReleasedDate() {
		return dormantReleasedDate;
	}

	public void setDormantReleasedDate(Date dormantReleasedDate) {
		this.dormantReleasedDate = dormantReleasedDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public Double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(Double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}


	
}
