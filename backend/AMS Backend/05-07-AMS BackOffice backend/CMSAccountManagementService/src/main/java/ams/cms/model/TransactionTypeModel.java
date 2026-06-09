package ams.cms.model;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@JsonAutoDetect
@Entity
@Table(name = "transaction_type_master")
public class TransactionTypeModel implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "txn_type_id")
	private String strTxnTypeId;
	
	@Column(name = "txn_type_description")
	private String strTxnTypeDescrp;
	
	@Column(name = "txn_type_keyword")
	private String strTxnTypeKeyWord;
	
	@Column(name = "processing_code")
	private String strProcessingCode;
	
	//---
	
	@Column(name = "gl_account_no")
	private String strGLAccountNo;
	
	@Column(name = "gl_account_type")
	private String strGLAccountType;
	
	@Column(name = "is_amt_zero")
	private String isZeroAmountAllow = "N";

	@Column(name = "is_msc_applicable" )
	private String isMscApplicable = "N";
	
	@Column(name = "is_stage2_txn")
	private String isStage2Txn  = "N";
	
	@Column(name = "is_stage3_txn")
	private String isStage3Txn  = "N";

	@Column(name = "is_txn_batch_required")
	private String isTxnBatchRequired  = "N";
	
	@Column(name = "is_stage2_control_transfer_in")
	private String isStage2ControlTransferIn  = "";
	
	@Column(name = "is_stage3_control_transfer_in")
	private String isStage3ControlTransferIn  = "";
	
	@Column(name = "is_process_batch_required")
	private String isProcessBatchRequired  = "N";
	
	@Column(name = "is_stage2_txn_posting_at_bank")
	private String isStage2TxnPostingAtBank  = "N";
	
	@Column(name = "is_stage3_txn_posting_at_bank")
	private String isStage3TxnPostingAtBank  = "N";
	
	@Column(name = "is_stage2_txn_posting_at_ams")
	private String isStage2TxnPostingAms  = "N";
	
	@Column(name = "is_stage3_txn_posting_at_ams")
	private String isStage3TxnPostingAms  = "N";
	
	@Column(name = "stage2_bank_debit_gl_account_number")
	private String stage2BankDebitGlAccountNumber;
	
	@Column(name = "stage2_bank_credit_gl_account_number")
	private String stage2BankCredittGlAccountNumber;
	
	@Column(name = "stage2_wallet_debit_gl_account_number")
	private String stage2WalletDebitGlAccountNumber;
	
	@Column(name = "stage2_wallet_credit_gl_account_number")
	private String stage2WalletCreditGlAccountNumber;
	
	@Column(name = "stage3_bank_debit_gl_account_number")
	private String stage3BankDebitGlAccountNumber;
	
	@Column(name = "stage3_bank_credit_gl_account_number")
	private String stage3BankCreditGlAccountNumber;
	
	@Column(name = "stage3_wallet_debit_gl_account_number")
	private String stage3WalletDebitGlAccountNumber;
    
	@Column(name = "stage3_wallet_credit_gl_account_number")
	private String stage3WalletCreditGlAccountNumber;
	
	@Column(name = "msc_type")
	private String mscType;
	
	@Column(name="allow_common_montra_id")
	private String allowCommonMontraId="N";
	
	@Transient
	private double strTotalCount;
	
    
	@Column(name = "is_processor_applicable")
	private String processorApplicable= "Y";
	
	// Added By pramod S
	
	@Column(name = "is_stage2_gl_debit_acc" )
	private String isStage2GlDebitAcc = "";
	
	@Column(name = "is_stage2_gl_credit_acc" )
	private String isStage2GlCreditAcc = "";
	
	@Column(name = "stage2_debit_acc_no" )
	private String stage2DebitAccNo;

	@Column(name = "stage2_credit_acc_no" )
	private String stage2CreditAccNo;
	
	@Column(name = "is_stage3_gl_debit_acc" )
	private String isStage3GlDebitAcc= "";
	
	@Column(name = "is_stage3_gl_credit_acc" )
	private String isStage3GlCreditAcc= "";
	
	@Column(name = "stage3_debit_acc_no" )
	private String stage3DebitAccNo;
	
	@Column(name = "stage3_credit_acc_no" )
	private String stage3CreditAccNo;
	// Pramod Shirke
	
	// Added by Pramod Shirke
	@Column(name = "is_merchant_txn_allowed")
	private String isMerchantTxnAllowed= "N";
	
	@Column(name = "is_hold_amount_applicable")
	private String isHoldAmountApplicable= "N";
	
	@Column(name = "is_interest_payable_applicable" )
	private String isInterestPayableApplicable= "N";
	
	//@Column(name = "interest_percentage" )
	//private String interestPercent;
	
	@Column(name = "interest_percentage")
	private BigDecimal interestPercentage = new BigDecimal("0.00");
	// Pramod
	
	@Column(name = "stage2_processor_fees_applicable")
	private String stage2ProcessorFeesApplicable;
	
	@Column(name = "stage2_interest_payable_posting_applicable")
	private String stage2InterestPayablePostingApplicable;
	
	@Column (name = "is_stage2_release_hold")
	private String stage2HoldRelease;
	
	@Column(name = "stage3_processor_fees_applicable")
	private String stage3ProcessorFeesApplicable;
	
	@Column(name = "stage3_interest_payable_posting_applicable")
	private String stage3InterestPayablePostingApplicable;
	
	@Column (name = "is_stage3_release_hold")
	private String stage3HoldRelease;
	// Added by Pramod Shirke
	
    // Added by Pramod For Convenience type
	@Column(name = "is_convenience_applicable")
	private String isConvenienceApplicable = "N";
	
	@Column (name = "convenience_fee_type")
	private String conveniencefeeType;
	
	// Added by Pramod For Levy type
	@Column(name = "is_levy_fee_applicable")
    private String isLevyFeeApplicable;
	
	@Column(name = "levy_fee_type")
    private String levyFeeType;
	
	public String getIsInterestPayableApplicable() {
		return isInterestPayableApplicable;
	}
    
	public BigDecimal getInterestPercentage() {
		return interestPercentage;
	}

	public void setInterestPercentage(BigDecimal interestPercentage) {
		this.interestPercentage = interestPercentage;
	}

	public void setIsInterestPayableApplicable(String isInterestPayableApplicable) {
		this.isInterestPayableApplicable = isInterestPayableApplicable;
	}

	public String getStage2ProcessorFeesApplicable() {
		return stage2ProcessorFeesApplicable;
	}

	public void setStage2ProcessorFeesApplicable(String stage2ProcessorFeesApplicable) {
		this.stage2ProcessorFeesApplicable = stage2ProcessorFeesApplicable;
	}

	public String getStage2InterestPayablePostingApplicable() {
		return stage2InterestPayablePostingApplicable;
	}

	public void setStage2InterestPayablePostingApplicable(String stage2InterestPayablePostingApplicable) {
		this.stage2InterestPayablePostingApplicable = stage2InterestPayablePostingApplicable;
	}

	public String getStage2HoldRelease() {
		return stage2HoldRelease;
	}

	public void setStage2HoldRelease(String stage2HoldRelease) {
		this.stage2HoldRelease = stage2HoldRelease;
	}

	public String getStage3ProcessorFeesApplicable() {
		return stage3ProcessorFeesApplicable;
	}

	public void setStage3ProcessorFeesApplicable(String stage3ProcessorFeesApplicable) {
		this.stage3ProcessorFeesApplicable = stage3ProcessorFeesApplicable;
	}

	public String getStage3InterestPayablePostingApplicable() {
		return stage3InterestPayablePostingApplicable;
	}

	public void setStage3InterestPayablePostingApplicable(String stage3InterestPayablePostingApplicable) {
		this.stage3InterestPayablePostingApplicable = stage3InterestPayablePostingApplicable;
	}

	public String getStage3HoldRelease() {
		return stage3HoldRelease;
	}

	public void setStage3HoldRelease(String stage3HoldRelease) {
		this.stage3HoldRelease = stage3HoldRelease;
	}

	public String getStage2DebitAccNo() {
		return stage2DebitAccNo;
	}

	public void setStage2DebitAccNo(String stage2DebitAccNo) {
		this.stage2DebitAccNo = stage2DebitAccNo;
	}

	public String getStage2CreditAccNo() {
		return stage2CreditAccNo;
	}

	public void setStage2CreditAccNo(String stage2CreditAccNo) {
		this.stage2CreditAccNo = stage2CreditAccNo;
	}

	public String getStage3DebitAccNo() {
		return stage3DebitAccNo;
	}

	public void setStage3DebitAccNo(String stage3DebitAccNo) {
		this.stage3DebitAccNo = stage3DebitAccNo;
	}

	public String getStage3CreditAccNo() {
		return stage3CreditAccNo;
	}

	public void setStage3CreditAccNo(String stage3CreditAccNo) {
		this.stage3CreditAccNo = stage3CreditAccNo;
	}

	public String getStrID() {
		return strID;
	}

	public String getIsMerchantTxnAllowed() {
		return isMerchantTxnAllowed;
	}

	public void setIsMerchantTxnAllowed(String isMerchantTxnAllowed) {
		this.isMerchantTxnAllowed = isMerchantTxnAllowed;
	}

	public String getIsHoldAmountApplicable() {
		return isHoldAmountApplicable;
	}

	public void setIsHoldAmountApplicable(String isHoldAmountApplicable) {
		this.isHoldAmountApplicable = isHoldAmountApplicable;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStrTxnTypeId() {
		return strTxnTypeId;
	}

	public void setStrTxnTypeId(String strTxnTypeId) {
		this.strTxnTypeId = strTxnTypeId;
	}

	public String getStrTxnTypeDescrp() {
		return strTxnTypeDescrp;
	}

	public void setStrTxnTypeDescrp(String strTxnTypeDescrp) {
		this.strTxnTypeDescrp = strTxnTypeDescrp;
	}

	public String getStrTxnTypeKeyWord() {
		return strTxnTypeKeyWord;
	}

	public void setStrTxnTypeKeyWord(String strTxnTypeKeyWord) {
		this.strTxnTypeKeyWord = strTxnTypeKeyWord;
	}

	public String getStrProcessingCode() {
		return strProcessingCode;
	}

	public void setStrProcessingCode(String strProcessingCode) {
		this.strProcessingCode = strProcessingCode;
	}

	public String getStrGLAccountNo() {
		return strGLAccountNo;
	}

	public void setStrGLAccountNo(String strGLAccountNo) {
		this.strGLAccountNo = strGLAccountNo;
	}

	public String getStrGLAccountType() {
		return strGLAccountType;
	}

	public void setStrGLAccountType(String strGLAccountType) {
		this.strGLAccountType = strGLAccountType;
	}
	
    public String getIsZeroAmountAllow() {
		return isZeroAmountAllow;
	}

	public void setIsZeroAmountAllow(String isZeroAmountAllow) {
		this.isZeroAmountAllow = isZeroAmountAllow;
	}

	public String getIsMscApplicable() {
		return isMscApplicable;
	}

	public void setIsMscApplicable(String isMscApplicable) {
		this.isMscApplicable = isMscApplicable;
	}

	public String getIsStage2Txn() {
		return isStage2Txn;
	}

	public void setIsStage2Txn(String isStage2Txn) {
		this.isStage2Txn = isStage2Txn;
	}

	public String getIsStage3Txn() {
		return isStage3Txn;
	}

	public void setIsStage3Txn(String isStage3Txn) {
		this.isStage3Txn = isStage3Txn;
	}

	public String getIsTxnBatchRequired() {
		return isTxnBatchRequired;
	}

	public void setIsTxnBatchRequired(String isTxnBatchRequired) {
		this.isTxnBatchRequired = isTxnBatchRequired;
	}

/*	public String getIsControlTransferIn() {
		return isControlTransferIn;
	}

	public void setIsControlTransferIn(String isControlTransferIn) {
		this.isControlTransferIn = isControlTransferIn;
	}
*/
	public String getIsStage2ControlTransferIn() {
		return isStage2ControlTransferIn;
	}

	public void setIsStage2ControlTransferIn(String isStage2ControlTransferIn) {
		this.isStage2ControlTransferIn = isStage2ControlTransferIn;
	}

	public String getIsStage3ControlTransferIn() {
		return isStage3ControlTransferIn;
	}

	public void setIsStage3ControlTransferIn(String isStage3ControlTransferIn) {
		this.isStage3ControlTransferIn = isStage3ControlTransferIn;
	}

	public String getIsProcessBatchRequired() {
		return isProcessBatchRequired;
	}

	public void setIsProcessBatchRequired(String isProcessBatchRequired) {
		this.isProcessBatchRequired = isProcessBatchRequired;
	}

	public String getIsStage2TxnPostingAtBank() {
		return isStage2TxnPostingAtBank;
	}

	public void setIsStage2TxnPostingAtBank(String isStage2TxnPostingAtBank) {
		this.isStage2TxnPostingAtBank = isStage2TxnPostingAtBank;
	}

	public String getIsStage3TxnPostingAtBank() {
		return isStage3TxnPostingAtBank;
	}

	public void setIsStage3TxnPostingAtBank(String isStage3TxnPostingAtBank) {
		this.isStage3TxnPostingAtBank = isStage3TxnPostingAtBank;
	}

	public String getIsStage2TxnPostingAms() {
		return isStage2TxnPostingAms;
	}

	public void setIsStage2TxnPostingAms(String isStage2TxnPostingAms) {
		this.isStage2TxnPostingAms = isStage2TxnPostingAms;
	}

	public String getIsStage3TxnPostingAms() {
		return isStage3TxnPostingAms;
	}

	public void setIsStage3TxnPostingAms(String isStage3TxnPostingAms) {
		this.isStage3TxnPostingAms = isStage3TxnPostingAms;
	}

	public String getStage2BankDebitGlAccountNumber() {
		return stage2BankDebitGlAccountNumber;
	}

	public void setStage2BankDebitGlAccountNumber(String stage2BankDebitGlAccountNumber) {
		this.stage2BankDebitGlAccountNumber = stage2BankDebitGlAccountNumber;
	}

	public String getStage2BankCredittGlAccountNumber() {
		return stage2BankCredittGlAccountNumber;
	}

	public void setStage2BankCredittGlAccountNumber(String stage2BankCredittGlAccountNumber) {
		this.stage2BankCredittGlAccountNumber = stage2BankCredittGlAccountNumber;
	}

	public String getStage2WalletDebitGlAccountNumber() {
		return stage2WalletDebitGlAccountNumber;
	}

	public void setStage2WalletDebitGlAccountNumber(String stage2WalletDebitGlAccountNumber) {
		this.stage2WalletDebitGlAccountNumber = stage2WalletDebitGlAccountNumber;
	}

	public String getStage2WalletCreditGlAccountNumber() {
		return stage2WalletCreditGlAccountNumber;
	}

	public void setStage2WalletCreditGlAccountNumber(String stage2WalletCreditGlAccountNumber) {
		this.stage2WalletCreditGlAccountNumber = stage2WalletCreditGlAccountNumber;
	}

	public String getStage3BankDebitGlAccountNumber() {
		return stage3BankDebitGlAccountNumber;
	}

	public void setStage3BankDebitGlAccountNumber(String stage3BankDebitGlAccountNumber) {
		this.stage3BankDebitGlAccountNumber = stage3BankDebitGlAccountNumber;
	}

	public String getStage3BankCreditGlAccountNumber() {
		return stage3BankCreditGlAccountNumber;
	}

	public void setStage3BankCreditGlAccountNumber(String stage3BankCreditGlAccountNumber) {
		this.stage3BankCreditGlAccountNumber = stage3BankCreditGlAccountNumber;
	}

	public String getStage3WalletDebitGlAccountNumber() {
		return stage3WalletDebitGlAccountNumber;
	}

	public void setStage3WalletDebitGlAccountNumber(String stage3WalletDebitGlAccountNumber) {
		this.stage3WalletDebitGlAccountNumber = stage3WalletDebitGlAccountNumber;
	}

	public String getStage3WalletCreditGlAccountNumber() {
		return stage3WalletCreditGlAccountNumber;
	}

	public void setStage3WalletCreditGlAccountNumber(String stage3WalletCreditGlAccountNumber) {
		this.stage3WalletCreditGlAccountNumber = stage3WalletCreditGlAccountNumber;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	public String getMscType() {
		return mscType;
	}

	public void setMscType(String mscType) {
		this.mscType = mscType;
	}

	public String getProcessorApplicable() {
		return processorApplicable;
	}

	public void setProcessorApplicable(String processorApplicable) {
		this.processorApplicable = processorApplicable;
	}

	public String getIsStage2GlDebitAcc() {
		return isStage2GlDebitAcc;
	}

	public void setIsStage2GlDebitAcc(String isStage2GlDebitAcc) {
		this.isStage2GlDebitAcc = isStage2GlDebitAcc;
	}

	public String getIsStage2GlCreditAcc() {
		return isStage2GlCreditAcc;
	}

	public void setIsStage2GlCreditAcc(String isStage2GlCreditAcc) {
		this.isStage2GlCreditAcc = isStage2GlCreditAcc;
	}

	public String getIsStage3GlDebitAcc() {
		return isStage3GlDebitAcc;
	}

	public void setIsStage3GlDebitAcc(String isStage3GlDebitAcc) {
		this.isStage3GlDebitAcc = isStage3GlDebitAcc;
	}

	public String getIsStage3GlCreditAcc() {
		return isStage3GlCreditAcc;
	}

	public void setIsStage3GlCreditAcc(String isStage3GlCreditAcc) {
		this.isStage3GlCreditAcc = isStage3GlCreditAcc;
	}

	public String getIsConvenienceApplicable() {
		return isConvenienceApplicable;
	}

	public void setIsConvenienceApplicable(String isConvenienceApplicable) {
		this.isConvenienceApplicable = isConvenienceApplicable;
	}

	public String getIsLevyFeeApplicable() {
		return isLevyFeeApplicable;
	}

	public void setIsLevyFeeApplicable(String isLevyFeeApplicable) {
		this.isLevyFeeApplicable = isLevyFeeApplicable;
	}

	public String getLevyFeeType() {
		return levyFeeType;
	}

	public void setLevyFeeType(String levyFeeType) {
		this.levyFeeType = levyFeeType;
	}

	public String getConveniencefeeType() {
		return conveniencefeeType;
	}

	public void setConveniencefeeType(String conveniencefeeType) {
		this.conveniencefeeType = conveniencefeeType;
	}

	public String getAllowCommonMontraId() {
		return allowCommonMontraId;
	}

	public void setAllowCommonMontraId(String allowCommonMontraId) {
		this.allowCommonMontraId = allowCommonMontraId;
	}


}
