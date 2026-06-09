package ams.cms.model;

import java.math.BigDecimal;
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
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@JsonAutoDetect
@Entity
@DynamicUpdate
@Table(name = "control_account_tally_details")
public class ControlAccountTallyDetails
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;	
	
	
	@Column(name = "date_of_generation")
	private Date dateOfGeneration;
	
	@Column(name = "time_of_generation")
	private Time timeOfGeneration;
	
	@Column(name = "control_account_balance")
	private BigDecimal controlAccountBalance = new BigDecimal("0.00");
	
	@Column(name = "pool_account_balance")
	private BigDecimal poolAccountBalance = new BigDecimal("0.00");
	
	@Column(name = "account_type")
	private String accountType;
	
	@Column(name = "account_type_balance")
	private BigDecimal accountTypeBalance = new BigDecimal("0.00");
	
	@Column(name = "third_party_allow")
	private String thirdPartyAllow;
	
	
	@Transient
	private String totalAccountTypeBalance;
	
	@Transient
	private String totalGlAccountTypeBalance;
	
	@Transient
	private String date;
	
	@Transient
	private String time;

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getDateOfGeneration() {
		return dateOfGeneration;
	}

	public void setDateOfGeneration(Date dateOfGeneration) {
		this.dateOfGeneration = dateOfGeneration;
	}

	public Time getTimeOfGeneration() {
		return timeOfGeneration;
	}

	public void setTimeOfGeneration(Time timeOfGeneration) {
		this.timeOfGeneration = timeOfGeneration;
	}

	public BigDecimal getControlAccountBalance() {
		return controlAccountBalance;
	}

	public void setControlAccountBalance(BigDecimal controlAccountBalance) {
		this.controlAccountBalance = controlAccountBalance;
	}

	public BigDecimal getPoolAccountBalance() {
		return poolAccountBalance;
	}

	public void setPoolAccountBalance(BigDecimal poolAccountBalance) {
		this.poolAccountBalance = poolAccountBalance;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public BigDecimal getAccountTypeBalance() {
		return accountTypeBalance;
	}

	public void setAccountTypeBalance(BigDecimal accountTypeBalance) {
		this.accountTypeBalance = accountTypeBalance;
	}

	public String getThirdPartyAllow() {
		return thirdPartyAllow;
	}

	public void setThirdPartyAllow(String thirdPartyAllow) {
		this.thirdPartyAllow = thirdPartyAllow;
	}

	public String getTotalAccountTypeBalance() {
		return totalAccountTypeBalance;
	}

	public void setTotalAccountTypeBalance(String totalAccountTypeBalance) {
		this.totalAccountTypeBalance = totalAccountTypeBalance;
	}

	public String getTotalGlAccountTypeBalance() {
		return totalGlAccountTypeBalance;
	}

	public void setTotalGlAccountTypeBalance(String totalGlAccountTypeBalance) {
		this.totalGlAccountTypeBalance = totalGlAccountTypeBalance;
	}
	
	
}
