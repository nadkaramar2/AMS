package ams.cms.api.handler;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.api.controller.ThirdPartyTransactionController;
import ams.cms.api.model.BankListResponse;
import ams.cms.config.CommonConstants;
import ams.cms.config.TransactionConfig;
import ams.cms.logger.AMSLogger;
import ams.cms.model.BankDetails;
import ams.cms.services.BankDetailsInfoService;
import ams.cms.services.BankDetailsService;
import ams.cms.txn.handler.ExternalServerHandler;
import ams.cms.util.ProcessResponse;

@Component
public class ThirdPartyTxnHandlerImpl  implements ThirdPartyTxnHandler 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ThirdPartyTransactionController.class);
	@Autowired
	private	BankDetailsService bankDetailsService;
	
	@Autowired
	private	BankDetailsInfoService bankDetailsInfoService;
	
	@Autowired
	ExternalServerHandler externalServerHandler;

	@Override
	public ProcessResponse getThirdPartyBankList(TransactionConfig transactionConfig) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			boolean isDataFound = true;
			if ("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
			{
				List<BankListResponse> bankListResponses = bankDetailsInfoService.getNibssBankList();
				if (bankListResponses!=null && bankListResponses.size() > 0)
				{
					processResponse.setBanksList(bankListResponses);
				}
				else 
				{
					isDataFound = false;
				}
			}
			else
			{
				List<BankDetails> bankNameList = bankDetailsService.getAllBankNameList();
				if (bankNameList != null && bankNameList.size() > 0) 
				{
					List<String> bankNames = new ArrayList<String>();
					for (BankDetails bankDetails: bankNameList) 
					{
						if (bankDetails.getStrBankName()!=null && bankDetails.getStrBankName().trim().length() > 0) 
						{
							bankNames.add(bankDetails.getStrBankName().trim());
						}
					}
					processResponse.setBankNames(bankNames);
				}
				else 
				{
					isDataFound = false;
				}
			}
			if (isDataFound) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMessage("Successfully Retrive bank Name List.");
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("There is No Bank Name List Contain.");
			}
		} 
		catch (Exception e) 
		{
			processResponse.setStatus("Failed");
			processResponse.setCode("E0000");
			processResponse.setMessage("Internal Server Error during get bank name list");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}
	@Override
	public ProcessResponse getThirdPartyAccountName(TransactionConfig transactionConfig) 
	
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			transactionConfig = externalServerHandler.getBeneficiaryInfo(transactionConfig);
			
			if("S0000".equalsIgnoreCase(transactionConfig.getCode())) 
			{
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setAccountHolderName(transactionConfig.getExternalServerRequestResponseModel().getAccountName()) ;
				processResponse.setMessage("Successfully Retrive account name.");
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage(transactionConfig.getMessage());
			}
		} 
		catch (Exception e) 
		{
			processResponse.setStatus("Failed");
			processResponse.setCode("E0000");
			processResponse.setMessage("Internal Server Error during checkBenificiary");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}

}
