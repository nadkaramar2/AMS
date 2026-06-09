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
/*
 * Note -: same as that of AccountTransactionLimitation
 * created by ankit
 * */
@Entity
@Table(name="account_transaction_limit")
public class AccountTransactionLimit implements Serializable
{

	private static final long serialVersionUID = 9115872746167118453L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(columnDefinition = "TEXT", name = "id", unique = true)

	private long strId;
	@Column(name = "participant_id")

	private String strParticipantId;
	@Column(name = "account_type", unique = true)

	private String strAccountType;
	@Column(name = "single_txn_limit", unique = true)

	private BigDecimal strSingleTxnLimit;
	@Column(name = "daily_txn_limit", unique = true)

	private BigDecimal strDailyTxnLimit;
	@Column(name = "monthly_txn_limit", unique = true)

	private BigDecimal strMonthlyTxnLimit;
	@Column(name = "yearly_txn_limit", unique = true)

	private BigDecimal strYearlyTxnLimit;
	@Column(name = "creation_date", unique = true)

	private Date strCreationDate;
	@Column(name = "created_by", unique = true)
	
	private String strCreatedBy;
	public long getStrId() {
		return strId;
	}
	public void setStrId(long strId) {
		this.strId = strId;
	}
	public String getStrParticipantId() {
		return strParticipantId;
	}
	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}
	public String getStrAccountType() {
		return strAccountType;
	}
	public void setStrAccountType(String strAccountType) {
		this.strAccountType = strAccountType;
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
	public Date getStrCreationDate() {
		return strCreationDate;
	}
	public void setStrCreationDate(Date strCreationDate) {
		this.strCreationDate = strCreationDate;
	}
	public String getStrCreatedBy() {
		return strCreatedBy;
	}
	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}
}
