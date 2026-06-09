package ams.cms.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Time;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "processor_type_master")
public class ProcessorTypeMaster implements Serializable
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "processor_id")
	private String processorId;
	
	@Column(name = "processor_name")
	private String processorName;
	
	@Column(name = "processor_fees")
//	private BigDecimal processorFees;
	private BigDecimal processorFees = new BigDecimal("0.00") ;
	
	@JsonFormat(pattern="HH:mm:ss")
	@Column(name = "settlement_time")
	private Time settlementTime;
	
	@Column(name = "bank_debit_gl_account_number")
	private String bankDebitGlAccountNumber;
	
	@Column(name = "bank_credit_gl_account_number")
	private String bankCreditGlAccountNumber;
	
	@Column(name = "is_stage3_txn_posting_at_ams") //default N
	private Character isStage3TxnPostingAtAms;
	
	@Column(name = "is_stage3_txn_posting_at_bank") //default N
	private Character isStage3TxnPostingAtBank;
	
	//added by parmod 
	@Column(name = "wallet_debit_gl_account_number")
	private String walletDebitGlAccountNumber;
	
	@Column(name = "wallet_credit_gl_account_number")
	private String walletCreditGlAccountNumber;
	
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date") 
	private Date createdDate;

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

	public String getProcessorId()
	{
		return processorId;
	}

	public void setProcessorId(String processorId)
	{
		this.processorId = processorId;
	}

	public String getProcessorName()
	{
		return processorName;
	}

	public void setProcessorName(String processorName)
	{
		this.processorName = processorName;
	}

	public BigDecimal getProcessorFees()
	{
		return processorFees;
	}

	public void setProcessorFees(BigDecimal processorFees)
	{
		this.processorFees = processorFees;
	}

	public Time getSettlementTime()
	{
		return settlementTime;
	}

	public void setSettlementTime(Time settlementTime)
	{
		this.settlementTime = settlementTime;
	}

	public String getBankDebitGlAccountNumber()
	{
		return bankDebitGlAccountNumber;
	}

	public void setBankDebitGlAccountNumber(String bankDebitGlAccountNumber)
	{
		this.bankDebitGlAccountNumber = bankDebitGlAccountNumber;
	}

	public String getBankCreditGlAccountNumber()
	{
		return bankCreditGlAccountNumber;
	}

	public void setBankCreditGlAccountNumber(String bankCreditGlAccountNumber)
	{
		this.bankCreditGlAccountNumber = bankCreditGlAccountNumber;
	}

	public Character getIsStage3TxnPostingAtAms()
	{
		return isStage3TxnPostingAtAms;
	}

	public void setIsStage3TxnPostingAtAms(Character isStage3TxnPostingAtAms)
	{
		this.isStage3TxnPostingAtAms = isStage3TxnPostingAtAms;
	}

	public Character getIsStage3TxnPostingAtBank()
	{
		return isStage3TxnPostingAtBank;
	}

	public void setIsStage3TxnPostingAtBank(Character isStage3TxnPostingAtBank)
	{
		this.isStage3TxnPostingAtBank = isStage3TxnPostingAtBank;
	}

	public Date getCreatedDate()
	{
		return createdDate;
	}

	public void setCreatedDate(Date createdDate)
	{
		this.createdDate = createdDate;
	}

	public String getWalletDebitGlAccountNumber() {
		return walletDebitGlAccountNumber;
	}

	public void setWalletDebitGlAccountNumber(String walletDebitGlAccountNumber) {
		this.walletDebitGlAccountNumber = walletDebitGlAccountNumber;
	}

	public String getWalletCreditGlAccountNumber() {
		return walletCreditGlAccountNumber;
	}

	public void setWalletCreditGlAccountNumber(String walletCreditGlAccountNumber) {
		this.walletCreditGlAccountNumber = walletCreditGlAccountNumber;
	}
	
	
	
}
