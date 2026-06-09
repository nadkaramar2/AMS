package ams.cms.model;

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
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@JsonAutoDetect
@Entity
@Table(name = "tier_account_master")
public class TierAccountMaster implements Serializable 
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "cust_id")
	private String strCustId;
	
	@Column(name = "account_type")
	private String strAccountType;
	
	@Column(name = "account_no")
	private String strAccountNo;
	
	@Column(name = "mobile_no")
	private String strMobileNo;
	
	@Column(name = "tier1_daily_cum_limit")
//	private double strTier1DailyCumlimit;
	private BigDecimal strTier1DailyCumlimit = new BigDecimal("0.00") ;
	
	@Column(name = "tier2_daily_cum_limit")
//	private double strTier2DailyCumlimit;
	private BigDecimal strTier2DailyCumlimit = new BigDecimal("0.00") ;

	
	@Column(name = "tier3_daily_cum_limit")
//	private double strTier3DailyCumlimit;
	private BigDecimal strTier3DailyCumlimit = new BigDecimal("0.00") ;

	
	@Column(name = "available_tier1_daily_cum_limit")
//	private double strAvailableTier1DailyCumlimit;
	private BigDecimal strAvailableTier1DailyCumlimit = new BigDecimal("0.00") ;
	
	@Column(name = "available_tier2_daily_cum_limit")
//	private double strAvailableTier2DailyCumlimit;
	private BigDecimal strAvailableTier2DailyCumlimit = new BigDecimal("0.00") ;

	
	@Column(name = "available_tier3_daily_cum_limit")
