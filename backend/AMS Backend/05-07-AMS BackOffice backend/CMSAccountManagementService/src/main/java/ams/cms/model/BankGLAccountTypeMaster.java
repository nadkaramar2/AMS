package ams.cms.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "bank_gl_account_type_master")
public class BankGLAccountTypeMaster implements Serializable
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "account_type")
	private String accountType;
	
	@Column(name = "account_number")
	private String accountNumber;
	
	@Column(name = "account_descr")
	private String accountDescr;
	 
	@Column(name = "account_name")
	private String accountName;
	
	@Column(name = "bank_code")
	private String bankCode;
	
	@Column(name = "branch_code")
	private String branchCode;
    
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
	@Column(name = "account_opened_date")
	private Date accountOpenedDate;

	public int getId()
	{
		return id;
	}

	public void setId(int id)
	{
		this.id = id;
	}

	public String getParticipantId()
	{
		return participantId;
	}

	public void setParticipantId(String participantId)
	{
		this.participantId = participantId;
	}

	public String getAccountType()
	{
		return accountType;
	}

	public void setAccountType(String accountType)
	{
		this.accountType = accountType;
	}

	public String getAccountNumber()
	{
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber)
	{
		this.accountNumber = accountNumber;
	}

	public String getAccountDescr()
	{
		return accountDescr;
	}

	public void setAccountDescr(String accountDescr)
	{
		this.accountDescr = accountDescr;
	}

	public String getAccountName()
	{
		return accountName;
	}

	public void setAccountName(String accountName)
	{
		this.accountName = accountName;
	}

	public String getBankCode()
	{
		return bankCode;
	}

	public void setBankCode(String bankCode)
	{
		this.bankCode = bankCode;
	}

	public String getBranchCode()
	{
		return branchCode;
	}

	public void setBranchCode(String branchCode)
	{
		this.branchCode = branchCode;
	}

	public Date getAccountOpenedDate()
	{
		return accountOpenedDate;
	}

	public void setAccountOpenedDate(Date accountOpenedDate)
	{
		this.accountOpenedDate = accountOpenedDate;
	}

	
}
