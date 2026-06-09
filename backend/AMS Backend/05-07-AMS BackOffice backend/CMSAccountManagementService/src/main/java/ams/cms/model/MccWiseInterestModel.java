package ams.cms.model;

import java.io.Serializable;
import java.math.BigDecimal;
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

@JsonAutoDetect
@Entity
@Table(name = "mcc_wise_interest")
public class MccWiseInterestModel implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantID;
	
	@Column(name = "account_type")
	private String strAccountType;
	
	@Column(name = "mcc_code")
	private String strMccCode;
	
	@Column(name = "interest_rate")
//	private String strInterestRate;
	private BigDecimal strInterestRate = new BigDecimal("0.00") ;
	
	@Column(name = "grace_period")
//	private String strGracePeriod;
	private BigInteger strGracePeriod = new BigInteger("0");
	
	@Column(name = "payment_received_within")
	private String strPaymentReceivedWithinDays;
	
	@Column(name = "amount_due_percentage")
//	private String strAmountDuePercentage;
	private BigDecimal strAmountDuePercentage = new BigDecimal("0.00") ;
	
	@Column(name = "late_payment_fees")
	private String strLatePaymentFees;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@Transient
	private double strTotalCount;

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

	public String getStrMccCode() {
		return strMccCode;
	}

	public void setStrMccCode(String strMccCode) {
		this.strMccCode = strMccCode;
	}
    
	
	public BigDecimal getStrInterestRate() {
		return strInterestRate;
	}

	public void setStrInterestRate(BigDecimal strInterestRate) {
		this.strInterestRate = strInterestRate;
	}

	public BigDecimal getStrAmountDuePercentage() {
		return strAmountDuePercentage;
	}

	public void setStrAmountDuePercentage(BigDecimal strAmountDuePercentage) {
		this.strAmountDuePercentage = strAmountDuePercentage;
	}

	
	public BigInteger getStrGracePeriod() {
		return strGracePeriod;
	}

	public void setStrGracePeriod(BigInteger strGracePeriod) {
		this.strGracePeriod = strGracePeriod;
	}

	public String getStrPaymentReceivedWithinDays() {
		return strPaymentReceivedWithinDays;
	}

	public void setStrPaymentReceivedWithinDays(String strPaymentReceivedWithinDays) {
		this.strPaymentReceivedWithinDays = strPaymentReceivedWithinDays;
	}
	public String getStrLatePaymentFees() {
		return strLatePaymentFees;
	}

	public void setStrLatePaymentFees(String strLatePaymentFees) {
		this.strLatePaymentFees = strLatePaymentFees;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
	
	
}
