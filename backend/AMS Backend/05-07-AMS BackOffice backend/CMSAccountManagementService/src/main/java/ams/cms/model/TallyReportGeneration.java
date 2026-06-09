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

import org.hibernate.annotations.DynamicUpdate;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

@JsonAutoDetect
@Entity
@DynamicUpdate
@Table(name = "tally_control_account")
public class TallyReportGeneration {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;
	
	@Column(name = "time_of_generation")
	private Time timeOfGeneration;
	
	@Column(name = "control_account_balance")
//	private String controlAccountBalance;// based on transfer in and transfer out blance 
	private BigDecimal controlAccountBalance = new BigDecimal("0.00") ;
	
	@Column(name = "pool_account_balance")
//	private String poolAccountBalance;
	private BigDecimal poolAccountBalance = new BigDecimal("0.00") ;

	
	@Column(name = "account_type_total_balance")
//	private String accountTypeTotalBalance;
	private BigDecimal accountTypeTotalBalance = new BigDecimal("0.00") ;

	
	@Column(name = "gl_account_type_total_Balance")
//	private String glAccountTypeTotalBalance;
	private BigDecimal glAccountTypeTotalBalance = new BigDecimal("0.00") ;
	
	@Column(name = "date_of_generation")
	private Date dateOfGeneration;
	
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
	public BigDecimal getAccountTypeTotalBalance() {
		return accountTypeTotalBalance;
	}
	public void setAccountTypeTotalBalance(BigDecimal accountTypeTotalBalance) {
		this.accountTypeTotalBalance = accountTypeTotalBalance;
	}
	public BigDecimal getGlAccountTypeTotalBalance() {
		return glAccountTypeTotalBalance;
	}
	public void setGlAccountTypeTotalBalance(BigDecimal glAccountTypeTotalBalance) {
		this.glAccountTypeTotalBalance = glAccountTypeTotalBalance;
	}
	
}
