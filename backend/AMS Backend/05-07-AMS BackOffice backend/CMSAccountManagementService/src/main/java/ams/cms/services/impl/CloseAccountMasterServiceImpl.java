package ams.cms.services.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.handler.TransactionHandlerAPI;
import ams.cms.api.model.AccountMaster;

import ams.cms.config.TransactionConfig;
import ams.cms.config.TransactionIdCreationConfigDao;
import ams.cms.dao.AccountMasterDao;
import ams.cms.dao.AccountStatementDao;
import ams.cms.dao.AccountTranMasterDao;
import ams.cms.dao.AccountTypeMasterDao;
import ams.cms.dao.CloseAccountMasterDao;
import ams.cms.dao.GLAccountStatementDao;
import ams.cms.dao.GLAccountTypeMasterDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.BeneficiaryTxnMaster;
import ams.cms.model.CloseAccountMaster;
import ams.cms.model.CloseAccountResponse;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.TransactionTypeModel;
import ams.cms.notification.EmailTemplate;
import ams.cms.notification.SmsHandler;
import ams.cms.notification.email.EmailService;
import ams.cms.services.BeneficiaryTxnMasterService;
import ams.cms.services.CloseAccountMasterService;
import ams.cms.services.GLAccountTypeMasterService;
import ams.cms.services.TransactionTypeService;
import ams.cms.util.ProcessResponse;
import ams.cms.utility.Utils;

