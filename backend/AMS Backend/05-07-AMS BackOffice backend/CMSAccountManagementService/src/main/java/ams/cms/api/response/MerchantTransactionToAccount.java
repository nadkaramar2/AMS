package ams.cms.api.response;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
//created by ankit 
public class MerchantTransactionToAccount
{

	private String strToAccountNumber;
	private String strTransactionAmount;     //single transaction amount
	private String strPGTransactionId;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+05:30")
	private Date strTranDate;				//date format not sure so comparison will get affected
	private String message;
	private String status;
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
