package ams.cms.api.handler;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.api.dao.CustomerIdDao;
import ams.cms.api.model.AccountMaster;
import ams.cms.config.CommonConstants;
import ams.cms.config.TransactionConfig;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountCreditCardTransactionModel;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.RevolvingCreditCardMaster;
import ams.cms.model.RevolvingCreditCardTxnMaster;
import ams.cms.model.TransactionTypeModel;
import ams.cms.services.AccountCreditCardTxnServices;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountStatementService;
import ams.cms.services.AccountTranMasterService;
import ams.cms.services.RevolvingCreditCardService;
import ams.cms.services.RevolvingCreditCardTxnService;
import ams.cms.services.TransactionTypeService;
import ams.cms.txn.handler.GLTransactionHandler;
import ams.cms.utility.Utils;


@Component
public class TransactionHandlerAPIImpl implements TransactionHandlerAPI
{
	private AMSLogger amsLogger = AMSLogger.getInstance(TransactionHandlerAPIImpl.class);
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	AccountStatementService accountStatementService;
	
	@Autowired 
	AccountTranMasterService accountTranMasterService;
	
	@Autowired
	TransactionTypeService transactionTypeService;
	
	@Autowired
	AccountCreditCardTxnServices accountCreditCardTxnServices;
	
	@Autowired
	RevolvingCreditCardTxnService revolvingCreditCardTxnService;
	
	@Autowired
	RevolvingCreditCardService revolvingCreditCardService;
	
	@Autowired
	GLTransactionHandler glTransactionHandler;
	
	@Autowired
	CustomerIdDao customerIdDao;
	
