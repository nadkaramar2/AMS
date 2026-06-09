package ams.cms.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@JsonAutoDetect
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@DynamicUpdate
@Table(name = "account_master")
public class AccountCreation implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantID;
	
	@Transient
	private String newfromDate;
	
	@Transient
	private String newToDate;
	
	@Column(name = "cust_id")
	private String strCustId;
	
	@Column(name = "account_type")
	private String strAccountType;
	
	@Column(name = "account_number")
	private String strAccountNumber;
	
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
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "dob")
	private Date birthDate;
	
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
	
	@Column(name = "phone_no")
	private String strPhoneNo;	
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "creation_date")
	private Date strDateOfCreation;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "status")
	private String strStatus;
	
	@Column(name = "is_instant_account")
	private String strIsInstantAccount;
	
	@Column(name = "opening_balance")
	private BigDecimal strOpeningBalance = new BigDecimal("0.00");
	
	@Column(name = "closing_balance")
	private BigDecimal strClosingBalance = new BigDecimal("0.00");
	
	@Column(name = "credit_limit_category")
	private String strCreditLimitCategory;
	
	@Column(name = "credit_limit_amount")
	private BigDecimal strCreditLimitAmount= new BigDecimal("0.00");
	
	@Column(name = "available_credit_limit")
	private BigDecimal strAvailableCreditLimit= new BigDecimal("0.00");
	
	/*
	@Column(name = "tax_type")
	private String strTaxType;
	*/
	
	@Column(name = "load_count")
	private String strLoadCount;
	
	@Column(name = "available_daily_limit")
	private BigDecimal strAvailableDailyLimit= new BigDecimal("0.00");
	
	@Column(name = "available_monthly_limit")
	private BigDecimal strAvailableMonthlyLimit= new BigDecimal("0.00");	
	
	@Column(name = "available_yearly_limit")
	private BigDecimal strAvailableYearlyLimit= new BigDecimal("0.00");
	
	@Column(name = "total_outstanding_balance")
	private BigDecimal strTotalOutstandingBal= new BigDecimal("0.00");
	
	@Column(name = "total_outstanding_interest")
	private BigDecimal strTotalOutstandingInterest= new BigDecimal("0.00");
	
	@Column(name="total_available_grace_period")
