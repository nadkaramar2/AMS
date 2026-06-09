package ams.cms.model;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@DynamicUpdate
@Table(name = "multi_currency_fee_type_master")
public class MultiCurrencyFeeTypeMaster 
{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "fee_type")
	private String  feeType;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "fee_description")
	private String  feeDescription;
	
	@Column(name = "is_flat_fee")
	private String isFlatFees;
	
	@Column(name = "fee_amt")
//	private double  feeAmt;
	private BigDecimal feeAmt = new BigDecimal("0.00") ;
	
	@Column(name = "is_percentage_fee")
	private String  isPercentageFee;
	
	@Column(name = "percentage_fee")
//	private double  percentageFee;
	private BigDecimal percentageFee = new BigDecimal("0.00") ;
	
	@Column(name = "gl_account_type")
	private String  glAccountType;
	
	@Column(name = "gl_account_number")
	private String  glAccountNumber;
	
	@Column(name = "gst_type")
	private String  gstType;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getFeeType() {
		return feeType;
	}

	public void setFeeType(String feeType) {
		this.feeType = feeType;
	}

	public String getFeeDescription() {
		return feeDescription;
	}

	public void setFeeDescription(String feeDescription) {
		this.feeDescription = feeDescription;
	}

	public String getIsFlatFees() {
		return isFlatFees;
	}

	public void setIsFlatFees(String isFlatFees) {
		this.isFlatFees = isFlatFees;
	}

	public BigDecimal getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(BigDecimal feeAmt) {
		this.feeAmt = feeAmt;
	}

	public void setPercentageFee(BigDecimal percentageFee) {
		this.percentageFee = percentageFee;
	}

	public String getIsPercentageFee() {
		return isPercentageFee;
	}

	public void setIsPercentageFee(String isPercentageFee) {
		this.isPercentageFee = isPercentageFee;
	}

    
	public BigDecimal getPercentageFee() {
		return percentageFee;
	}



	public String getGlAccountType() {
		return glAccountType;
	}

	public void setGlAccountType(String glAccountType) {
		this.glAccountType = glAccountType;
	}

	public String getGlAccountNumber() {
		return glAccountNumber;
	}

	public void setGlAccountNumber(String glAccountNumber) {
		this.glAccountNumber = glAccountNumber;
	}

	public String getGstType() {
		return gstType;
	}

	public void setGstType(String gstType) {
		this.gstType = gstType;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	
	
	

}