	@Override
	public void updateSenderAccountMaster(AccountTranMaster accountTranMaster, AccountCreation senderAccountInfo) throws Exception 
	{
		Double txnAmount = Double.parseDouble(accountTranMaster.getStrTransaction_amount().toPlainString());		
		AccountMaster accountMaster = new AccountMaster();	
		accountMaster.setStrAccountNumber(accountTranMaster.getSenderAccountNo());
		accountMaster.setStrCustId(accountTranMaster.getStrCustId());
		
		if ("C".equalsIgnoreCase(senderAccountInfo.getAccountCategoryType()))
		{
			String strOutStandingBalance = (senderAccountInfo.getStrTotalOutstandingBal()!=null && senderAccountInfo.getStrTotalOutstandingBal().doubleValue()>0) ? Utils.bigDecimalToString(senderAccountInfo.getStrTotalOutstandingBal()) : "0";
			Double outstandingBalance = Double.parseDouble(strOutStandingBalance);
			accountMaster.setStrTotalOutstandingBal(new BigDecimal(outstandingBalance + txnAmount));
			
			//Double availableCreditLimit =  Double.parseDouble(senderAccountInfo.getStrAvailableCreditLimit());
			accountMaster.setStrAvailableCreditLimit(new BigDecimal(senderAccountInfo.getStrAvailableCreditLimit().doubleValue() - txnAmount));
			
			accountTranMaster.setStrIsRevolvingCredit(senderAccountInfo.getStrIsRevolvingCredit());
			accountTranMaster.setAccountCategoryType(senderAccountInfo.getAccountCategoryType());
			
			accountTranMaster.setMccWiseGracePeriodInDays(senderAccountInfo.getMccWiseGracePeriodInDays());
			accountTranMaster.setRevolvingGracePeriodInDays(senderAccountInfo.getRevolvingGracePeriodInDays());
			accountTranMaster.setStrBillingCycleDate(senderAccountInfo.getStrBillingCycleDate());
			
			accountTranMaster.setStrTotalOutstandingBal(strOutStandingBalance);
			if (strOutStandingBalance!=null && Double.parseDouble(strOutStandingBalance) == 0)
			{
				accountMaster.setGracePeriodStartDate(Utils.getCurrentDate());
				if ("Y".equalsIgnoreCase(senderAccountInfo.getStrIsRevolvingCredit()))
				{
					accountMaster.setStrAvailableGracePeriod(new BigInteger(senderAccountInfo.getRevolvingGracePeriodInDays()));
					if (Double.parseDouble(strOutStandingBalance) == 0)
					{
						accountMaster.setGracePeriodStartDate(Utils.getCurrentDate());
						
						//Adding Payment Due date Start
						String billingYearAndMonthAndDay = Utils.getBillingYearAndMonthAndDay(accountTranMaster.getStrBillingCycleDate());
						Date paymentDueDate = Utils.getPaymentDueDate(billingYearAndMonthAndDay, Integer.parseInt(accountTranMaster.getRevolvingGracePeriodInDays()));
						accountMaster.setPayementDueDate(paymentDueDate);
						//Adding Payment Due date End
					}
				}
				else 
				{
					accountMaster.setStrAvailableGracePeriod(new BigInteger(senderAccountInfo.getMccWiseGracePeriodInDays()));
				}
			}
		}
		
		String closingBal = (senderAccountInfo.getStrClosingBalance()!=null && senderAccountInfo.getStrClosingBalance().doubleValue() >0 )?  Utils.bigDecimalToString(senderAccountInfo.getStrClosingBalance()): "0";
		Double balanceAmount = Double.parseDouble(closingBal);
		
		Double closingBalance = balanceAmount - txnAmount;
		//String strClosingBalance = Utils.decimalFormat.format(closingBalance);
		
		accountMaster.setStrClosingBalance(new BigDecimal(closingBalance));
		
		//Added By Sunny soni for Handling Nigeria issues Start
		if(!"NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
		{
			Double availableDailyAmount = senderAccountInfo.getStrAvailableDailyLimit().doubleValue() - txnAmount;
			Double availableMonthlyAmount = senderAccountInfo.getStrAvailableMonthlyLimit().doubleValue() - txnAmount;
			Double availableYearlyAmount = senderAccountInfo.getStrAvailableYearlyLimit().doubleValue() - txnAmount;
			
			accountMaster.setStrAvailableDailyLimit(new BigDecimal(availableDailyAmount));			
			accountMaster.setStrAvailableMonthlyLimit(new BigDecimal(availableMonthlyAmount));			
			accountMaster.setStrAvailableYearlyLimit(new BigDecimal(availableYearlyAmount));
		}
		//Added By Sunny soni for Handling Nigeria issues End
		
	//	accountTranMaster.setStrSenderClosingBalance(closingBalance);
		accountTranMaster.setStrSenderClosingBalance(closingBalance.toString());
		accountTranMaster.setStrSenderAccountType(senderAccountInfo.getStrAccountType());
		
		String tranType = (accountTranMaster.getStrTran_type()!=null && accountTranMaster.getStrTran_type().trim().length() > 0) ? accountTranMaster.getStrTran_type().trim() : "";   
		if (tranType.length() == 0) 
		{
			tranType = "WDL";
		}
		accountTranMaster.setStrTran_type(tranType);
		
		accountMasterService.updateAccountMasterFields(accountMaster);
		
		//Creating GL Entry Start
		GLAccountTypeMaster glAccountTypeMaster = new GLAccountTypeMaster();
		glAccountTypeMaster.setTranId(accountTranMaster.getStrTxn_id());
		
		glAccountTypeMaster.setUserAccountType(senderAccountInfo.getStrGLAccountType());//Linked GL Account Type
		
		//glAccountTypeMaster.setStrGLAccountType("ULB");
		glAccountTypeMaster.setTranType("WDL");
		glAccountTypeMaster.setStrGLAccountDescription("Withdrawal");
		
		TransactionConfig transactionConfig = new TransactionConfig();
		transactionConfig.setTxnAmount(String.valueOf(txnAmount));
		transactionConfig.setGlAccountTypeMaster(glAccountTypeMaster);			
		
		glTransactionHandler.addAndUpdateGLAccount(transactionConfig);
		//Creating GL Entry End
	}

	@Override
	public void updateRecipientAccountMaster(AccountTranMaster accountTranMaster) throws Exception 
	{
	//	Double txnAmount = Double.parseDouble(accountTranMaster.getStrTransaction_amount());
		Double txnAmount = Double.parseDouble(accountTranMaster.getStrTransaction_amount().toPlainString());

		AccountCreation recipientAccountInfo = new AccountCreation();
		recipientAccountInfo.setStrAccountNumber(accountTranMaster.getReceipentAccountNo());
		
		//recipientAccountInfo = accountMasterService.getRecipientAccountInformation(recipientAccountInfo);
		recipientAccountInfo = accountMasterService.getRecipientAccountInformationWithoutCustId(recipientAccountInfo);
		
	//	String closingBalance = (recipientAccountInfo.getStrClosingBalance()!=null && recipientAccountInfo.getStrClosingBalance().trim().length()>0) ? recipientAccountInfo.getStrClosingBalance():"0";
		String closingBalance = (recipientAccountInfo.getStrClosingBalance() != null && recipientAccountInfo.getStrClosingBalance().compareTo(BigDecimal.ZERO) > 0) ? recipientAccountInfo.getStrClosingBalance().toString() : "0";
		
		//Double closingBal = Double.parseDouble(recipientAccountInfo.getStrClosingBalance()) +  txnAmount;
		Double closingBal = Double.parseDouble(closingBalance) +  txnAmount;
		//String strClosingBalance = Utils.decimalFormat.format(closingBal);
		
		AccountMaster accountMaster = new AccountMaster();	
		
		accountMaster.setStrClosingBalance(new BigDecimal(closingBal));	
		accountMaster.setStrAccountNumber(recipientAccountInfo.getStrAccountNumber());
		accountMaster.setStrCustId(recipientAccountInfo.getStrCustId());			
		
		accountTranMaster.setStrReceipentAccountType(recipientAccountInfo.getStrAccountType());
	//	accountTranMaster.setStrReceipentClosingBalance(closingBal);
		accountTranMaster.setStrReceipentClosingBalance(closingBal.toString());

		
		String tranType = (accountTranMaster.getStrTran_type()!=null && accountTranMaster.getStrTran_type().trim().length() > 0) ? accountTranMaster.getStrTran_type().trim() : "";   
		if (tranType.length() == 0) 
		{
			tranType = "DPT";
		}
		accountTranMaster.setStrTran_type(tranType);
		
		accountMasterService.updateAccountMasterFields(accountMaster);	
		
		//Creating GL Entry Start
		GLAccountTypeMaster glAccountTypeMaster = new GLAccountTypeMaster();
		
		glAccountTypeMaster.setTranId(accountTranMaster.getStrTxn_id());
		
		glAccountTypeMaster.setUserAccountType(recipientAccountInfo.getStrGLAccountType());//Added Linked GL account Type.
		//glAccountTypeMaster.setStrGLAccountType("ULB");
		
		glAccountTypeMaster.setTranType("DPT");
		glAccountTypeMaster.setStrGLAccountDescription("Deposit");
		
		TransactionConfig transactionConfig = new TransactionConfig();
		transactionConfig.setTxnAmount(String.valueOf(txnAmount));
		transactionConfig.setGlAccountTypeMaster(glAccountTypeMaster);	
		
		glTransactionHandler.addAndUpdateGLAccount(transactionConfig);
		//Creating GL Entry End
	}

	@Override
	public void addSenderAccountStatement(AccountTranMaster accountTranMaster) throws Exception 
	{
		AccountStatement accountStatement = new AccountStatement();
		
		accountStatement.setStrAccountNumber(accountTranMaster.getSenderAccountNo());			
		accountStatement.setStrAccountType(accountTranMaster.getStrSenderAccountType());			
		accountStatement.setStrClosingBalance(Utils.stringToBigDecimal(accountTranMaster.getStrSenderClosingBalance()));			
		accountStatement.setStrTransactionAmount(accountTranMaster.getStrTransaction_amount());			
		accountStatement.setStrTransactionID(accountTranMaster.getStrTxn_id());			
		accountStatement.setStrTransactionType(accountTranMaster.getStrTran_type());
		
		accountStatement.setStrNaration("Amount Transfer Successfully.");
		accountStatement.setStrIsGLType("N");
		accountStatement.setStrTransactionMode("DEBIT");
		
		accountStatementService.saveSenderAccountstAccountStatement(accountStatement);
	}

	@Override
	public void addRecipientAccountStatement(AccountTranMaster accountTranMaster) throws Exception 
	{
		AccountStatement accountStatement = new AccountStatement();
		
		accountStatement.setStrAccountNumber(accountTranMaster.getReceipentAccountNo());			
		accountStatement.setStrAccountType(accountTranMaster.getStrReceipentAccountType());			
		accountStatement.setStrClosingBalance(Utils.stringToBigDecimal(accountTranMaster.getStrReceipentClosingBalance()));			
		accountStatement.setStrTransactionAmount(accountTranMaster.getStrTransaction_amount());			
		accountStatement.setStrTransactionID(accountTranMaster.getStrTxn_id());			
		accountStatement.setStrTransactionType(accountTranMaster.getStrTran_type());
		
		accountStatement.setStrIsGLType("N");
		accountStatement.setStrNaration("Amount Credited Successfully.");
		accountStatement.setStrTransactionMode("CREDIT");
		
		accountStatementService.saveRecipientAccountStatement(accountStatement);
	}

	@Override
	public void addTransactionMasterData(AccountTranMaster accountTranMaster) throws Exception 
	{
		TransactionTypeModel transactionTypeModel = getTransactionTypeObject(accountTranMaster);			
		accountTranMaster.setStrProcessingCode(transactionTypeModel.getStrProcessingCode());
		
		accountTranMaster.setStrFrom_account_number(accountTranMaster.getSenderAccountNo());
		accountTranMaster.setStrTo_account_number(accountTranMaster.getReceipentAccountNo());
		accountTranMaster.setStrTxn_id(accountTranMaster.getStrTxn_id());
		accountTranMaster.setSwitchTxDate(Utils.getCurrentDate());
		accountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());
		accountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
		accountTranMaster.setStrResponseCode("00");
		
		accountTranMasterService.addAccountTransactionData(accountTranMaster);
	}

