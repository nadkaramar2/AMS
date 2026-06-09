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

@JsonAutoDetect
@Entity
@Table(name = "multi_currency_wallet_account_master")
public class MultiCurrencyWalletAccountMaster implements Serializable
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "account_type")
	private String strAccountType;
	
	@Column(name = "account_number")
	private String strAccountNumber;
	
	@Column(name = "currency_wallet_account_number")
	private String strCurrencyWalletAccountNumber;
	
	@Column(name = "closing_balance")
//	private Double strClosingBalance;
	private BigDecimal strClosingBalance = new BigDecimal("0.00") ;; 

	@Column(name = "priority")
	private String  strPriority;
	
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Column(name = "currency_code")
	private String strCurrencyCode;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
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

	public BigDecimal getStrClosingBalance() {
		return strClosingBalance;
	}

	public void setStrClosingBalance(BigDecimal strClosingBalance) {
		this.strClosingBalance = strClosingBalance;
	}

	public String getStrPriority() {
		return strPriority;
	}

	public void setStrPriority(String strPriority) {
		this.strPriority = strPriority;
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

	public String getStrCurrencyCode() {
		return strCurrencyCode;
	}

	public void setStrCurrencyCode(String strCurrencyCode) {
		this.strCurrencyCode = strCurrencyCode;
	}

	public String getStrCurrencyWalletAccountNumber() {
		return strCurrencyWalletAccountNumber;
	}

	public void setStrCurrencyWalletAccountNumber(String strCurrencyWalletAccountNumber) {
		this.strCurrencyWalletAccountNumber = strCurrencyWalletAccountNumber;
	}
	
	
}
