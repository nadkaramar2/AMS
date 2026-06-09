package ams.cms.api.response;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class BankAccountInfoResponse implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	private String message;
	private String accountNumber;
	private String accountCurrency;
	
	private Boolean success;
	
	private BigDecimal clearedBalance;
	private BigDecimal unclearedBalance;
	
	private Integer errorCode;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountCurrency() {
		return accountCurrency;
	}

	public void setAccountCurrency(String accountCurrency) {
		this.accountCurrency = accountCurrency;
	}

	public Boolean getSuccess() {
		return success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public BigDecimal getClearedBalance() {
		return clearedBalance;
	}

	public void setClearedBalance(BigDecimal clearedBalance) {
		this.clearedBalance = clearedBalance;
	}

	public BigDecimal getUnclearedBalance() {
		return unclearedBalance;
	}

	public void setUnclearedBalance(BigDecimal unclearedBalance) {
		this.unclearedBalance = unclearedBalance;
	}

	public Integer getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(Integer errorCode) {
		this.errorCode = errorCode;
	}	
}