	@Override
	public void addCreditCardRelatedEntry(AccountTranMaster accountTranMaster) throws Exception 
	{
		//Double outStandingBalance = Double.parseDouble(accountTranMaster.getStrTotalOutstandingBal());
		
		TransactionTypeModel transactionTypeModel = getTransactionTypeObject(accountTranMaster);			
		
		if ("Y".equalsIgnoreCase(accountTranMaster.getStrIsRevolvingCredit())) 
		{
			RevolvingCreditCardTxnMaster revolvingCreditCardTxnMaster = new RevolvingCreditCardTxnMaster();
			revolvingCreditCardTxnMaster.setStrAccountNumber(accountTranMaster.getSenderAccountNo());
			revolvingCreditCardTxnMaster.setStrAccountType(accountTranMaster.getStrSenderAccountType());
			
			RevolvingCreditCardMaster revolvingCreditCardMaster = new RevolvingCreditCardMaster();
			
			String billingYearAndMonthAndDay = Utils.getBillingYearAndMonthAndDay(accountTranMaster.getStrBillingCycleDate());
			billingYearAndMonthAndDay = billingYearAndMonthAndDay.substring(billingYearAndMonthAndDay.indexOf("-") + 1);
			
			revolvingCreditCardMaster.setStrBillingMonthAndDay(billingYearAndMonthAndDay);
			revolvingCreditCardMaster.setStrGracePeriodInDays(new BigInteger(accountTranMaster.getRevolvingGracePeriodInDays()));
			
			String remainingGracePeriod = revolvingCreditCardService.getRemainingGracePeriodInDays(revolvingCreditCardMaster);
			
			/*
			if (outStandingBalance == 0)
			{
				revolvingCreditCardTxnMaster.setStrRemaningGracePeriod(accountTranMaster.getRevolvingGracePeriodInDays());
			}
			else
			{
				RevolvingCreditCardMaster revolvingCreditCardMaster = new RevolvingCreditCardMaster();
				revolvingCreditCardMaster.setStrAccounNumber(accountTranMaster.getSenderAccountNo());
				
				String remainingGracePeriodInDays =	revolvingCreditCardService.getRemainingGracePeriodInDays(revolvingCreditCardMaster);
				if (remainingGracePeriodInDays!=null && Long.parseLong(remainingGracePeriodInDays) == 0)
				{
					remainingGracePeriodInDays = accountTranMaster.getRevolvingGracePeriodInDays();
				}
				
				revolvingCreditCardTxnMaster.setStrRemaningGracePeriod(remainingGracePeriodInDays);
			}
			*/
			revolvingCreditCardTxnMaster.setStrRemaningGracePeriod(new BigInteger(remainingGracePeriod));
			revolvingCreditCardTxnMaster.setStrTranType(accountTranMaster.getStrTran_type());
			
			revolvingCreditCardTxnMaster.setStrTranTypeDes(transactionTypeModel.getStrTxnTypeDescrp());
			
			revolvingCreditCardTxnMaster.setStrTxnAmount(accountTranMaster.getStrTransaction_amount());
			revolvingCreditCardTxnMaster.setStrTxnId(accountTranMaster.getStrTxn_id());
			revolvingCreditCardTxnMaster.setTxnDate(Utils.getCurrentDate());
			revolvingCreditCardTxnMaster.setTxnTime(Utils.getFormattedCurrentTime());
			
			revolvingCreditCardTxnService.addAccountTransactionData(revolvingCreditCardTxnMaster);
		}
		else
		{
			AccountCreditCardTransactionModel accountCreditCardTransactionModel = new AccountCreditCardTransactionModel();
			
			accountCreditCardTransactionModel.setStrAccountNumber(accountTranMaster.getSenderAccountNo());
			accountCreditCardTransactionModel.setStrAccountType(accountTranMaster.getStrSenderAccountType());
			accountCreditCardTransactionModel.setStrIsPaid("N");
			accountCreditCardTransactionModel.setTxnDate(Utils.getCurrentDate());
			accountCreditCardTransactionModel.setStrTransactionAmount(accountTranMaster.getStrTransaction_amount());
			accountCreditCardTransactionModel.setStrTransactionType(accountTranMaster.getStrTran_type());
			accountCreditCardTransactionModel.setStrTranTypeDescription(transactionTypeModel.getStrTxnTypeDescrp());
			accountCreditCardTransactionModel.setStrTxnTime(Utils.getStrTime());
			
			accountCreditCardTxnServices.addAccountCreditCardTransactionModel(accountCreditCardTransactionModel);
		}
	}