//	private double strAvailableTier3DailyCumlimit;
	private BigDecimal strAvailableTier3DailyCumlimit = new BigDecimal("0.00") ;

	
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "tier1_cummulative_balance")
	private BigDecimal tier1CummBalance = new BigDecimal("0.00") ;
	
	@Column(name = "tier2_cummulative_balance")
	private BigDecimal tier2CummBalance = new BigDecimal("0.00") ;
	
	@Column(name = "tier3_cummulative_balance")
	private BigDecimal tier3CummBalance = new BigDecimal("0.00") ;
	
	@Transient
	private String strCumulativeBalanceLimit;
	
	@Transient
	private String strActiveTier;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Transient
	private Date birthDate;
	
	
	@Transient
	private Double dailyAssignCummulativelimit;
	
	@Transient
	private Double availabledailyCummulativelimit;
	
	
	@Transient
	private Double assignCummulativeBalance;
	
	
	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrCustId() {
		return strCustId;
	}

	public void setStrCustId(String strCustId) {
		this.strCustId = strCustId;
	}

	public String getStrAccountType() {
		return strAccountType;
	}

	public void setStrAccountType(String strAccountType) {
		this.strAccountType = strAccountType;
	}

	public String getStrMobileNo() {
		return strMobileNo;
	}

	public void setStrMobileNo(String strMobileNo) {
		this.strMobileNo = strMobileNo;
	}
	
	public BigDecimal getStrTier1DailyCumlimit() {
		return strTier1DailyCumlimit;
	}

	public void setStrTier1DailyCumlimit(BigDecimal strTier1DailyCumlimit) {
		this.strTier1DailyCumlimit = strTier1DailyCumlimit;
	}

	public BigDecimal getStrTier2DailyCumlimit() {
		return strTier2DailyCumlimit;
	}

	public void setStrTier2DailyCumlimit(BigDecimal strTier2DailyCumlimit) {
		this.strTier2DailyCumlimit = strTier2DailyCumlimit;
	}

	public BigDecimal getStrTier3DailyCumlimit() {
		return strTier3DailyCumlimit;
	}

	public void setStrTier3DailyCumlimit(BigDecimal strTier3DailyCumlimit) {
		this.strTier3DailyCumlimit = strTier3DailyCumlimit;
	}

	public BigDecimal getStrAvailableTier1DailyCumlimit() {
		return strAvailableTier1DailyCumlimit;
	}

	public void setStrAvailableTier1DailyCumlimit(BigDecimal strAvailableTier1DailyCumlimit) {
		this.strAvailableTier1DailyCumlimit = strAvailableTier1DailyCumlimit;
	}

	public BigDecimal getStrAvailableTier2DailyCumlimit() {
		return strAvailableTier2DailyCumlimit;
	}

	public void setStrAvailableTier2DailyCumlimit(BigDecimal strAvailableTier2DailyCumlimit) {
		this.strAvailableTier2DailyCumlimit = strAvailableTier2DailyCumlimit;
	}

	public BigDecimal getStrAvailableTier3DailyCumlimit() {
		return strAvailableTier3DailyCumlimit;
	}

	public void setStrAvailableTier3DailyCumlimit(BigDecimal strAvailableTier3DailyCumlimit) {
		this.strAvailableTier3DailyCumlimit = strAvailableTier3DailyCumlimit;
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

	public String getStrAccountNo() {
		return strAccountNo;
	}

	public void setStrAccountNo(String strAccountNo) {
		this.strAccountNo = strAccountNo;
	}

	public String getStrActiveTier() {
		return strActiveTier;
	}

	public void setStrActiveTier(String strActiveTier) {
		this.strActiveTier = strActiveTier;
	}

	public BigDecimal getTier1CummBalance() {
		return tier1CummBalance;
	}

	public void setTier1CummBalance(BigDecimal tier1CummBalance) {
		this.tier1CummBalance = tier1CummBalance;
	}

	public BigDecimal getTier2CummBalance() {
		return tier2CummBalance;
	}

	public void setTier2CummBalance(BigDecimal tier2CummBalance) {
		this.tier2CummBalance = tier2CummBalance;
	}

	public BigDecimal getTier3CummBalance() {
		return tier3CummBalance;
	}

	public void setTier3CummBalance(BigDecimal tier3CummBalance) {
		this.tier3CummBalance = tier3CummBalance;
	}

	public String getStrCumulativeBalanceLimit() {
		return strCumulativeBalanceLimit;
	}

	public void setStrCumulativeBalanceLimit(String strCumulativeBalanceLimit) {
		this.strCumulativeBalanceLimit = strCumulativeBalanceLimit;
	}
	
	
	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}
	
    
	public Double getDailyAssignCummulativelimit() {
		return dailyAssignCummulativelimit;
	}

	public void setDailyAssignCummulativelimit(Double dailyAssignCummulativelimit) {
		this.dailyAssignCummulativelimit = dailyAssignCummulativelimit;
	}

	public Double getAvailabledailyCummulativelimit() {
		return availabledailyCummulativelimit;
	}

	public void setAvailabledailyCummulativelimit(Double availabledailyCummulativelimit) {
		this.availabledailyCummulativelimit = availabledailyCummulativelimit;
	}

	public Double getAssignCummulativeBalance() {
		return assignCummulativeBalance;
	}

	public void setAssignCummulativeBalance(Double assignCummulativeBalance) {
		this.assignCummulativeBalance = assignCummulativeBalance;
	}
	
	

	@Override
	public String toString() {
		return "TierAccountMaster [strID=" + strID + ", strCustId=" + strCustId + ", strAccountType=" + strAccountType
				+ ", strAccountNo=" + strAccountNo + ", strMobileNo=" + strMobileNo + ", strTier1DailyCumlimit="
				+ strTier1DailyCumlimit + ", strTier2DailyCumlimit=" + strTier2DailyCumlimit
				+ ", strTier3DailyCumlimit=" + strTier3DailyCumlimit + ", strAvailableTier1DailyCumlimit="
				+ strAvailableTier1DailyCumlimit + ", strAvailableTier2DailyCumlimit=" + strAvailableTier2DailyCumlimit
				+ ", strAvailableTier3DailyCumlimit=" + strAvailableTier3DailyCumlimit + ", strCreatedDate="
				+ strCreatedDate + ", strCreatedBy=" + strCreatedBy + ", tier1CummBalance=" + tier1CummBalance
				+ ", tier2CummBalance=" + tier2CummBalance + ", tier3CummBalance=" + tier3CummBalance
				+ ", strCumulativeBalanceLimit=" + strCumulativeBalanceLimit + ", strActiveTier=" + strActiveTier + "]";
	}
}
