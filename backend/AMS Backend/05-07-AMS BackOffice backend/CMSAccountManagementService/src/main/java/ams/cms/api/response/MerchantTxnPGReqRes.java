package ams.cms.api.response;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
//created by ankit 
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class MerchantTxnPGReqRes implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private String status;
	private String message;
	private String strToAccountNumber;
	private String strPGTransactionId;
	private String strTransactionAmount;   //single transaction amount
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+05:30")
	private Date strTranDate;//date format not sure so comparison will get affected
	
	public String getStrToAccountNumber()
	{
		return strToAccountNumber;
	}
	public void setStrToAccountNumber(String strToAccountNumber)
	{
		this.strToAccountNumber = strToAccountNumber;
	}
	public String getStrTransactionAmount()
	{
		return strTransactionAmount;
	}
	public void setStrTransactionAmount(String strTransactionAmount)
	{
		this.strTransactionAmount = strTransactionAmount;
	}
	public String getStrPGTransactionId()
	{
		return strPGTransactionId;
	}
	public void setStrPGTransactionId(String strPGTransactionId)
	{
		this.strPGTransactionId = strPGTransactionId;
	}
	public Date getStrTranDate()
	{
		return strTranDate;
	}
	public void setStrTranDate(Date strTranDate)
	{
		this.strTranDate = strTranDate;
	}
	public String getMessage()
	{
		return message;
	}
	public void setMessage(String message)
	{
		this.message = message;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