@Service
public class CloseAccountMasterServiceImpl implements CloseAccountMasterService 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(CloseAccountMasterServiceImpl.class);

	@Autowired
	private CloseAccountMasterDao closeAccountMasterDao;

	@Autowired
	private AccountMasterDao accountMasterDao;

	@Autowired
	private EmailService emailService;

	@Autowired
	private GLAccountStatementDao glAccountStatementDao;
	
	@Autowired
	private AccountTypeMasterDao accountTypeMasterDao;

	@Autowired
	private GLAccountTypeMasterDao glAccountTypeMasterDao;

	@Autowired
	private AccountTranMasterDao accountTranMasterDao;

	@Autowired
	private AccountStatementDao accountStatementDao;

	@Autowired
	private BeneficiaryTxnMasterService beneficiaryTxnMasterService;
	
	@Autowired
	private TransactionIdCreationConfigDao transactionIdCreationConfigDao;
	
	@Autowired
	TransactionHandlerAPI transactionHandlerAPI;
	
	@Autowired
	private TransactionTypeService transactionTypeService;
	
	@Autowired
	private GLAccountTypeMasterService glAccountTypeMasterService;
	
	@Autowired
	private SmsHandler smsHandler;

	@Override
	public CloseAccountResponse saveCloseAccountData(CloseAccountMaster closeAccountMaster) 
	{
		CloseAccountResponse closeAccountResponse = new CloseAccountResponse();
		closeAccountResponse.setCode("S0000");
		closeAccountResponse.setStatus("Success");
		try
		{
			// check if Account Request is All ready Ther or not 
			 CloseAccountMaster closeAccountMasterObj = getCloseAccountMasterByAccountNumber(closeAccountMaster);
			 if(closeAccountMasterObj != null && closeAccountMasterObj.getStrAccountNumber() !=null) 
			 {
				    closeAccountResponse.setCode("E0000");
					closeAccountResponse.setStatus("Failed");
					closeAccountResponse.setMsg("Account is Already Request For Close .");
					return closeAccountResponse;
			 }
			 
			String tranId = transactionIdCreationConfigDao.getTransactionId();
			
			closeAccountMaster.setTransactionId(tranId);
			closeAccountMaster.setClosureReqDate(Utils.getCurrentDate());
			closeAccountMaster.setClosureReqTime(Utils.getFormattedCurrentTime());
			closeAccountMaster.setRequestStatus("pending");
			
			CloseAccountMaster closerAccountMaster = saveCloseAccountMaster(closeAccountMaster);
			
			if (closerAccountMaster!=null && closerAccountMaster.getStrID()!=null) 
			{
				AccountMaster accountMaster = new AccountMaster();
				accountMaster.setStrAccountNumber(closeAccountMaster.getStrAccountNumber());
				accountMaster.setStrStatus("PreClosure");
				accountMaster.setStrPreClosureDate(Utils.getCurrentDate());
				int updateResult =	accountMasterDao.updateAccountStatus(accountMaster);
				
				if (updateResult > 0) 
				{
					sendMailToGroup(closerAccountMaster);
					
					sendSMStoCustomer(closerAccountMaster);
				}
				else
				{
					closeAccountResponse.setCode("E0000");
					closeAccountResponse.setStatus("Failed");
					closeAccountResponse.setMsg("Issue while updating account status of closure.");
				}
			}
			else
			{
				closeAccountResponse.setCode("E0000");
				closeAccountResponse.setStatus("Failed");
				closeAccountResponse.setMsg("Issue while adding closure request data.");
			}
		
		}
		catch (Exception e) 
		{
			closeAccountResponse.setCode("E0000");
			closeAccountResponse.setStatus("Failed");
			closeAccountResponse.setMsg("Internal Server Error.");
			amsLogger.writeExceptionLog("In saveCloseAccountData Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return closeAccountResponse;
	}

	private void sendMailToGroup(CloseAccountMaster closerAccountMaster) 
	{
		try 
		{
			StringBuilder bodyMsg = new StringBuilder("Dear User,");
			bodyMsg.append("<br/><br/>");
			bodyMsg.append("Account Closure has been initiated by Maker ");
			bodyMsg.append(closerAccountMaster.getMakerUserId());
			bodyMsg.append(" on " );
			bodyMsg.append(Utils.simpleDateFormat4.format(closerAccountMaster.getClosureReqDate()));
			bodyMsg.append(" ");
			bodyMsg.append(Utils.simpleTimeFormat1.format(closerAccountMaster.getClosureReqTime()));
			bodyMsg.append(" for ");
			bodyMsg.append(closerAccountMaster.getStrAccountType());
			bodyMsg.append(" having account Number ");
			bodyMsg.append(closerAccountMaster.getStrAccountNumber());
			bodyMsg.append(" of ");
			bodyMsg.append( closerAccountMaster.getCurrentAccountTier());
			bodyMsg.append(" of Mr/Mrs ");
			bodyMsg.append( closerAccountMaster.getAccountHolderName());
			bodyMsg.append(" having balance of ");
			bodyMsg.append(closerAccountMaster.getCurrentAccountBalance());
			bodyMsg.append(".");
			bodyMsg.append("<br/>");
			bodyMsg.append("<br/>");
			bodyMsg.append("Please note the reason for ");
			bodyMsg.append(closerAccountMaster.getClosureReason());
			bodyMsg.append(".");
			bodyMsg.append("<br/>");
			bodyMsg.append("Kindly log into back-office and Approve/Reject the Closure request.");
			
			String emailSubject = "Account Closure Request";
			System.out.println(bodyMsg.toString());
			sendMailToMultiplePerson(bodyMsg.toString(), emailSubject);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("In sendMailToGroup Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
	}
	
	private void sendSMStoCustomer(CloseAccountMaster closeAccountMaster) 
	{
		try
		{
			StringBuilder SmsbodyMsg = new StringBuilder("Dear Mr/Mrs " + closeAccountMaster.getAccountHolderName() + "your account closure process has been initiated for");
			SmsbodyMsg.append(" " + closeAccountMaster.getStrAccountType() + " " + closeAccountMaster.getRecipientAccountNo() + ". Your Balance amount will be transferred to " + closeAccountMaster.getRecipientAccountNo());
			SmsbodyMsg.append(" You will receive the confirmation shortly once the account is closed by the concerned authority and the balance transferred to respective account.");
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("In sendSMStoCustomer Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
	}
	
	private void sendMailToMultiplePerson(String bodyMsg, String subject) 
	{
		try 
		{
			ArrayList<String> toMailId = Utils.getGroupMailId();
			EmailTemplate emailTemplate = Utils.getEmailTemplateForSendMailToMultiple("contactus@amstechnologies.com", toMailId, subject, bodyMsg);
			emailService.sendSimpleHtmlContentMessage(emailTemplate);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
	}

	@Override
	public CloseAccountResponse makerProcessToAccountClouser(CloseAccountMaster closeAccountMasterObject) throws Exception 
	{	
		final String tranModeDebit = "DEBIT";
		final String tranTypeDebit = "WDL";

		final String tranModeCredit = "CREDIT";
		final String tranTypeCredit = "DPT";
		final String naration = "Amount Transfer Successfully.";
		
		CloseAccountResponse closeAccountResponse = new CloseAccountResponse();
		closeAccountResponse.setStatus("S0000");
		closeAccountResponse.setMsg("Successful");
		
		//1 > get data based on account No and cust Id and approve or reject 
		CloseAccountMaster closeAccountMaster =  getCloseAccountMasterDetails(closeAccountMasterObject);
		if(closeAccountMaster != null) 
		{
			if(closeAccountMaster.getAccountClosedDate() == null && closeAccountMaster.getAccountClosedTime() == null)
			{
			//set the following details
			closeAccountMaster.setRequestStatus(closeAccountMasterObject.getRequestStatus());
			closeAccountMaster.setReasonForRejection(closeAccountMasterObject.getStrRejectedReason());
			
		AccountMaster accountMaster = new AccountMaster();
		accountMaster.setStrAccountNumber(closeAccountMaster.getStrAccountNumber());
		AccountMaster accountMasterData = accountMasterDao.getAccountMasterByAccountNumber(accountMaster);
		if(accountMasterData != null && accountMasterData.getStrAccountNumber() != null && accountMasterData.getStrAccountType() != null && accountMasterData.getStrClosingBalance() != null)
		{

		// based on approve or reject
		if (closeAccountMaster.getRequestStatus().equalsIgnoreCase("approve")) 
		{
			GLAccountTypeMaster ctrGlAccountTypeMaster = new GLAccountTypeMaster();
			ctrGlAccountTypeMaster.setStrGLAccountType("CTR");
			ctrGlAccountTypeMaster = glAccountTypeMasterService.getSingleGLAccountTypeMasterObj(ctrGlAccountTypeMaster);
			if(ctrGlAccountTypeMaster != null) 
			{	
			accountMasterData.setStrStatus("Closed");
			//accountMasterData.setStrClosingBalance("0");
			accountMasterDao.updateAccountStatus(accountMasterData);

			//Calling From Account Linked Gl Account Type 
			AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
			accountTypeMaster.setStrAccountType(accountMasterData.getStrAccountType());
			AccountTypeMaster accountTypeMasterData = accountTypeMasterDao.getAccountTypeObject(accountTypeMaster);
			if (accountTypeMasterData != null) 
			{
			
				//Calling Third Party Linked Account Not Found 
				GLAccountTypeMaster glAccountTypeMaster = new GLAccountTypeMaster();
				glAccountTypeMaster.setStrAccountNumber(accountTypeMasterData.getStrGLAccountNumber());
				glAccountTypeMaster.setStrGLAccountType(accountTypeMasterData.getStrGLAccountType());
				GLAccountTypeMaster thirdPartyLinkedGlAccountType = glAccountTypeMasterDao.getSingleGLAccountTypeMasterObj(glAccountTypeMaster);
				if (thirdPartyLinkedGlAccountType != null) 
				{

					// calling Txn Type Based on Txn Keyword
					TransactionTypeModel transactionTypeModelObj = new TransactionTypeModel();
					transactionTypeModelObj.setStrTxnTypeKeyWord(closeAccountMaster.getTxnType());
					transactionTypeModelObj = transactionTypeService.getGlAccountNoByTxnKeyword(transactionTypeModelObj);				
					if (transactionTypeModelObj != null) 
					{
						
					//Calling Third Party Account 
					GLAccountTypeMaster thirdPartyGlMaster = new GLAccountTypeMaster();
					thirdPartyGlMaster.setStrAccountNumber(transactionTypeModelObj.getStrGLAccountNo());
					thirdPartyGlMaster.setStrGLAccountType(transactionTypeModelObj.getStrGLAccountType());
					GLAccountTypeMaster thirdPartyGlMasterAccount = glAccountTypeMasterDao.getSingleGLAccountTypeMasterObj(thirdPartyGlMaster);
					if(thirdPartyGlMasterAccount != null) 
					{
						
					//Calling Recipient Account Master 
					AccountMaster recpAccountMaster = new AccountMaster();
					recpAccountMaster.setStrAccountNumber(closeAccountMaster.getRecipientAccountNo());
					AccountMaster recpAccountMasterObj = accountMasterDao.getAccountMasterByAccountNumber(recpAccountMaster);
					if(recpAccountMasterObj != null) 
					{
					
						//Calling Recipent Linked Gl Account  Type
						accountTypeMaster.setStrAccountType(closeAccountMaster.getRecipientAccountType());
						AccountTypeMaster accountTypeMasterForRecpLinkedData = accountTypeMasterDao.getAccountTypeObject(accountTypeMaster);
						
						//Calling Recipent Linked Gl Account  ,** added account type
						if(accountTypeMasterForRecpLinkedData != null) 
						{
							GLAccountTypeMaster recipientAccountDetails = new GLAccountTypeMaster();
							recipientAccountDetails.setStrAccountNumber(accountTypeMasterForRecpLinkedData.getStrGLAccountNumber());
							recipientAccountDetails.setStrGLAccountType(accountTypeMasterForRecpLinkedData.getStrGLAccountType());
							GLAccountTypeMaster recipientGLAccountDetailsObj = glAccountTypeMasterDao.getSingleGLAccountTypeMasterObj(recipientAccountDetails);
							
							if(recipientGLAccountDetailsObj != null) 
							{
						
						// cal minus the transfer amt in GlAccountTypeMaster and update
					  //  Double finalClosingBlance = Double.parseDouble(thirdPartyLinkedGlAccountType.getStrClosingBalance())- closeAccountMaster.getTransferAmount();
						
						BigDecimal finalClosingBlance = thirdPartyLinkedGlAccountType.getStrClosingBalance().subtract(closeAccountMaster.getTransferAmount());


						thirdPartyLinkedGlAccountType.setStrAccountNumber(accountTypeMasterData.getStrGLAccountNumber());
						thirdPartyLinkedGlAccountType.setStrGLAccountType(accountTypeMasterData.getStrGLAccountType());
						thirdPartyLinkedGlAccountType.setStrClosingBalance(finalClosingBlance);
						glAccountTypeMasterDao.updateGLAccountTypeDetails(thirdPartyLinkedGlAccountType);
					
					// 3-> If option selected to transfer to external account    //External Linked 
					if (closeAccountMaster.getBalanceTransferTo().equalsIgnoreCase("External")) 
					{
						
//---------------------------------------- From Account To -----> 3 Party Gl Account----------------------------------------------------------
						// 1.1 --> Create entry in Account Statement for Customer Account with Mode as Debit
						AccountStatement accountStatement = new AccountStatement();
						accountStatement.setStrParticipantId("6");
						accountStatement.setStrAccountNumber(accountMasterData.getStrAccountNumber());
						accountStatement.setStrAccountType(accountMasterData.getStrAccountType());
						accountStatement.setStrClosingBalance(accountMasterData.getStrClosingBalance()); // get - balance
						accountStatement.setStrIsGLType("Y");
					//	accountStatement.setStrTransactionAmount(closeAccountMaster.getTransferAmount());
						accountStatement.setStrTransactionAmount(closeAccountMaster.getTransferAmount());
						accountStatement.setTransactionDate(Utils.getCurrentDate());
						accountStatement.setStrNaration(naration);
						accountStatement.setStrTransactionID(closeAccountMaster.getTransactionId());
						accountStatement.setStrTransactionType(tranTypeDebit);
						accountStatement.setStrTransactionMode(tranModeDebit);
						accountStatementDao.save(accountStatement);
						
						// 1.2  --> Create entry in GL Account statement for Linked GL with Mode as Debit
						GLAccountStatement glAccountStatement = new GLAccountStatement();
						glAccountStatement.setStrAccountNumber(thirdPartyLinkedGlAccountType.getStrAccountNumber());
						glAccountStatement.setStrGLAccountType(thirdPartyLinkedGlAccountType.getStrGLAccountType());
						glAccountStatement.setStrAmount(closeAccountMaster.getTransferAmount());
						glAccountStatement.setStrClosingBalance(thirdPartyLinkedGlAccountType.getStrClosingBalance());
						glAccountStatement.setTransactionDate(Utils.getCurrentDate());
						glAccountStatement.setStrTranType(tranTypeDebit);
						glAccountStatement.setStrTxnId(closeAccountMaster.getTransactionId());
						glAccountStatement.setStrTranMode(tranModeDebit);
						glAccountStatement.setStrGLAccountType(thirdPartyLinkedGlAccountType.getStrGLAccountType());
						glAccountStatement.setCreatedDate(Utils.getCurrentDate());
						glAccountStatement.setStrRef(thirdPartyLinkedGlAccountType.getStrGLAccountDescription());
						glAccountStatement.setStrCreated_by("System");
						glAccountStatementDao.save(glAccountStatement);
						
						// 1.4 --> Increase balance in 3rd Party GL account based on the amount
						String increaseBalanceThirdParty = thirdPartyGlMasterAccount.getStrClosingBalance().toPlainString();
						Double thirdPartyGlClosingBlance = Utils.stringToDouble(increaseBalanceThirdParty)+ closeAccountMaster.getTransferAmount().doubleValue();
						thirdPartyGlMasterAccount.setStrClosingBalance(BigDecimal.valueOf(thirdPartyGlClosingBlance));
						glAccountTypeMasterDao.updateGLAccountTypeDetails(thirdPartyGlMasterAccount);
						
						GLAccountStatement glAccountStatementData = new GLAccountStatement();
						glAccountStatementData.setStrAccountNumber(thirdPartyGlMasterAccount.getStrAccountNumber());												
						glAccountStatementData.setStrGLAccountType(thirdPartyGlMasterAccount.getStrGLAccountType());																	
						glAccountStatementData.setStrAmount(closeAccountMaster.getTransferAmount());
						glAccountStatementData.setTransactionDate(Utils.getCurrentDate());
						glAccountStatementData.setStrTranType(tranTypeCredit);
						glAccountStatementData.setStrTxnId(closeAccountMaster.getTransactionId());
						glAccountStatementData.setStrCreated_by("System");
						glAccountStatementData.setStrClosingBalance(thirdPartyGlMasterAccount.getStrClosingBalance()); // get + balance
						glAccountStatementData.setStrTranMode(tranModeCredit);
						glAccountStatementData.setCreatedDate(Utils.getCurrentDate());
						glAccountStatementData.setStrRef(thirdPartyGlMasterAccount.getStrGLAccountDescription());
						glAccountStatementDao.save(glAccountStatementData);
						
						// 1.5 --> Create entry in Tran Master and insert From Account as Customer
						AccountTranMaster accountTranMaster = new AccountTranMaster();
						accountTranMaster.setStrTxn_id(closeAccountMaster.getTransactionId());
						accountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());
						accountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
						accountTranMaster.setStrTransaction_amount(closeAccountMaster.getTransferAmount());
						accountTranMaster.setStrFrom_account_number(accountMaster.getStrAccountNumber());
						accountTranMaster.setStrTo_account_number(thirdPartyGlMasterAccount.getStrAccountNumber());
						accountTranMaster.setStrTran_type("TPT");
						accountTranMaster.setStrParticipantId("6");
						accountTranMaster.setSwitchTxDate(Utils.getCurrentDate());
						accountTranMaster.setStrResponseCode("00");
						accountTranMaster.setStrProcessingCode("");
						accountTranMasterDao.save(accountTranMaster);
						
//----------------------------------------------------  3 PArtyGl Account  to CTR   -----------------------------------------------------							
						
						// 2.1 --> Reduce balance in 3rd Party GL account based on the amount Transfer												
						String ReduceControlAccountBlanceAmt = thirdPartyGlMasterAccount.getStrClosingBalance().toPlainString();
						Double thirdPartyGlClosingBlanceAmtDebit = Utils.stringToDouble(ReduceControlAccountBlanceAmt)- closeAccountMaster.getTransferAmount().doubleValue();
						thirdPartyGlMasterAccount.setStrClosingBalance(BigDecimal.valueOf(thirdPartyGlClosingBlanceAmtDebit));
						glAccountTypeMasterDao.updateGLAccountTypeDetails(thirdPartyGlMasterAccount);
						
						// 2.2 --> Create entry in GL Account Statement of 3rd Party GL Account with Mode As Debit
						GLAccountStatement glAccountStatementObj = new GLAccountStatement();
						glAccountStatementObj.setStrAccountNumber(thirdPartyGlMasterAccount.getStrAccountNumber());
						glAccountStatementObj.setStrGLAccountType(thirdPartyGlMasterAccount.getStrGLAccountType());
						glAccountStatementObj.setStrAmount(closeAccountMaster.getTransferAmount());
						glAccountStatementObj.setTransactionDate(Utils.getCurrentDate());
						glAccountStatementObj.setStrTranType(tranTypeDebit);
						glAccountStatementObj.setStrTxnId(closeAccountMaster.getTransactionId());
						glAccountStatementObj.setStrCreated_by("System");
						glAccountStatementObj.setStrTranMode(tranModeDebit);
						glAccountStatementObj.setStrClosingBalance(thirdPartyGlMasterAccount.getStrClosingBalance());
						glAccountStatementObj.setCreatedDate(Utils.getCurrentDate());
						glAccountStatementObj.setStrRef(thirdPartyGlMasterAccount.getStrGLAccountDescription());
						glAccountStatementDao.save(glAccountStatementObj);

						// 2.3 --> Increase balance in Control Account based on the amount to be Amt
						String controlAccountBlance = ctrGlAccountTypeMaster.getStrClosingBalance().toPlainString();
						Double strfinalClosingBlance = Double.valueOf(controlAccountBlance)+ closeAccountMaster.getTransferAmount().doubleValue();
						ctrGlAccountTypeMaster.setStrClosingBalance(BigDecimal.valueOf(strfinalClosingBlance));
						glAccountTypeMasterDao.updateGLAccountTypeDetails(ctrGlAccountTypeMaster);
						
						// 2.4 --> Entry in Gl Account Statement  for Ctr mode as Credit  
						GLAccountStatement glAccountStatementForControlAccount = new GLAccountStatement();
						glAccountStatementForControlAccount.setStrAccountNumber(ctrGlAccountTypeMaster.getStrAccountNumber());
						glAccountStatementForControlAccount.setStrGLAccountType(ctrGlAccountTypeMaster.getStrGLAccountType());
						glAccountStatementForControlAccount.setStrAmount(closeAccountMaster.getTransferAmount());
						glAccountStatementForControlAccount.setTransactionDate(Utils.getCurrentDate());
						glAccountStatementForControlAccount.setStrTranType(tranTypeCredit);
						glAccountStatementForControlAccount.setStrTxnId(closeAccountMaster.getTransactionId());
						glAccountStatementForControlAccount.setStrCreated_by("System");
						glAccountStatementForControlAccount.setStrTranMode(tranModeCredit);
						glAccountStatementForControlAccount.setCreatedDate(Utils.getCurrentDate());
						glAccountStatementForControlAccount.setStrClosingBalance(ctrGlAccountTypeMaster.getStrClosingBalance());
						glAccountStatementDao.save(glAccountStatementForControlAccount);

						// 2.5 --> Create entry in Tran Master and update From Account as 3rd Party GL And To Account As CTR
						transactionTypeModelObj.setStrTxnTypeKeyWord("TPT");
						transactionTypeModelObj = transactionTypeService.getGlAccountNoByTxnKeyword(transactionTypeModelObj);	
						
						AccountTranMaster glAccountTranMaster = new AccountTranMaster();
						glAccountTranMaster.setStrTxn_id(closeAccountMaster.getTransactionId());
						glAccountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());
						glAccountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
						glAccountTranMaster.setStrTransaction_amount(closeAccountMaster.getTransferAmount());
						glAccountTranMaster.setStrFrom_account_number(thirdPartyGlMasterAccount.getStrAccountNumber());
						glAccountTranMaster.setStrTo_account_number(ctrGlAccountTypeMaster.getStrAccountNumber());
						glAccountTranMaster.setSwitchTxDate(Utils.getCurrentDate());
						glAccountTranMaster.setStrTran_type(transactionTypeModelObj.getStrTxnTypeKeyWord());
						glAccountTranMaster.setStrParticipantId("6");
						accountTranMaster.setStrResponseCode("00");
						accountTranMaster.setStrProcessingCode(transactionTypeModelObj.getStrProcessingCode());
						accountTranMasterDao.save(glAccountTranMaster);

//-----------------------------------------------------------CTR To TOT ----------------------------------------------------------------------------------------
						
						// 3.1 --> Reduce balance of Control Account based on the amount to be
						String controlAccountBlanceAmt = ctrGlAccountTypeMaster.getStrClosingBalance().toPlainString();
						Double strfinalClosingBlanceAmt = Double.valueOf(controlAccountBlanceAmt) - closeAccountMaster.getTransferAmount().doubleValue();
						ctrGlAccountTypeMaster.setStrClosingBalance(BigDecimal.valueOf(strfinalClosingBlanceAmt));
						glAccountTypeMasterDao.updateGLAccountTypeDetails(ctrGlAccountTypeMaster);
						
						// 3.2 --> Create entry in GL Account statement of Control Account with Mode as Debit
						GLAccountStatement glAccountStatementForControlAccountDebit = new GLAccountStatement();
						glAccountStatementForControlAccountDebit.setStrAccountNumber(ctrGlAccountTypeMaster.getStrAccountNumber());
						glAccountStatementForControlAccountDebit.setStrGLAccountType(ctrGlAccountTypeMaster.getStrGLAccountType());
						glAccountStatementForControlAccountDebit.setStrAmount(closeAccountMaster.getTransferAmount());
						glAccountStatementForControlAccountDebit.setTransactionDate(Utils.getCurrentDate());
						glAccountStatementForControlAccountDebit.setStrTranType(tranTypeDebit);
						glAccountStatementForControlAccountDebit.setStrTxnId(closeAccountMaster.getTransactionId());
						glAccountStatementForControlAccountDebit.setStrCreated_by("System");
						glAccountStatementForControlAccountDebit.setStrTranMode(tranModeDebit);
						glAccountStatementForControlAccountDebit.setStrClosingBalance(ctrGlAccountTypeMaster.getStrClosingBalance());
						glAccountStatementForControlAccountDebit.setCreatedDate(Utils.getCurrentDate());
						glAccountStatementForControlAccountDebit.setStrRef(ctrGlAccountTypeMaster.getStrGLAccountDescription());
						glAccountStatementDao.save(glAccountStatementForControlAccountDebit);

						// 3.12 --> Create entry in Tran Master and update From Account as Control
						transactionTypeModelObj.setStrTxnTypeKeyWord("TOT");
						transactionTypeModelObj = transactionTypeService.getGlAccountNoByTxnKeyword(transactionTypeModelObj);	
						
						AccountTranMaster controlAccountTranMaster = new AccountTranMaster();
						controlAccountTranMaster.setStrTxn_id(closeAccountMaster.getTransactionId());
						controlAccountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());
						controlAccountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
						controlAccountTranMaster.setStrTransaction_amount(closeAccountMaster.getTransferAmount());
						controlAccountTranMaster.setStrAccountNumber(ctrGlAccountTypeMaster.getStrAccountNumber());
						controlAccountTranMaster.setStrTran_type("TOT");
						controlAccountTranMaster.setSwitchTxDate(Utils.getCurrentDate());
						controlAccountTranMaster.setStrParticipantId("6");
						accountTranMaster.setStrResponseCode("00");
						accountTranMaster.setStrProcessingCode(transactionTypeModelObj.getStrProcessingCode());
						accountTranMasterDao.save(controlAccountTranMaster);

						// 3.14 --> Update the following table with appropriate details
						BeneficiaryTxnMaster beneficiaryTxnMaster = new BeneficiaryTxnMaster();
						beneficiaryTxnMaster.setStrBeneficiaryAccountName(recpAccountMasterObj.getStrAccountHolderName());
						beneficiaryTxnMaster.setStrBeneficiaryAccountNo(closeAccountMaster.getRecipientAccountNo());
						beneficiaryTxnMaster.setStrBeneficiaryBankIfsc(closeAccountMaster.getRecipientBankId());
						beneficiaryTxnMaster.setStrBeneficiaryBankName(controlAccountBlanceAmt);
						beneficiaryTxnMaster.setStrFromAccountNo(accountMasterData.getStrAccountNumber());
						beneficiaryTxnMaster.setStrFromAccountType(accountMasterData.getStrAccountType());
						beneficiaryTxnMaster.setStrTxnAmount(closeAccountMaster.getTransferAmount());
						beneficiaryTxnMaster.setStrTxnId(closeAccountMaster.getTransactionId());
						beneficiaryTxnMaster.setTxnDate(Utils.getCurrentDate());
						beneficiaryTxnMaster.setTxnTime(Utils.getFormattedCurrentTime());
						//beneficiaryTxnMaster.setStrTxnStatus();
						beneficiaryTxnMaster.setStrTxnType(closeAccountMaster.getTxnType());
						beneficiaryTxnMasterService.saveBeneficiaryTxnMasterRecords(beneficiaryTxnMaster);

					}
					// 4> If option selected to transfer to internal account whether linked to same
					// Cust ID or different account
					else if (closeAccountMaster.getBalanceTransferTo().equalsIgnoreCase("Internal") || 																					closeAccountMaster.getBalanceTransferTo().equalsIgnoreCase("Internal_linked")) 
					{
						//	Double fromAccountBalance = Double.parseDouble(accountMasterData.getStrClosingBalance());
						//	Double fromGlAccountBalance = Double.parseDouble(thirdPartyLinkedGlAccountType.getStrClosingBalance()) - closeAccountMaster.getTransferAmount();
							
							Double recipentAccountBalance = recpAccountMasterObj.getStrClosingBalance().doubleValue() + closeAccountMaster.getTransferAmount().doubleValue();
						//	Double recipentGlAccountBalance = Double.parseDouble(recipientGLAccountDetailsObj.getStrClosingBalance()) + closeAccountMaster.getTransferAmount();
							Double recipentGlAccountBalance = recipientGLAccountDetailsObj.getStrClosingBalance().doubleValue() + closeAccountMaster.getTransferAmount().doubleValue();
					
							AccountMaster fromAccountMaster = new AccountMaster();
							fromAccountMaster.setStrAccountNumber(accountMasterData.getStrAccountNumber());
							fromAccountMaster.setStrAccountType(accountMasterData.getStrAccountType());
							fromAccountMaster.setStrClosingBalance(accountMasterData.getStrClosingBalance());
							accountMasterDao.updateAccountMasterBlance(fromAccountMaster);
							
							GLAccountTypeMaster fromGlAccountMasterObj = new GLAccountTypeMaster();
							fromGlAccountMasterObj.setStrAccountNumber(thirdPartyLinkedGlAccountType.getStrAccountNumber());
							fromGlAccountMasterObj.setStrGLAccountType(thirdPartyLinkedGlAccountType.getStrAccountType());
							fromGlAccountMasterObj.setStrClosingBalance(thirdPartyLinkedGlAccountType.getStrClosingBalance());
							glAccountTypeMasterDao.updateGLAccountTypeDetails(fromGlAccountMasterObj); // Not Req but need statement*** 
							
							
							AccountMaster recpAccountMasterData = new AccountMaster();
							recpAccountMasterData.setStrAccountNumber(recpAccountMasterObj.getStrAccountNumber());
							recpAccountMasterData.setStrAccountType(recpAccountMasterObj.getStrAccountType());
							recpAccountMasterData.setStrClosingBalance(new BigDecimal(recipentAccountBalance));
							accountMasterDao.updateAccountMasterBlance(recpAccountMasterData);
							
							
							GLAccountTypeMaster recipentGlAccountMasterObj = new GLAccountTypeMaster();
							recipentGlAccountMasterObj.setStrAccountNumber(recipientGLAccountDetailsObj.getStrAccountNumber());
							recipentGlAccountMasterObj.setStrGLAccountType(recipientGLAccountDetailsObj.getStrGLAccountType());
							recipentGlAccountMasterObj.setStrClosingBalance(BigDecimal.valueOf(recipentGlAccountBalance));
							glAccountTypeMasterDao.updateGLAccountTypeDetails(recipentGlAccountMasterObj); // sql validation
							
							
							// 4.1 --> Create Entry in Account Statement for From Account with Mode as Debit
							AccountStatement accountStatementForInternal = new AccountStatement();
							accountStatementForInternal.setStrAccountNumber(accountMasterData.getStrAccountNumber());
							accountStatementForInternal.setStrAccountType(accountMasterData.getStrAccountType());
							accountStatementForInternal.setStrClosingBalance(accountMasterData.getStrClosingBalance());
							accountStatementForInternal.setStrIsGLType("N");
							accountStatementForInternal.setStrTransactionAmount(closeAccountMaster.getTransferAmount());
							accountStatementForInternal.setTransactionDate(Utils.getCurrentDate());
							accountStatementForInternal.setStrNaration(naration);
							accountStatementForInternal.setStrTransactionID(closeAccountMaster.getTransactionId());
							accountStatementForInternal.setStrTransactionType(tranTypeDebit);
							accountStatementForInternal.setStrTransactionMode(tranModeDebit);
							accountStatementForInternal.setStrParticipantId("6");
							accountStatementDao.save(accountStatementForInternal);
							
							
							// 4.2 --> Create Entry in Gl Account Statement for  Linked GL of From Account No Mode as Debit
							GLAccountStatement glAccountStatementData = new GLAccountStatement();
							glAccountStatementData.setStrAccountNumber(thirdPartyLinkedGlAccountType.getStrAccountNumber());
							glAccountStatementData.setStrGLAccountType(thirdPartyLinkedGlAccountType.getStrAccountType());
							glAccountStatementData.setStrAmount(closeAccountMaster.getTransferAmount());
							glAccountStatementData.setTransactionDate(Utils.getCurrentDate());
							glAccountStatementData.setStrTranType(tranTypeDebit);
							glAccountStatementData.setStrTxnId(closeAccountMaster.getTransactionId());
							glAccountStatementData.setStrCreated_by("System");
							glAccountStatementData.setStrTranMode(tranModeDebit);
							glAccountStatementData.setCreatedDate(Utils.getCurrentDate());
							glAccountStatementData.setStrGLAccountType(recipentGlAccountMasterObj.getStrGLAccountType());
							glAccountStatementData.setStrRef(recipentGlAccountMasterObj.getStrGLAccountDescription());
							glAccountStatementData.setStrClosingBalance(thirdPartyLinkedGlAccountType.getStrClosingBalance());
							glAccountStatementDao.save(glAccountStatementData); //change for from acc no 
							
							
							// 4.4 -->Create Entry in Account Statement for To Account with Mode as CREDIT
							AccountStatement accountStatement = new AccountStatement();
							accountStatement.setStrAccountNumber(recpAccountMasterObj.getStrAccountNumber());
							accountStatement.setStrAccountType(recpAccountMasterObj.getStrAccountType());
							accountStatement.setStrClosingBalance(BigDecimal.valueOf(recipentAccountBalance));
							accountStatement.setStrIsGLType("N");
							accountStatementForInternal.setStrTransactionAmount(closeAccountMaster.getTransferAmount());
							accountStatement.setTransactionDate(Utils.getCurrentDate());
							accountStatement.setStrNaration(naration);
							accountStatement.setStrTransactionID(closeAccountMaster.getTransactionId());
							accountStatement.setStrTransactionType(tranTypeCredit);
							accountStatement.setStrTransactionMode(tranModeCredit);//add trans amt also
							accountStatement.setStrParticipantId("6");
							accountStatement.setStrTransactionAmount(closeAccountMaster.getTransferAmount());
							accountStatementDao.save(accountStatement);
							
							// 4.5 --> Create Entry in Linked GL Account Statement of the To Account Type Mode As CREDIT
							GLAccountStatement linkedGlAccountStatementData = new GLAccountStatement();
							linkedGlAccountStatementData.setStrAccountNumber(recipientGLAccountDetailsObj.getStrAccountNumber());
							glAccountStatementData.setStrGLAccountType(recipientGLAccountDetailsObj.getStrGLAccountType());
							linkedGlAccountStatementData.setStrAmount(closeAccountMaster.getTransferAmount());
							linkedGlAccountStatementData.setTransactionDate(Utils.getCurrentDate());
							linkedGlAccountStatementData.setStrTranType(tranTypeCredit);
							linkedGlAccountStatementData.setStrTxnId(closeAccountMaster.getTransactionId());
							linkedGlAccountStatementData.setStrCreated_by("System");
							linkedGlAccountStatementData.setStrTranMode(tranModeCredit);
							linkedGlAccountStatementData.setCreatedDate(Utils.getCurrentDate());
							linkedGlAccountStatementData.setStrClosingBalance(BigDecimal.valueOf(recipentGlAccountBalance));
							glAccountStatementDao.save(linkedGlAccountStatementData);
							
							// Entry in Trans Master for From And To Account For Transfer Amt
							AccountTranMaster internalAccountTranMaster = new AccountTranMaster();
							internalAccountTranMaster.setStrTxn_id(closeAccountMaster.getTransactionId());
							internalAccountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());
							internalAccountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
							internalAccountTranMaster.setStrTransaction_amount(closeAccountMaster.getTransferAmount());
							internalAccountTranMaster.setStrFrom_account_number(closeAccountMaster.getStrAccountNumber());
							internalAccountTranMaster.setStrTo_account_number(closeAccountMaster.getRecipientAccountNo());
							internalAccountTranMaster.setSwitchTxDate(Utils.getCurrentDate());
							internalAccountTranMaster.setStrTran_type("TRF");
							internalAccountTranMaster.setStrParticipantId("6");
							internalAccountTranMaster.setStrResponseCode("00");
							internalAccountTranMaster.setStrProcessingCode("");
							accountTranMasterDao.save(internalAccountTranMaster);

				}
				else
				{
					closeAccountResponse.setCode("E0000");
					closeAccountResponse.setMsg("Balance Transfer To Not Defined");
				}
					
					// Get the Account Closure Data and Update the Closed Account Table
					CloseAccountMaster closeAccountMasterObj = new CloseAccountMaster();
					closeAccountMasterObj.setAccountClosedDate(Utils.getCurrentDate());
					closeAccountMasterObj.setAccountClosedTime(Utils.getFormattedCurrentTime());
					closeAccountMasterObj.setStrAccountType(closeAccountMaster.getStrAccountType());
					closeAccountMasterObj.setStrAccountNumber(closeAccountMaster.getStrAccountNumber());
					closeAccountMasterObj.setStrCustId(closeAccountMaster.getStrCustId());
					closeAccountMasterObj.setChekerUserId(closeAccountMaster.getChekerUserId());
					closeAccountMasterObj.setRequestStatus(closeAccountMaster.getRequestStatus());
					closeAccountMasterObj.setTransactionId(closeAccountMaster.getTransactionId());
					closeAccountMasterObj.setStrRejectedReason(closeAccountMaster.getReasonForRejection());
					closeAccountMasterDao.updateCloseAccountMaster(closeAccountMasterObj);
					
					
					//Commpn Send Method
					// Send email to Back-office
					StringBuilder bodyMsg = new StringBuilder("Dear User, Account has been Closed by Checker Id "
							+ closeAccountMaster.getChekerUserId());
					bodyMsg.append(" on " +closeAccountMaster.getClosureReqDate()+ "  "
							+ closeAccountMaster.getClosureReqTime() + " for "
							+ closeAccountMaster.getStrAccountType());
					bodyMsg.append(" having account Number " + closeAccountMaster.getStrAccountNumber() + " of Tier "
							+ closeAccountMaster.getCurrentAccountTier() + "" + " of Mr/Mrs "
							+ closeAccountMaster.getAccountHolderName() + " having balance of "
							+ closeAccountMaster.getCurrentAccountBalance() + ".");
					bodyMsg.append(" Please note the reason for " + closeAccountMaster.getClosureReason()
							+ ". Kindly make a note of this update .");
					String emailSubject = "Account Closure Request";
					System.out.println(bodyMsg.toString());
					//sendMailToMultiplePerson(bodyMsg.toString(), emailSubject);

					// Send SMS to Customer
					StringBuilder SmsbodyMsg = new StringBuilder("Dear Mr/Mrs  "
							+ closeAccountMaster.getAccountHolderName() + " your account has been closed ");
					SmsbodyMsg.append(" " + closeAccountMaster.getStrAccountType() + " "
							+ closeAccountMaster.getStrAccountNumber() + " . Your Balance amount will be transferred to  "
							+ closeAccountMaster.getRecipientAccountNo());
					SmsbodyMsg.append(" Your Balance amount has been transferred to "
							+ closeAccountMaster.getRecipientBankId()
							+ " . This is for your confirmation and future reference. ");
					System.out.println(bodyMsg.toString());
					// smsHandler.processToSendSmS(accountMaster.getStrPhoneNo(),SmsbodyMsg);

					// Send email to Customer

					StringBuilder Smsbody = new StringBuilder("Dear Mr/Mrs "
							+ closeAccountMaster.getAccountHolderName() + " your account has been closed ");
					Smsbody.append(" " + closeAccountMaster.getStrAccountType() + " "
							+ closeAccountMaster.getStrAccountNumber() + ". Your Balance amount has been transferred to "
							+ closeAccountMaster.getRecipientAccountNo());
					Smsbody.append(
							" Your Balance amount has been transferred to " + closeAccountMaster.getRecipientAccountHolderName()
									+ ". This is for your confirmation and future reference.");

					String customerEmailSubject = "Account Closure Request";
					System.out.println(Smsbody.toString());

					//sendMailToMultiplePerson(Smsbody.toString(), customerEmailSubject);
					
					
					}else {
						closeAccountResponse.setCode("E0000");
						closeAccountResponse.setMsg("Recipent Linked Gl Account Not Found");
					}
						}else {
							
							closeAccountResponse.setCode("E0000");
							closeAccountResponse.setMsg("Recipent Linked Gl Account Type Not Found");
						}
					}else {
						
						closeAccountResponse.setCode("E0000");
						closeAccountResponse.setMsg("Recipent  Account Not Found");
					}
					}else {
						closeAccountResponse.setCode("E0000");
						closeAccountResponse.setMsg("Third Party Account Not Found");
					}
					}else {
						
						closeAccountResponse.setCode("E0000");
						closeAccountResponse.setMsg("Third Party Account Type Not Found");
					}
					}else {
						
						closeAccountResponse.setCode("E0000");
						closeAccountResponse.setMsg("Third Party Account Not Found");
					}
			}else {
				
				closeAccountResponse.setCode("E0000");
				closeAccountResponse.setMsg("Txn Type Keyword Not Found");
			}
			
			}else {
				closeAccountResponse.setCode("E0000");
				closeAccountResponse.setMsg("Ctr Gl Not Found");
			}
		
		
		} 
		else if (closeAccountMaster.getRequestStatus().equalsIgnoreCase("reject"))
		{
			// Update Account Status to Active and Pre-Closure Date to blank
			if (accountMasterData != null) 
			{
				accountMasterData.setStrStatus("Active");
				accountMasterDao.updateAccountStatus(accountMasterData);

				// Update the Closed Account Table
				CloseAccountMaster closeAccountMasterRejectedObj = new CloseAccountMaster();

				closeAccountMasterRejectedObj.setStrCustId(closeAccountMaster.getStrCustId());
				closeAccountMasterRejectedObj.setStrAccountType(closeAccountMaster.getStrAccountType());
				closeAccountMasterRejectedObj.setStrAccountNumber(closeAccountMaster.getStrAccountNumber());
				closeAccountMasterRejectedObj.setChekerUserId(closeAccountMaster.getChekerUserId());
				closeAccountMasterRejectedObj.setRequestStatus(closeAccountMaster.getRequestStatus());
				closeAccountMasterRejectedObj.setReasonForRejection(closeAccountMaster.getReasonForRejection());
				closeAccountMasterRejectedObj.setAccountClosureRejectedDate(Utils.getCurrentDate());
				closeAccountMasterRejectedObj.setAccountClosureRejectedTime(Utils.getFormattedCurrentTime());
				
				closeAccountMasterDao.updateCloseAccountMasterForRejection(closeAccountMasterRejectedObj);

				// Send email to Back-office
				StringBuilder bodyMsg = new StringBuilder(
						"Dear User, Account has been closure has been Rejected by Checker "
								+ closeAccountMaster.getChekerUserId());
				bodyMsg.append(" on" + closeAccountMaster.getClosureReqDate() + " "
						+ closeAccountMaster.getClosureReqTime() + " for "
						+ closeAccountMaster.getStrAccountType());
				bodyMsg.append(" having account Number " + closeAccountMaster.getStrAccountNumber() + " of Tier "
						+ closeAccountMaster.getCurrentAccountTier() + "" + " of Mr/Mrs "
						+ closeAccountMaster.getAccountHolderName() + " having balance of "
						+ closeAccountMaster.getCurrentAccountBalance() + ".");
				bodyMsg.append("<br/>");
				bodyMsg.append("Please note the reason for " + closeAccountMaster.getReasonForRejection()
						+ ".  Kindly make a note of this update .");
				bodyMsg.append("<br/><br/><br/>");
				String emailSubject = "Account Closure Request";
				sendMailToMultiplePerson(bodyMsg.toString(), emailSubject);

				// Send SMS to Customer
				StringBuilder SmsbodyMsg = new StringBuilder("Dear Mr/Mrs" + closeAccountMaster.getAccountHolderName()
						+ "your account closure has been rejected  ");
				bodyMsg.append(" " + closeAccountMaster.getStrAccountType() + " " + closeAccountMaster.getStrAccountNumber()
						+ ". Please note the reason for rejection" + closeAccountMaster.getReasonForRejection());
				bodyMsg.append("This is for your confirmation and future reference");
				// smsHandler.processToSendSmS(accountMaster.getStrPhoneNo(),SmsbodyMsg.toString());

				// Send email to Customer

				StringBuilder Smsbody = new StringBuilder("Dear Mr/Mrs " + closeAccountMaster.getAccountHolderName()
						+ " your account closure has been rejected ");
				Smsbody.append(" " + closeAccountMaster.getStrAccountType() + " " + closeAccountMaster.getStrAccountNumber()
						+ ". Please note the reason for rejection " + closeAccountMaster.getReasonForRejection());
				Smsbody.append(" This is for your confirmation and future reference");

				String customerEmailSubject = "Account Closure Request";
				sendMailToMultiplePerson(Smsbody.toString(), customerEmailSubject);

			}
		}
		else 
		{
			closeAccountResponse.setStatus("E0000");
			closeAccountResponse.setMsg("Request Status Not Defined");
		}
		
		//update requestStatus  if it is Rejected or Approved 
		}
		else 
		{
			closeAccountResponse.setStatus("E0000");;
			closeAccountResponse.setMsg("Account Not Found");
		}
		
		}else {
			closeAccountResponse.setStatus("E0000");;
			closeAccountResponse.setMsg("Account Already Closed ");
		}
		
		}else {
			closeAccountResponse.setStatus("E0000");;
			closeAccountResponse.setMsg("No Account Available For Close  .");
		}
		
		return closeAccountResponse;
		
	}

	@Override
	public CloseAccountMaster saveCloseAccountMaster(CloseAccountMaster closeAccountMaster) 
	{
		closeAccountMasterDao.save(closeAccountMaster);
		return closeAccountMaster;
	}

	@Override
	public ProcessResponse makerProcessToAccountClouserForMobile(CloseAccountMaster closeAccountMaster) throws Exception 
	{
		// 1 > verify the details of customer
		ProcessResponse processResponse = new ProcessResponse();
		processResponse.setStatus("S0000");
		processResponse.setMessage("Successful");
		AccountMaster accountMaster = new AccountMaster();
		accountMaster.setStrAccountNumber(closeAccountMaster.getStrAccountNumber());
		AccountMaster accountMasterData = accountMasterDao.getAccountMasterByAccountNumber(accountMaster);
		
		// check if Account Request is All ready Ther or not 
		 CloseAccountMaster closeAccMasterObj = getCloseAccountMasterByAccountNumber(closeAccountMaster);
		 if(closeAccMasterObj != null && closeAccMasterObj.getStrAccountNumber() !=null)
		 {
			 processResponse.setStatus("E0000");
			 processResponse.setMessage("Account is Already Requested For Closing.");
			 return processResponse;
		 }
		
		if (accountMasterData != null) 
		{
			accountMasterData.setStrCustPin(closeAccountMaster.getCustPin());
			String custId = closeAccountMaster.getStrCustId();
			String accountType = closeAccountMaster.getStrAccountType();
			TransactionConfig transactionHandlerAPIObj = null;
		//	TransactionConfig transactionHandlerAPIObj = transactionHandlerAPI.verifyCustomerPin(accountMasterData);
			if(transactionHandlerAPIObj.getCode().equalsIgnoreCase("S0000")) 
			{
			  if (custId.equalsIgnoreCase(accountMasterData.getStrCustId()) && accountType.equalsIgnoreCase(accountMasterData.getStrAccountType())) {
				// if all verified do the following process

				// 1 > update the AccountMaster Data
				AccountMaster accountMasterDataObj = new AccountMaster();
				accountMasterData.setStrStatus("PreClosure");
				accountMasterData.setStrPreClosureDate(Utils.getCurrentDate());
				accountMasterDao.updateAccountStatus(accountMasterDataObj);

				// 2-> insert the data in a Account Closure
				CloseAccountMaster closeAccountMasterObj = new CloseAccountMaster();
				closeAccountMasterObj.setClosureReqDate(Utils.getCurrentDate());
				closeAccountMasterObj.setClosureReqTime(Utils.getFormattedCurrentTime());
				closeAccountMasterObj.setStrAccountType(accountMasterData.getStrAccountType());
				closeAccountMasterObj.setStrAccountNumber(accountMasterData.getStrAccountNumber());
				closeAccountMasterObj.setAccountHolderName(accountMasterData.getStrAccountHolderName());
				closeAccountMasterObj.setStrCustId(accountMasterData.getStrCustId());
				closeAccountMasterObj.setCurrentAccountBalance(accountMasterData.getStrClosingBalance());
				closeAccountMasterObj.setCurrentAccountTier(closeAccountMaster.getCurrentAccountTier());
				closeAccountMasterObj.setClosureInitiatedBy(closeAccountMaster.getClosureInitiatedBy());
				closeAccountMasterObj.setClosureReason(closeAccountMaster.getClosureReason());
				closeAccountMasterObj.setMakerUserId(closeAccountMaster.getMakerUserId());
				closeAccountMasterObj.setBalanceTransferTo(closeAccountMaster.getBalanceTransferTo());
				closeAccountMasterObj.setRecipientAccountHolderName(closeAccountMaster.getRecipientAccountHolderName());
				closeAccountMasterObj.setRecipientAccountNo(closeAccountMaster.getRecipientAccountNo());
				closeAccountMasterObj.setRecipientAccountType(closeAccountMaster.getRecipientAccountType());
				closeAccountMasterObj.setRecipientBankId(closeAccountMaster.getRecipientBankId());
				closeAccountMasterObj.setRequestStatus("Pending");
				closeAccountMasterObj.setTransferAmount(closeAccountMaster.getTransferAmount());
				closeAccountMasterObj.setTxnType(closeAccountMaster.getTxnType());
				CloseAccountMaster closerAccountMaster = saveCloseAccountMaster(closeAccountMasterObj);

				if (closerAccountMaster != null) 
				{
					
					// 3-> send message to front - End
					StringBuilder frontEndMessBody = new StringBuilder(
							"Your request for Account Closure has been registered and the concerned");
					frontEndMessBody.append(
							" authority will do the needful and you will receive the status on your Mobile / Email shortly .");
					// smsHandler.processToSendSmS(accountMasterData.getStrPhoneNo(),frontEndMessBody.toString());
				
					// 4-> send Email to Back Office 
					
					StringBuilder bodyMsg = new StringBuilder("Dear User, Account Closure has been initiated by Customer on "
							+ closerAccountMaster.getMakerUserId());
					bodyMsg.append(" on " + closerAccountMaster.getClosureReqDate() + " "
							+ closerAccountMaster.getClosureReqTime() + " for "
							+ closeAccountMaster.getStrAccountType());
					bodyMsg.append(" having account Number " + closerAccountMaster.getStrAccountNumber() + " of Tier "
							+ closerAccountMaster.getCurrentAccountTier() + " " + " of Mr/Mrs "
							+ closerAccountMaster.getAccountHolderName() + " having balance of "
							+ closerAccountMaster.getCurrentAccountBalance() + ".");
					bodyMsg.append(" Please note the reason for " + closerAccountMaster.getClosureReason()
							+ ". Kindly log in to back-office and Approve/Reject the Closure request.");

					String emailSubject = "Account Clouser Request";
					System.out.println(bodyMsg.toString());
					sendMailToMultiplePerson(bodyMsg.toString(), emailSubject);

					// 5-> send Sms to customer
					StringBuilder SmsbodyMsg = new StringBuilder(
							"Dear Mr/Mrs " + closeAccountMaster.getAccountHolderName()
									+ " your account closure process has been registered for ");
					SmsbodyMsg.append(" " + closeAccountMaster.getStrAccountType() + " "
							+ closeAccountMaster.getStrAccountNumber() + ". Your Balance amount will be transferred to "
							+ closeAccountMaster.getRecipientAccountNo());
					SmsbodyMsg.append(
							" You will receive the confirmation shortly once the account is closed by the concerned authority and the balance transferred to respective account.");
					//smsHandler.processToSendSmS(accountMasterData.getStrPhoneNo(),SmsbodyMsg.toString());
					System.out.println(SmsbodyMsg.toString());
					
				}			
			}
			else 
			{
				processResponse.setStatus("E0000");
				processResponse.setMessage("Data Did Not Match");
			}
			}
			else 
			{
				processResponse.setStatus("E0000");
				processResponse.setMessage(transactionHandlerAPIObj.getMessage());
			}
		}
		else 
		{
			processResponse.setStatus("E0000");
			processResponse.setMessage("Account Not Found");
		}
	
		return processResponse;
}

	

	@Override
	public List<CloseAccountMaster> getListOfAccountClouserMaster(CloseAccountMaster closeAccountMaster) 
	{
		return closeAccountMasterDao.getListOfAccountClouserMaster(closeAccountMaster);
	}

	@Override
	public CloseAccountMaster getDataOfAccountClouserMaster(CloseAccountMaster closeAccountMaster) 
	{
		return closeAccountMasterDao.getDataOfAccountClouserMaster(closeAccountMaster);
		}

	@Override
	public CloseAccountMaster getCloseAccountMasterDetails(CloseAccountMaster closeAccountMaster) 
	{
		return closeAccountMasterDao.getCloseAccountMasterDetails(closeAccountMaster);
	}

	@Override
	public CloseAccountMaster getCloseAccountMasterByAccountNumber(CloseAccountMaster closeAccountMaster)
	{
		
		return closeAccountMasterDao.getCloseAccountMasterByAccountNumber(closeAccountMaster);
	}

	@Override
	public List<AccountMaster> getLinkAccountList(AccountMaster accountMaster)
	{
			return closeAccountMasterDao.getLinkAccountList(accountMaster);
		}
	}

	