//	private BigDecimal strAvailableGracePeriod= new BigDecimal("0.00");
	private BigInteger strAvailableGracePeriod = new BigInteger("0");
	
	@Transient
	private String strGracePeriodStartDate;
	
	@Column(name="grace_period_start_date")
	private Date gracePeriodStartDate;
	
	@Column(name="payement_due_date")
	private Date payementDueDate;
	
	@Column(name="total_calculated_gst_amount")
	private BigDecimal strTotalCalGstAmount= new BigDecimal("0.00");
	
	@Column(name="last_total_amount_clear_date")
	private String strTotalAmountClearDate;
	
	@Column(name="date_of_account_closure")
	private String strDateOfAccountClosure;
	
	@Column(name="date_of_dormancy")
	private String strDateOfDormancy;
	
	@Column(name="Is_linked_with_card")
	private String strIsLinkedwithCard;
	//private String strIslinkedWithCard;
	
	@Column(name="country_code")
	private String strPhoneCode;
	
	@Column(name="notify_by_payment_date")
	private Date notifyByPaymentDate;
	
	@Column(name="qr_code_data")
	private String strQrCodeData;
	
	@Column(name="qr_code_file_path")
	private String strQrCodeFilePath;
	
	@Column(name="qr_code_image_url")
	private String qrCodeImageUrl;
	
	@JsonProperty("strPerTxnLimit")
	@Column(name="per_txn_limit")
	private BigDecimal strSingleTxnLimit= new BigDecimal("0.00");
	
	@Column(name="daily_txn_limit")
	private BigDecimal strDailyTxnLimit= new BigDecimal("0.00");
	
	@Column(name="monthly_txn_limit")
	private BigDecimal strMonthlyTxnLimit= new BigDecimal("0.00");
	
	@Column(name="yearly_txn_limit")
	private BigDecimal strYearlyTxnLimit= new BigDecimal("0.00");
	
	@Column(name = "ear_mark_amount")
	private BigDecimal strEarMarkAmount= new BigDecimal("0.00");
	
	@Column(name = "pre_cred_amount")
	private BigDecimal strPreCredAmount= new BigDecimal("0.00");
	
	@Column(name = "cid")
	private String strCid;
	
	@Column(name = "bid")
	private String strBid;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "last_successfull_txn_date")
	private Date lastTxnDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "dormant_marked_date")
	private Date dormantMarkedDate;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "dormant_released_date")
	private Date dormantReleasedDate;	
	
	@Transient
	private String strDOB;
	
	@Transient
	private String strAddressProofDocumentId;
	
	@Transient
	private String strAddressProofDocumentValue;
	
	@Transient
	private String strIdentityProofDocumentId;
	
	@Transient
	private String strIdentityProofDocumentValue;
	
	@Transient
	private String strIsCreditType;
	
	@Transient
	private String strKycUpdateRequired;
	
	@Transient
	private String strAccountIssueDate;
    
	@Transient
	private String strLastloginDate;
	
	@Transient
	private String strAccountHolderName;
	
	@Transient
	private String accountCategoryType;

	@Transient
	private String availableBalance;
	
	@Transient
	private String strIsRevolvingCredit;
	
	@Transient
	private String mccWiseGracePeriodInDays;
	
	@Transient
	private String revolvingGracePeriodInDays;
	
	@Transient
	private String strAccounTypeStatus;
	
	@Transient
	private String strRevolvingCredit;
	
	@Transient
	private String strBillingCycleDate;
	
	@Transient
	private String strGLAccountType;
	
	@Transient
	private String strGLAccountNo;
	
	@Transient
	private String strChargeType;	
	
	@Transient
	private String strAmount;	
	
	@Transient
	private String fromDate;
	
	@Transient
	private String toDate;
	
	@Transient
	private String strDateOfRegistration;
	
	@Transient
	private String strTimeOfRegistration;

	@Transient
	private String strPaymentDueDate;
	
	@Transient
	private String strActiveTier;
	
	@Transient
	private String strTier1CummulativeBalance;
	
	@Transient
	private String strTier2CummulativeBalance;
	
	@Transient
	private String strTier3CummulativeBalance;
	
	@Transient
	private String strTier1DailyCumlimit;
	
	@Transient
	private String strTier2DailyCumlimit;
	
	@Transient
	private String strTier3DailyCumlimit;
	
	@Transient
	private String strAvailableTier1DailyCumlimit;
	
	@Transient
	private String strAvailableTier2DailyCumlimit;
	
	@Transient
	private String strAvailableTier3DailyCumlimit;
	
	@Transient
	private String date;
	
	@Transient
	private Time time;
	
	@Transient
	private String strCustPin;
	
	@Transient
	private String reason;
	
	@Transient
	private double strTotalCount;
	

	@Transient
	private String cid;
	
	
	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrParticipantID() {
		return strParticipantID;
	}

	public void setStrParticipantID(String strParticipantID) {
		this.strParticipantID = strParticipantID;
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

	/*
	public Date getStrDOB() {
		return strDOB;
	}

	public void setStrDOB(Date strDOB) {
		this.strDOB = strDOB;
	}
	*/
	
	public Date getBirthDate() {
		return birthDate;
	}
	
	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}
	
	public String getStrDOB() {
		return strDOB;
	}
	
	public void setStrDOB(String strDOB) {
		this.strDOB = strDOB;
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

	public String getStrPhoneNo() {
		return strPhoneNo;
	}

	public void setStrPhoneNo(String strPhoneNo) {
		this.strPhoneNo = strPhoneNo;
	}

	public Date getStrDateOfCreation() {
		return strDateOfCreation;
	}

	public void setStrDateOfCreation(Date strDateOfCreation) {
		this.strDateOfCreation = strDateOfCreation;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public String getStrStatus() {
		return strStatus;
	}

	public void setStrStatus(String strStatus) {
		this.strStatus = strStatus;
	}

	public String getStrIsInstantAccount() {
		return strIsInstantAccount;
	}

	public void setStrIsInstantAccount(String strIsInstantAccount) {
		this.strIsInstantAccount = strIsInstantAccount;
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
	
	public String getStrIsCreditType() {
		return strIsCreditType;
	}
	public void setStrIsCreditType(String strIsCreditType) {
		this.strIsCreditType = strIsCreditType;
	}
									
	public String getStrIsLinkedwithCard() {
		return strIsLinkedwithCard;
	}
	public void setStrIsLinkedwithCard(String strIsLinkedwithCard) {
		this.strIsLinkedwithCard = strIsLinkedwithCard;
	}
	
	public String getStrKycUpdateRequired() {
		return strKycUpdateRequired;
	}
	public void setStrKycUpdateRequired(String strKycUpdateRequired) {
		this.strKycUpdateRequired = strKycUpdateRequired;
	}

	public String getStrAccountIssueDate() {
		return strAccountIssueDate;
	}

	public void setStrAccountIssueDate(String strAccountIssueDate) {
		this.strAccountIssueDate = strAccountIssueDate;
	}

	public String getStrLastloginDate() {
		return strLastloginDate;
	}

	public void setStrLastloginDate(String strLastloginDate) {
		this.strLastloginDate = strLastloginDate;
	}
    
	public BigInteger getStrAvailableGracePeriod() {
		return strAvailableGracePeriod;
	}

	public void setStrAvailableGracePeriod(BigInteger strAvailableGracePeriod) {
		this.strAvailableGracePeriod = strAvailableGracePeriod;
	}

	public String getStrGracePeriodStartDate() {
		return strGracePeriodStartDate;
	}

	public void setStrGracePeriodStartDate(String strGracePeriodStartDate) {
		this.strGracePeriodStartDate = strGracePeriodStartDate;
	}
	public String getStrTotalAmountClearDate() {
		return strTotalAmountClearDate;
	}

	public void setStrTotalAmountClearDate(String strTotalAmountClearDate) {
		this.strTotalAmountClearDate = strTotalAmountClearDate;
	}

	public String getStrDateOfAccountClosure() {
		return strDateOfAccountClosure;
	}

	public void setStrDateOfAccountClosure(String strDateOfAccountClosure) {
		this.strDateOfAccountClosure = strDateOfAccountClosure;
	}

	public String getStrDateOfDormancy() {
		return strDateOfDormancy;
	}

	public void setStrDateOfDormancy(String strDateOfDormancy) {
		this.strDateOfDormancy = strDateOfDormancy;
	}
	
	public String getStrCustId() {
		return strCustId;
	}

	public void setStrCustId(String strCustId) {
		this.strCustId = strCustId;
	}

	public String getStrPhoneCode() {
		return strPhoneCode;
	}

	public void setStrPhoneCode(String strPhoneCode) {
		this.strPhoneCode = strPhoneCode;
	}

	public String getStrAccountHolderName() {
		return strAccountHolderName;
	}

	public void setStrAccountHolderName(String strAccountHolderName) {
		this.strAccountHolderName = strAccountHolderName;
	}

	public Date getPayementDueDate() {
		return payementDueDate;
	}

	public void setPayementDueDate(Date payementDueDate) {
		this.payementDueDate = payementDueDate;
	}

	public Date getNotifyByPaymentDate() {
		return notifyByPaymentDate;
	}

	public void setNotifyByPaymentDate(Date notifyByPaymentDate) {
		this.notifyByPaymentDate = notifyByPaymentDate;
	}
   
	public String getStrQrCodeData() {
		return strQrCodeData;
	}

	public void setStrQrCodeData(String strQrCodeData) {
		this.strQrCodeData = strQrCodeData;
	}

	public String getStrQrCodeFilePath() {
		return strQrCodeFilePath;
	}

	public void setStrQrCodeFilePath(String strQrCodeFilePath) {
		this.strQrCodeFilePath = strQrCodeFilePath;
	}

	public String getAccountCategoryType() {
		return accountCategoryType;
	}

	public void setAccountCategoryType(String accountCategoryType) {
		this.accountCategoryType = accountCategoryType;
	}

	public String getQrCodeImageUrl() {
		return qrCodeImageUrl;
	}

	public void setQrCodeImageUrl(String qrCodeImageUrl) {
		this.qrCodeImageUrl = qrCodeImageUrl;
	}

	public String getAvailableBalance() {
		return availableBalance;
	}

	public void setAvailableBalance(String availableBalance) {
		this.availableBalance = availableBalance;
	}

	public String getStrIsRevolvingCredit() {
		return strIsRevolvingCredit;
	}

	public void setStrIsRevolvingCredit(String strIsRevolvingCredit) {
		this.strIsRevolvingCredit = strIsRevolvingCredit;
	}

	public String getMccWiseGracePeriodInDays() {
		return mccWiseGracePeriodInDays;
	}

	public void setMccWiseGracePeriodInDays(String mccWiseGracePeriodInDays) {
		this.mccWiseGracePeriodInDays = mccWiseGracePeriodInDays;
	}

	public String getRevolvingGracePeriodInDays() {
		return revolvingGracePeriodInDays;
	}

	public void setRevolvingGracePeriodInDays(String revolvingGracePeriodInDays) {
		this.revolvingGracePeriodInDays = revolvingGracePeriodInDays;
	}

	public Date getGracePeriodStartDate() {
		return gracePeriodStartDate;
	}

	public void setGracePeriodStartDate(Date gracePeriodStartDate) {
		this.gracePeriodStartDate = gracePeriodStartDate;
	}

	public String getStrAccounTypeStatus() {
		return strAccounTypeStatus;
	}

	public void setStrAccounTypeStatus(String strAccounTypeStatus) {
		this.strAccounTypeStatus = strAccounTypeStatus;
	}

	public String getStrRevolvingCredit() {
		return strRevolvingCredit;
	}

	public void setStrRevolvingCredit(String strRevolvingCredit) {
		this.strRevolvingCredit = strRevolvingCredit;
	}

	public String getStrBillingCycleDate() {
		return strBillingCycleDate;
	}

	public void setStrBillingCycleDate(String strBillingCycleDate) {
		this.strBillingCycleDate = strBillingCycleDate;
	}

   
	public String getStrGLAccountType() {
		return strGLAccountType;
	}

	public void setStrGLAccountType(String strGLAccountType) {
		this.strGLAccountType = strGLAccountType;
	}

	public String getStrGLAccountNo() {
		return strGLAccountNo;
	}

	public void setStrGLAccountNo(String strGLAccountNo) {
		this.strGLAccountNo = strGLAccountNo;
	}

	public String getStrChargeType() {
		return strChargeType;
	}

	public void setStrChargeType(String strChargeType) {
		this.strChargeType = strChargeType;
	}

	public String getStrAmount() {
		return strAmount;
	}

	public void setStrAmount(String strAmount) {
		this.strAmount = strAmount;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getStrDateOfRegistration() {
		return strDateOfRegistration;
	}

	public void setStrDateOfRegistration(String strDateOfRegistration) {
		this.strDateOfRegistration = strDateOfRegistration;
	}

	public String getStrTimeOfRegistration() {
		return strTimeOfRegistration;
	}

	public void setStrTimeOfRegistration(String strTimeOfRegistration) {
		this.strTimeOfRegistration = strTimeOfRegistration;
	}

	public String getStrPaymentDueDate() {
		return strPaymentDueDate;
	}

	public void setStrPaymentDueDate(String strPaymentDueDate) {
		this.strPaymentDueDate = strPaymentDueDate;
	}



	public BigDecimal getStrOpeningBalance() {
		return strOpeningBalance;
	}

	public void setStrOpeningBalance(BigDecimal strOpeningBalance) {
		this.strOpeningBalance = strOpeningBalance;
	}

	public BigDecimal getStrClosingBalance() {
		return strClosingBalance;
	}

	public void setStrClosingBalance(BigDecimal strClosingBalance) {
		this.strClosingBalance = strClosingBalance;
	}

	public String getStrCreditLimitCategory() {
		return strCreditLimitCategory;
	}

	public void setStrCreditLimitCategory(String strCreditLimitCategory) {
		this.strCreditLimitCategory = strCreditLimitCategory;
	}

	public BigDecimal getStrCreditLimitAmount() {
		return strCreditLimitAmount;
	}

	public void setStrCreditLimitAmount(BigDecimal strCreditLimitAmount) {
		this.strCreditLimitAmount = strCreditLimitAmount;
	}

	public BigDecimal getStrAvailableCreditLimit() {
		return strAvailableCreditLimit;
	}

	public void setStrAvailableCreditLimit(BigDecimal strAvailableCreditLimit) {
		this.strAvailableCreditLimit = strAvailableCreditLimit;
	}

	public String getStrLoadCount() {
		return strLoadCount;
	}

	public void setStrLoadCount(String strLoadCount) {
		this.strLoadCount = strLoadCount;
	}

	public BigDecimal getStrAvailableDailyLimit() {
		return strAvailableDailyLimit;
	}

	public void setStrAvailableDailyLimit(BigDecimal strAvailableDailyLimit) {
		this.strAvailableDailyLimit = strAvailableDailyLimit;
	}

	public BigDecimal getStrAvailableMonthlyLimit() {
		return strAvailableMonthlyLimit;
	}

	public void setStrAvailableMonthlyLimit(BigDecimal strAvailableMonthlyLimit) {
		this.strAvailableMonthlyLimit = strAvailableMonthlyLimit;
	}

	public BigDecimal getStrAvailableYearlyLimit() {
		return strAvailableYearlyLimit;
	}

	public void setStrAvailableYearlyLimit(BigDecimal strAvailableYearlyLimit) {
		this.strAvailableYearlyLimit = strAvailableYearlyLimit;
	}

	public BigDecimal getStrTotalOutstandingBal() {
		return strTotalOutstandingBal;
	}

	public void setStrTotalOutstandingBal(BigDecimal strTotalOutstandingBal) {
		this.strTotalOutstandingBal = strTotalOutstandingBal;
	}

	public BigDecimal getStrTotalOutstandingInterest() {
		return strTotalOutstandingInterest;
	}

	public void setStrTotalOutstandingInterest(BigDecimal strTotalOutstandingInterest) {
		this.strTotalOutstandingInterest = strTotalOutstandingInterest;
	}

	public BigDecimal getStrTotalCalGstAmount() {
		return strTotalCalGstAmount;
	}

	public void setStrTotalCalGstAmount(BigDecimal strTotalCalGstAmount) {
		this.strTotalCalGstAmount = strTotalCalGstAmount;
	}

	public BigDecimal getStrSingleTxnLimit() {
		return strSingleTxnLimit;
	}

	public void setStrSingleTxnLimit(BigDecimal strSingleTxnLimit) {
		this.strSingleTxnLimit = strSingleTxnLimit;
	}

	public BigDecimal getStrDailyTxnLimit() {
		return strDailyTxnLimit;
	}

	public void setStrDailyTxnLimit(BigDecimal strDailyTxnLimit) {
		this.strDailyTxnLimit = strDailyTxnLimit;
	}

	public BigDecimal getStrMonthlyTxnLimit() {
		return strMonthlyTxnLimit;
	}

	public void setStrMonthlyTxnLimit(BigDecimal strMonthlyTxnLimit) {
		this.strMonthlyTxnLimit = strMonthlyTxnLimit;
	}

	public BigDecimal getStrYearlyTxnLimit() {
		return strYearlyTxnLimit;
	}

	public void setStrYearlyTxnLimit(BigDecimal strYearlyTxnLimit) {
		this.strYearlyTxnLimit = strYearlyTxnLimit;
	}

	public BigDecimal getStrEarMarkAmount() {
		return strEarMarkAmount;
	}

	public void setStrEarMarkAmount(BigDecimal strEarMarkAmount) {
		this.strEarMarkAmount = strEarMarkAmount;
	}

	public BigDecimal getStrPreCredAmount() {
		return strPreCredAmount;
	}

	public void setStrPreCredAmount(BigDecimal strPreCredAmount) {
		this.strPreCredAmount = strPreCredAmount;
	}

	public String getStrActiveTier() {
		return strActiveTier;
	}

	public void setStrActiveTier(String strActiveTier) {
		this.strActiveTier = strActiveTier;
	}

	public String getStrTier1CummulativeBalance() {
		return strTier1CummulativeBalance;
	}

	public void setStrTier1CummulativeBalance(String strTier1CummulativeBalance) {
		this.strTier1CummulativeBalance = strTier1CummulativeBalance;
	}

	public String getStrTier2CummulativeBalance() {
		return strTier2CummulativeBalance;
	}

	public void setStrTier2CummulativeBalance(String strTier2CummulativeBalance) {
		this.strTier2CummulativeBalance = strTier2CummulativeBalance;
	}

	public String getStrTier3CummulativeBalance() {
		return strTier3CummulativeBalance;
	}

	public void setStrTier3CummulativeBalance(String strTier3CummulativeBalance) {
		this.strTier3CummulativeBalance = strTier3CummulativeBalance;
	}

	public String getStrTier1DailyCumlimit() {
		return strTier1DailyCumlimit;
	}

	public void setStrTier1DailyCumlimit(String strTier1DailyCumlimit) {
		this.strTier1DailyCumlimit = strTier1DailyCumlimit;
	}

	public String getStrTier2DailyCumlimit() {
		return strTier2DailyCumlimit;
	}

	public void setStrTier2DailyCumlimit(String strTier2DailyCumlimit) {
		this.strTier2DailyCumlimit = strTier2DailyCumlimit;
	}

	public String getStrTier3DailyCumlimit() {
		return strTier3DailyCumlimit;
	}

	public void setStrTier3DailyCumlimit(String strTier3DailyCumlimit) {
		this.strTier3DailyCumlimit = strTier3DailyCumlimit;
	}

	public String getStrAvailableTier1DailyCumlimit() {
		return strAvailableTier1DailyCumlimit;
	}

	public void setStrAvailableTier1DailyCumlimit(String strAvailableTier1DailyCumlimit) {
		this.strAvailableTier1DailyCumlimit = strAvailableTier1DailyCumlimit;
	}

	public String getStrAvailableTier2DailyCumlimit() {
		return strAvailableTier2DailyCumlimit;
	}

	public void setStrAvailableTier2DailyCumlimit(String strAvailableTier2DailyCumlimit) {
		this.strAvailableTier2DailyCumlimit = strAvailableTier2DailyCumlimit;
	}

	public String getStrAvailableTier3DailyCumlimit() {
		return strAvailableTier3DailyCumlimit;
	}

	public void setStrAvailableTier3DailyCumlimit(String strAvailableTier3DailyCumlimit) {
		this.strAvailableTier3DailyCumlimit = strAvailableTier3DailyCumlimit;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Time getTime() {
		return time;
	}

	public void setTime(Time time) {
		this.time = time;
	}
	
	public Date getLastTxnDate() {
		return lastTxnDate;
	}

	public void setLastTxnDate(Date lastTxnDate) {
		this.lastTxnDate = lastTxnDate;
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
	
	public String getStrCustPin() {
		return strCustPin;
	}

	public void setStrCustPin(String strCustPin) {
		this.strCustPin = strCustPin;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getStrCid() {
		return strCid;
	}

	public void setStrCid(String strCid) {
		this.strCid = strCid;
	}

	public String getStrBid() {
		return strBid;
	}

	public void setStrBid(String strBid) {
		this.strBid = strBid;
	}
	
	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	
	public String getNewfromDate() {
		return newfromDate;
	}

	public void setNewfromDate(String newfromDate) {
		this.newfromDate = newfromDate;
	}

	public String getNewToDate() {
		return newToDate;
	}

	public void setNewToDate(String newToDate) {
		this.newToDate = newToDate;
	}

	@Override
	public String toString() {
		return "AccountCreation [strID=" + strID + ", strParticipantID=" + strParticipantID + ", newfromDate="
				+ newfromDate + ", newToDate=" + newToDate + ", strCustId=" + strCustId + ", strAccountType="
				+ strAccountType + ", strAccountNumber=" + strAccountNumber + ", strTitle=" + strTitle
				+ ", strFirstName=" + strFirstName + ", strMiddleName=" + strMiddleName + ", strLastName=" + strLastName
				+ ", strGender=" + strGender + ", birthDate=" + birthDate + ", strEmailID=" + strEmailID
				+ ", strMobileNo=" + strMobileNo + ", strAddress1=" + strAddress1 + ", strAddress2=" + strAddress2
				+ ", strAddress3=" + strAddress3 + ", strPinCode=" + strPinCode + ", strCity=" + strCity + ", strState="
				+ strState + ", strCountry=" + strCountry + ", strPhoneNo=" + strPhoneNo + ", strDateOfCreation="
				+ strDateOfCreation + ", strCreatedBy=" + strCreatedBy + ", strStatus=" + strStatus
				+ ", strIsInstantAccount=" + strIsInstantAccount + ", strOpeningBalance=" + strOpeningBalance
				+ ", strClosingBalance=" + strClosingBalance + ", strCreditLimitCategory=" + strCreditLimitCategory
				+ ", strCreditLimitAmount=" + strCreditLimitAmount + ", strAvailableCreditLimit="
				+ strAvailableCreditLimit + ", strLoadCount=" + strLoadCount + ", strAvailableDailyLimit="
				+ strAvailableDailyLimit + ", strAvailableMonthlyLimit=" + strAvailableMonthlyLimit
				+ ", strAvailableYearlyLimit=" + strAvailableYearlyLimit + ", strTotalOutstandingBal="
				+ strTotalOutstandingBal + ", strTotalOutstandingInterest=" + strTotalOutstandingInterest
				+ ", strAvailableGracePeriod=" + strAvailableGracePeriod + ", strGracePeriodStartDate="
				+ strGracePeriodStartDate + ", gracePeriodStartDate=" + gracePeriodStartDate + ", payementDueDate="
				+ payementDueDate + ", strTotalCalGstAmount=" + strTotalCalGstAmount + ", strTotalAmountClearDate="
				+ strTotalAmountClearDate + ", strDateOfAccountClosure=" + strDateOfAccountClosure
				+ ", strDateOfDormancy=" + strDateOfDormancy + ", strIsLinkedwithCard=" + strIsLinkedwithCard
				+ ", strPhoneCode=" + strPhoneCode + ", notifyByPaymentDate=" + notifyByPaymentDate + ", strQrCodeData="
				+ strQrCodeData + ", strQrCodeFilePath=" + strQrCodeFilePath + ", qrCodeImageUrl=" + qrCodeImageUrl
				+ ", strSingleTxnLimit=" + strSingleTxnLimit + ", strDailyTxnLimit=" + strDailyTxnLimit
				+ ", strMonthlyTxnLimit=" + strMonthlyTxnLimit + ", strYearlyTxnLimit=" + strYearlyTxnLimit
				+ ", strEarMarkAmount=" + strEarMarkAmount + ", strPreCredAmount=" + strPreCredAmount + ", strCid="
				+ strCid + ", strBid=" + strBid + ", lastTxnDate=" + lastTxnDate + ", dormantMarkedDate="
				+ dormantMarkedDate + ", dormantReleasedDate=" + dormantReleasedDate + ", strDOB=" + strDOB
				+ ", strAddressProofDocumentId=" + strAddressProofDocumentId + ", strAddressProofDocumentValue="
				+ strAddressProofDocumentValue + ", strIdentityProofDocumentId=" + strIdentityProofDocumentId
				+ ", strIdentityProofDocumentValue=" + strIdentityProofDocumentValue + ", strIsCreditType="
				+ strIsCreditType + ", strKycUpdateRequired=" + strKycUpdateRequired + ", strAccountIssueDate="
				+ strAccountIssueDate + ", strLastloginDate=" + strLastloginDate + ", strAccountHolderName="
				+ strAccountHolderName + ", accountCategoryType=" + accountCategoryType + ", availableBalance="
				+ availableBalance + ", strIsRevolvingCredit=" + strIsRevolvingCredit + ", mccWiseGracePeriodInDays="
				+ mccWiseGracePeriodInDays + ", revolvingGracePeriodInDays=" + revolvingGracePeriodInDays
				+ ", strAccounTypeStatus=" + strAccounTypeStatus + ", strRevolvingCredit=" + strRevolvingCredit
				+ ", strBillingCycleDate=" + strBillingCycleDate + ", strGLAccountType=" + strGLAccountType
				+ ", strGLAccountNo=" + strGLAccountNo + ", strChargeType=" + strChargeType + ", strAmount=" + strAmount
				+ ", fromDate=" + fromDate + ", toDate=" + toDate + ", strDateOfRegistration=" + strDateOfRegistration
				+ ", strTimeOfRegistration=" + strTimeOfRegistration + ", strPaymentDueDate=" + strPaymentDueDate
				+ ", strActiveTier=" + strActiveTier + ", strTier1CummulativeBalance=" + strTier1CummulativeBalance
				+ ", strTier2CummulativeBalance=" + strTier2CummulativeBalance + ", strTier3CummulativeBalance="
				+ strTier3CummulativeBalance + ", strTier1DailyCumlimit=" + strTier1DailyCumlimit
				+ ", strTier2DailyCumlimit=" + strTier2DailyCumlimit + ", strTier3DailyCumlimit="
				+ strTier3DailyCumlimit + ", strAvailableTier1DailyCumlimit=" + strAvailableTier1DailyCumlimit
				+ ", strAvailableTier2DailyCumlimit=" + strAvailableTier2DailyCumlimit
				+ ", strAvailableTier3DailyCumlimit=" + strAvailableTier3DailyCumlimit + ", date=" + date + ", time="
				+ time + ", strCustPin=" + strCustPin + ", reason=" + reason + ", strTotalCount=" + strTotalCount
				+ ", cid=" + cid + "]";
	}

}