	@Override
	public TransactionTypeModel getTransactionTypeObject(AccountTranMaster accountTranMaster) throws Exception
	{
		TransactionTypeModel transactionTypeModel = null;
		try 
		{
			
			transactionTypeModel = new TransactionTypeModel();
			if (accountTranMaster.getStrTran_type()!=null && accountTranMaster.getStrTran_type().trim().length() > 0) 
			{
				transactionTypeModel.setStrTxnTypeKeyWord(accountTranMaster.getStrTran_type());			
			}
			transactionTypeModel = transactionTypeService.getTransactionTypeMaster(transactionTypeModel);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return transactionTypeModel;
	}

	@Override
	public void updateAccountMasterSomeFields(AccountCreation accountCreation) throws Exception
	{
		accountMasterService.updateAccountMasterSomeFields(accountCreation);
	}
	
	@Override
	public TransactionConfig verifyCustomerPin(AccountCreation accountMaster) throws Exception {
		
		
		TransactionConfig  processResponse = new TransactionConfig(); 
		CustomerIdCreation  customerIdCreation = new CustomerIdCreation();
		customerIdCreation.setStrCustId(accountMaster.getStrCustId());
		String s = ams.cms.utility.Utils.generateHash(accountMaster.getStrCustPin());
		String existingPIN = customerIdDao.getCustomerPIN(customerIdCreation);
		if (existingPIN != null)
		{
			
			if (existingPIN.equals(ams.cms.utility.Utils.generateHash(accountMaster.getStrCustPin()))) 
			{
				processResponse.setCode("S0000");
				processResponse.setMessage("Successfully Matched.");
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Pin Not Match .");
			}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Enter The Pin.");
		}
			
		
		return processResponse;
	}
	
}
