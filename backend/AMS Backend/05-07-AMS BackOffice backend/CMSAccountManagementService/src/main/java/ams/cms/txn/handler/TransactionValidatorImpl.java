package ams.cms.txn.handler;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.api.handler.ExternalTransactionHandler;
import ams.cms.config.CommonConstants;
import ams.cms.config.TransactionConfig;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.utility.Utils;

@Component
public class TransactionValidatorImpl implements TransactionValidator 
{
	@Autowired
	ExternalTransactionHandler externalTransactionHandler;
	
	private AMSLogger amsLogger = AMSLogger.getInstance(TransactionValidatorImpl.class);
	
	@Override
	public TransactionConfig txnValidate(TransactionConfig transactionConfig) throws Exception 
	{
		amsLogger.writeInfoLog("Application Name::["+CommonConstants.applicationName+"]");
		transactionConfig.setCode("S0000");	
		
		//transactionConfig = validateTxnLimits(transactionConfig);
		//Added by Pankaj [Start]
		if("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName))
		{
			if(transactionConfig.getAccountTranType() != null && !transactionConfig.getAccountTranType().equalsIgnoreCase("DPT"))
			{
				TransactionConfig transactionConfigObj = externalTransactionHandler.getTierInfoByCustID(transactionConfig.getAccountCreation());	
				transactionConfig.setTierAccountMaster(transactionConfigObj.getTierAccountMaster());
				transactionConfigObj.setTxnAmount(transactionConfig.getTxnAmount());
				
				transactionConfigObj = externalTransactionHandler.validateDailyLimits(transactionConfigObj);
				if (!"S0000".equalsIgnoreCase(transactionConfigObj.getCode())) 
				{
					transactionConfig.setCode("E0000");
					transactionConfig.setMessage(transactionConfigObj.getMessage());
				}
			}
		}
		else
		{
			if(transactionConfig.getAccountTranType() != null && !transactionConfig.getAccountTranType().equalsIgnoreCase("DPT"))
			{
				transactionConfig = validateTxnLimits(transactionConfig);
			}
		}
		//Added by Pankaj [Start]
		if ("S0000".equalsIgnoreCase(transactionConfig.getCode())) 
		{
			AccountCreation accountCreation = transactionConfig.getAccountCreation();
			if ("C".equalsIgnoreCase(accountCreation.getAccountCategoryType())) 
			{
				transactionConfig = validateCreditLimits(transactionConfig);
			}
			else
			{
				transactionConfig = validateBalance(transactionConfig);
			}
		}
		return transactionConfig;
	}
	
	private TransactionConfig validateTxnLimits(TransactionConfig transactionConfig)
	{
		AccountCreation accountCreation = transactionConfig.getAccountCreation();		
		double txnAmount = Utils.stringToDouble(transactionConfig.getTxnAmount());
		
		String availableDailyLimit = accountCreation.getStrAvailableDailyLimit().toPlainString();
		amsLogger.writeInfoLog("availableDailyLimit::["+availableDailyLimit+"]");
		if( Utils.stringToDouble(availableDailyLimit) < txnAmount )
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Daily Limit Amount Breached.");
			return transactionConfig; 
		}
		
		String availableMonthlyLimit = Utils.bigDecimalToString(accountCreation.getStrAvailableMonthlyLimit());
		amsLogger.writeInfoLog("availableMonthlyLimit::["+availableMonthlyLimit+"]");
		if(Utils.stringToDouble(availableMonthlyLimit) < txnAmount )
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Monthly Limit Amount Breached."); 
			return transactionConfig;
		}
		
		String availableYearlyLimit = Utils.bigDecimalToString(accountCreation.getStrAvailableYearlyLimit());
		amsLogger.writeInfoLog("availableYearlyLimit::["+availableYearlyLimit+"]");		
		if(Utils.stringToDouble(availableYearlyLimit) < txnAmount )
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Yearly Limit Amount Breached.");
			return transactionConfig; 
		}
		return transactionConfig;
	}
	
	private TransactionConfig validateCreditLimits(TransactionConfig transactionConfig) 
	{
		AccountCreation accountCreation = transactionConfig.getAccountCreation();
		double txnAmount = Utils.stringToDouble(transactionConfig.getTxnAmount());
		
	//	double strAblCreditLimit = Utils.stringToDouble(accountCreation.getStrAvailableCreditLimit());
		double strAblCreditLimit = accountCreation.getStrAvailableCreditLimit().doubleValue();

		if(strAblCreditLimit < txnAmount) 
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Available Credit Limit balance Amount Exceeded."); 
		}
		return transactionConfig;
	}
	
	private TransactionConfig validateBalance(TransactionConfig transactionConfig)
	{
		AccountCreation accountCreation = transactionConfig.getAccountCreation();
		double txnAmount = Utils.stringToDouble(transactionConfig.getTxnAmount());
		
		double availableBalance = accountCreation.getStrClosingBalance().doubleValue();
		
		if( availableBalance < txnAmount)
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Insufficient Balance.");
		}
		return transactionConfig;
	}

	@Override
	public TransactionConfig validateCummulativeBalanceLimit(TransactionConfig transactionConfig) throws Exception
	{
		try
		{
			TransactionConfig transactionConfigObj = externalTransactionHandler.getTierInfoByCustID(transactionConfig.getAccountCreation());	
			transactionConfig.setTierAccountMaster(transactionConfigObj.getTierAccountMaster());
			
			transactionConfigObj.setAccountCreation(transactionConfig.getAccountCreation());
			transactionConfigObj.setTxnAmount(transactionConfig.getTxnAmount());
			
			transactionConfigObj = externalTransactionHandler.validateCummulativeTierLimit(transactionConfigObj);
			if (!"S0000".equalsIgnoreCase(transactionConfigObj.getCode())) 
			{
				transactionConfig.setCode("E0000");
				transactionConfig.setMessage(transactionConfig.getMessage());
			}
		}
		catch(Exception e)
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Internal Server Error.");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return transactionConfig;
	}
	
	
}
