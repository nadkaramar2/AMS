package ams.cms.api.handler;

import java.math.BigDecimal;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.api.controller.SignUpController;
import ams.cms.config.CommonConstants;
import ams.cms.config.TransactionConfig;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.TierAccountMaster;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountTypeTierBasedLimitService;
import ams.cms.services.TierAccountMasterService;
import ams.cms.utility.Utils;

@Component
public class ExternalTransactionHandlerImpl implements ExternalTransactionHandler
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ExternalTransactionHandlerImpl.class);
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	AccountTypeTierBasedLimitService accountTypeTierBasedLimitService;
	
	@Autowired
	TierAccountMasterService tierAccountMasterService;
	
	@Override
	public TransactionConfig getTierInfoByCustID(AccountCreation accountCreation) 
	{
		TransactionConfig transactionConfig = new TransactionConfig();
		try
		{
			 TierAccountMaster tierAccountMaster = new TierAccountMaster();
			 tierAccountMaster.setStrAccountNo(accountCreation.getStrAccountNumber());			 
			 
			 tierAccountMaster = tierAccountMasterService.getTierInfoByCustID(tierAccountMaster);
			 amsLogger.writeInfoLog("Inside getTierInfoByCustID:::  tierAccountMaster="+tierAccountMaster);
			 transactionConfig.setTierAccountMaster(tierAccountMaster);
			 
			 transactionConfig.setCode("S0000");	
			 transactionConfig.setMessage("success");
		}
		catch(Exception e)
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Internal server error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return transactionConfig;
	}

	@Override
	public TransactionConfig validateDailyTxnTierLimits(TransactionConfig transactionConfig) {
		try
		{
			if(Utils.stringToDouble(transactionConfig.getStrDailyCumuTxnLimit()) < Utils.stringToDouble(transactionConfig.getTxnAmount()) )
			{
				transactionConfig.setCode("E0000");
				transactionConfig.setMessage("Daily Transaction Limit Breached");
			}
		}
		catch(Exception e)
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Internal server error");
		}
		return transactionConfig;
	}

	@Override
	public TransactionConfig validateCummulativeTierLimit(TransactionConfig transactionConfig) 
	{
		try
		{
			AccountCreation accountCreation = transactionConfig.getAccountCreation();
			String toAccountAvailableBalance = Utils.bigDecimalToString(accountCreation.getStrClosingBalance());
			
			System.out.println("toAccountAvailableBalance::::"+Double.parseDouble(toAccountAvailableBalance));
			System.out.println("transactionAmount:::::::"+Double.parseDouble(transactionConfig.getTxnAmount()));
			
			double updatedBalance = accountCreation.getStrClosingBalance().doubleValue() + Double.parseDouble(transactionConfig.getTxnAmount());
			
			if(Utils.stringToDouble(transactionConfig.getTierAccountMaster().getStrCumulativeBalanceLimit()) < updatedBalance)
			{
				transactionConfig.setCode("E0000");
				transactionConfig.setMessage("Cummulative Balance Limit Breached.");
			}
		}
		catch(Exception e)
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Internal server error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return transactionConfig;
	}
	
	@Override
	public TransactionConfig validateDailyLimits(TransactionConfig transactionConfig)
	{
		try
		{
			TierAccountMaster tierAccountMaster = transactionConfig.getTierAccountMaster();
			if("tier1".equalsIgnoreCase(tierAccountMaster.getStrActiveTier()))
			{
			//	if(tierAccountMaster.getStrTier1DailyCumlimit() < Utils.stringToDouble(transactionConfig.getTxnAmount()) )
				if (tierAccountMaster.getStrTier1DailyCumlimit().doubleValue() < Utils.stringToDouble(transactionConfig.getTxnAmount()))
				{
					transactionConfig.setCode("E0000");
					transactionConfig.setMessage("Daily Transaction Limit Breached");
				}
				else 
				{
				//	if(tierAccountMaster.getStrAvailableTier1DailyCumlimit() < Utils.stringToDouble(transactionConfig.getTxnAmount()) )
					if(tierAccountMaster.getStrAvailableTier1DailyCumlimit().doubleValue() < Utils.stringToDouble(transactionConfig.getTxnAmount()))
					{
						transactionConfig.setCode("E0000");
						transactionConfig.setMessage("Daily Transaction Limit Breached");
					}
				}
			}
			else if ("tier2".equalsIgnoreCase(tierAccountMaster.getStrActiveTier()))
			{
			  //if(tierAccountMaster.getStrTier2DailyCumlimit() < Utils.stringToDouble(transactionConfig.getTxnAmount()) )
				if(tierAccountMaster.getStrTier2DailyCumlimit().doubleValue() < Utils.stringToDouble(transactionConfig.getTxnAmount()))
				{
					transactionConfig.setCode("E0000");
					transactionConfig.setMessage("Daily Transaction Limit Breached");
				}
				else
				{
				//	if(tierAccountMaster.getStrAvailableTier2DailyCumlimit() < Utils.stringToDouble(transactionConfig.getTxnAmount()) )
					if(tierAccountMaster.getStrAvailableTier2DailyCumlimit().doubleValue() < Utils.stringToDouble(transactionConfig.getTxnAmount()))
					{
						transactionConfig.setCode("E0000");
						transactionConfig.setMessage("Daily Transaction Limit Breached");
					}
				}
			}
			else
			{
			  //if(tierAccountMaster.getStrTier3DailyCumlimit() < Utils.stringToDouble(transactionConfig.getTxnAmount()) )
			   if(tierAccountMaster.getStrTier3DailyCumlimit().compareTo(new BigDecimal(transactionConfig.getTxnAmount())) < 0)
				{
					transactionConfig.setCode("E0000");
					transactionConfig.setMessage("Daily Transaction Limit Breached");
				}
				else
				{
				  //if(tierAccountMaster.getStrAvailableTier3DailyCumlimit() < Utils.stringToDouble(transactionConfig.getTxnAmount()) )
					if(tierAccountMaster.getStrTier3DailyCumlimit().compareTo(new BigDecimal(transactionConfig.getTxnAmount())) < 0)
					{
						transactionConfig.setCode("E0000");
						transactionConfig.setMessage("Daily Transaction Limit Breached");
					}
				}
			}
		}
		catch(Exception e)
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Internal server error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return transactionConfig;
	}
	
	@Override
	public TransactionConfig updateLimitValues(TransactionConfig transactionConfig) 
	{
		try
		{
			amsLogger.writeInfoLog("!!!Inside updateLimitValues transactionConfig::["+transactionConfig+"]");
			TierAccountMaster tierAccountMaster = transactionConfig.getTierAccountMaster();
			if("tier1".equalsIgnoreCase(tierAccountMaster.getStrActiveTier()))
			{
			//	double availbeTier1DailyLimit = tierAccountMaster.getStrAvailableTier1DailyCumlimit() - Utils.stringToDouble(transactionConfig.getTxnAmount());
				double availbeTier1DailyLimit = tierAccountMaster.getStrAvailableTier1DailyCumlimit().doubleValue() - Utils.stringToDouble(transactionConfig.getTxnAmount());
				tierAccountMaster.setStrAvailableTier1DailyCumlimit(new BigDecimal(availbeTier1DailyLimit));
			}
			else if("tier2".equalsIgnoreCase(tierAccountMaster.getStrActiveTier()))
			{
				double availbeTier2DailyLimit = tierAccountMaster.getStrAvailableTier2DailyCumlimit().doubleValue() - Utils.stringToDouble(transactionConfig.getTxnAmount());
				tierAccountMaster.setStrAvailableTier2DailyCumlimit(new BigDecimal(availbeTier2DailyLimit));
			}
			else
			{
				double availbeTier3DailyLimit = tierAccountMaster.getStrAvailableTier3DailyCumlimit().doubleValue() - Utils.stringToDouble(transactionConfig.getTxnAmount());
				tierAccountMaster.setStrAvailableTier3DailyCumlimit(new BigDecimal(availbeTier3DailyLimit));
			}
		}
		catch(Exception e)
		{
			transactionConfig.setCode("E0000");
			transactionConfig.setMessage("Internal server error");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		amsLogger.writeInfoLog("Inside updateLimitValues transactionConfig::["+transactionConfig+"]");
		return transactionConfig;
	}
}
