package ams.cms.txn.handler;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.config.TransactionConfig;
import ams.cms.logger.AMSLogger;
import ams.cms.services.AccountMasterService;

@Component
public class AccountValidatorImpl implements AccountValidator 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountValidatorImpl.class);
	
	@Autowired
	AccountMasterService accountMasterService;

	@Override
	public TransactionConfig validateAccountStatus(TransactionConfig transactionConfig)
	{
		try
		{
				
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return transactionConfig;
	}

}
