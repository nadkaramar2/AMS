package ams.cms.services.impl;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardResponse;
import ams.cms.dao.TransactionTypeDao;
import ams.cms.model.TransactionTypeModel;
import ams.cms.services.TransactionTypeService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class TransactionTypeServiceImpl implements TransactionTypeService 
{
	@Autowired
	TransactionTypeDao transactionTypeDao;
	
	@Override
	public int addTransactionTypelist(TransactionTypeModel transactionTypeModel) 
	{
		//TransactionTypeServiceImpl impl = new TransactionTypeServiceImpl();
		try 
		{ 
			if (transactionTypeModel != null)
			{		
				if (transactionTypeModel.getStage2BankDebitGlAccountNumber() !=null && transactionTypeModel.getStage2BankDebitGlAccountNumber().trim().length() > 0)
				{
				transactionTypeModel.setStage2BankDebitGlAccountNumber(transactionTypeModel.getStage2BankDebitGlAccountNumber().split("-")[1]);
				}
	
				if (transactionTypeModel.getStage2BankCredittGlAccountNumber() !=null && transactionTypeModel.getStage2BankCredittGlAccountNumber().trim().length() > 0)
				{
				transactionTypeModel.setStage2BankCredittGlAccountNumber(transactionTypeModel.getStage2BankCredittGlAccountNumber().split("-")[1]);
				}

				if (transactionTypeModel.getStage2WalletDebitGlAccountNumber() !=null && transactionTypeModel.getStage2WalletDebitGlAccountNumber().trim().length() > 0)
				{
				transactionTypeModel.setStage2WalletDebitGlAccountNumber(transactionTypeModel.getStage2WalletDebitGlAccountNumber().split("-")[1]);
				}
							
				if (transactionTypeModel.getStage2WalletCreditGlAccountNumber() !=null && transactionTypeModel.getStage2WalletCreditGlAccountNumber().trim().length() > 0)
				{
				transactionTypeModel.setStage2WalletCreditGlAccountNumber(transactionTypeModel.getStage2WalletCreditGlAccountNumber().split("-")[1]);
				}
				
				if (transactionTypeModel.getStage3BankDebitGlAccountNumber() !=null && transactionTypeModel.getStage3BankDebitGlAccountNumber().trim().length() > 0)
				{
				transactionTypeModel.setStage3BankDebitGlAccountNumber(transactionTypeModel.getStage3BankDebitGlAccountNumber().split("-")[1]);
				}
							    
				if (transactionTypeModel.getStage3BankCreditGlAccountNumber() !=null && transactionTypeModel.getStage3BankCreditGlAccountNumber().trim().length() > 0)
				{
				transactionTypeModel.setStage3BankCreditGlAccountNumber(transactionTypeModel.getStage3BankCreditGlAccountNumber().split("-")[1]);
				}
			
			    if (transactionTypeModel.getStage3WalletDebitGlAccountNumber() !=null && transactionTypeModel.getStage3WalletDebitGlAccountNumber().trim().length() > 0)
				{
				    transactionTypeModel.setStage3WalletDebitGlAccountNumber(transactionTypeModel.getStage3WalletDebitGlAccountNumber().split("-")[1]);
				}
				
				if (transactionTypeModel.getStage3WalletCreditGlAccountNumber() !=null && transactionTypeModel.getStage3WalletCreditGlAccountNumber().trim().length() > 0)
				{
				    transactionTypeModel.setStage3WalletCreditGlAccountNumber(transactionTypeModel.getStage3WalletCreditGlAccountNumber().split("-")[1]);
				}
				
				// ---------------Pramod
				if (transactionTypeModel.getStage2DebitAccNo() !=null && transactionTypeModel.getStage2DebitAccNo().trim().length() > 0 && transactionTypeModel.getStage2DebitAccNo().indexOf("-") != -1)
				{
				    transactionTypeModel.setStage2DebitAccNo(transactionTypeModel.getStage2DebitAccNo().split("-")[1]);
				}
				
				if (transactionTypeModel.getStage3DebitAccNo() !=null && transactionTypeModel.getStage3DebitAccNo().trim().length() > 0 && transactionTypeModel.getStage3DebitAccNo().indexOf("-") != -1)
				{
				    transactionTypeModel.setStage3DebitAccNo(transactionTypeModel.getStage3DebitAccNo().split("-")[1]);
				}
				
				if (transactionTypeModel.getStage2CreditAccNo() !=null && transactionTypeModel.getStage2CreditAccNo().trim().length() > 0 && transactionTypeModel.getStage2CreditAccNo().indexOf("-") != -1)
				{
				    transactionTypeModel.setStage2CreditAccNo(transactionTypeModel.getStage2CreditAccNo().split("-")[1]);
				}
				
				if (transactionTypeModel.getStage3CreditAccNo() !=null && transactionTypeModel.getStage3CreditAccNo().trim().length() > 0 && transactionTypeModel.getStage3CreditAccNo().indexOf("-") != -1)
				{
				    transactionTypeModel.setStage3CreditAccNo(transactionTypeModel.getStage3CreditAccNo().split("-")[1]);
				}
				// ------------------Pramod 
				
				// Added by Pramod Shirke added validation and set from backend if values are blank & null
				
				/*if(transactionTypeModel.getInterestPercentage() !=null && transactionTypeModel.getInterestPercentage().equals("") )
				{
					 if(transactionTypeModel.getInterestPercentage().equals(""))
					 {
						 transactionTypeModel.setInterestPercentage(new BigDecimal("0.00"));
					 }
				}*/
				
				// Added by Pramod Shirke.
				transactionTypeModel = setAdditionInfoData(transactionTypeModel);
				transactionTypeModel = setStage2data(transactionTypeModel);
				transactionTypeModel = setStage3data(transactionTypeModel);
				
				// Added by Pramod Shirke.
					
			}
			
			Serializable serializableKey = transactionTypeDao.save(transactionTypeModel);
			System.err.println(serializableKey);
			String keyString = serializableKey.toString();
			int integerKey = Integer.parseInt(keyString);
			return integerKey;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	   return 0;
	}


	@Override
	public TransactionTypeModel getTransactionTypeMaster(TransactionTypeModel transactionTypeModel) throws Exception {
		return transactionTypeDao.getTransactionTypeMaster(transactionTypeModel);
	}

	@Override
	public String getTranTypeByProcessinCode(String proceessingCode) {
		return transactionTypeDao.getTranTypeByProcessinCode(proceessingCode);
	}
	
	@Override
	public List<TransactionTypeModel> getTransactionTypeData(TransactionTypeModel transactionTypeModel) 
	{
		return transactionTypeDao.getTransactionTypeData(transactionTypeModel);
	}

	@Override
	public TransactionTypeModel getGlAccountNoByTxnKeyword(TransactionTypeModel transactionTypeModel) {
		return transactionTypeDao.getGlAccountNoByTxnKeyword(transactionTypeModel);
	}
	
	@Override
	public boolean isTransactionTypeAlreadyExist(TransactionTypeModel transactionTypeModel) 
	{
		return transactionTypeDao.isTransactionTypeAlreadyExist(transactionTypeModel);
	}


	@Override
	public boolean isGLAccountTypeExist(TransactionTypeModel transactionTypeModel) 
	{
		return transactionTypeDao.isGLAccountTypeExist(transactionTypeModel);
	}


	@Override
	public ProcessWebResponse getTxnTypeCreationDataPagination(TransactionTypeModel transactionTypeModel, String pageno,
			String rwcount) {{
				ProcessWebResponse processWebResponse= new ProcessWebResponse();
				try {
					int offset = Utils.getOffsetValue(pageno,rwcount);
					processWebResponse=transactionTypeDao.getTxnTypeCreationDataPagination(transactionTypeModel,pageno,offset);
							double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
					if(String.valueOf(pageCount).lastIndexOf(".") > 0)
					{
						String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
						pageCount = Double.parseDouble(pageCnt)+1;
					}
			        processWebResponse.setPageCount(pageCount);
				}
				catch(Exception e) {
					e.printStackTrace();
				}
				return processWebResponse;
			}}


	@Override
	public TransactionTypeModel addTransactionTypeData(TransactionTypeModel transactionTypeModel)
	{
		try 
		{
			transactionTypeDao.save(transactionTypeModel);
			return transactionTypeModel;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	   return null;
	}


	@Override
	public boolean isProcessCodeAlreadyExist(TransactionTypeModel transactionTypeModel)
	{
		return transactionTypeDao.isProcessCodeAlreadyExist(transactionTypeModel);
	}
	
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - Start.
	@Override
	public int updateTranMasterFields(TransactionTypeModel transactionTypeModel) 
	{
		
		// Added by Pramod Shirke to handle validation and set filed on the basis.
		transactionTypeModel = setAdditionInfoData(transactionTypeModel);
		transactionTypeModel = setStage2data(transactionTypeModel);
		transactionTypeModel = setStage3data(transactionTypeModel);
		// Added by Pramod Shirke to handle validation and set filed on the basis.
		return transactionTypeDao.updateTranMasterFields(transactionTypeModel);
	}
	// Added by Pramod Shirke to update tran type master data on 29-12-2023 - End.

   // Added by pramod Shirke to getData.
	@Override
	public TransactionTypeModel getTransactionTypeMasterDetailData(TransactionTypeModel transactionTypeModel)
			throws Exception {
		// TODO Auto-generated method stub
		return transactionTypeDao.getTransactionTypeMasterDetailData(transactionTypeModel);
	}
	
	public TransactionTypeModel setStage2data(TransactionTypeModel transactionTypeModel )
	{
		if( transactionTypeModel.getIsMerchantTxnAllowed() != null  && transactionTypeModel.getIsMerchantTxnAllowed().equalsIgnoreCase("N") )
		{
			transactionTypeModel.setIsHoldAmountApplicable("N");
		}
		
		if( transactionTypeModel.getIsHoldAmountApplicable() != null  && transactionTypeModel.getIsHoldAmountApplicable().equalsIgnoreCase("N") )
		{
			transactionTypeModel.setStage2HoldRelease("N");
		}
		
		if( transactionTypeModel.getIsInterestPayableApplicable() != null  && transactionTypeModel.getIsInterestPayableApplicable().equalsIgnoreCase("N") )
		{
			transactionTypeModel.setStage2InterestPayablePostingApplicable("N");
		}
		
	    if(transactionTypeModel.getIsTxnBatchRequired() != null && transactionTypeModel.getIsTxnBatchRequired().trim().length() > 0 && transactionTypeModel.getIsTxnBatchRequired().equalsIgnoreCase("N"))
	    {
	    	transactionTypeModel.setIsStage2TxnPostingAtBank("N");
	    	transactionTypeModel.setIsStage2ControlTransferIn("");
	    	
	    	transactionTypeModel.setStage2WalletCreditGlAccountNumber("");
	    	transactionTypeModel.setStage2WalletDebitGlAccountNumber("");
	    	
	    	transactionTypeModel.setIsStage2TxnPostingAms("N");
	    	transactionTypeModel.setStage2BankCredittGlAccountNumber("");
	    	transactionTypeModel.setStage2BankDebitGlAccountNumber("");
	    	
	    	transactionTypeModel.setIsStage2GlDebitAcc("N");
	    	transactionTypeModel.setIsStage2GlCreditAcc("N");
	    	
	    	transactionTypeModel.setStage2DebitAccNo("");
	    	transactionTypeModel.setStage2CreditAccNo("");
	    	
	    	transactionTypeModel.setStage2HoldRelease("N");
	    	transactionTypeModel.setStage2InterestPayablePostingApplicable("N");
	    	transactionTypeModel.setStage2ProcessorFeesApplicable("N");
	    }
	    else if(transactionTypeModel.getIsTxnBatchRequired() != null && transactionTypeModel.getIsTxnBatchRequired().trim().length() > 0 && transactionTypeModel.getIsTxnBatchRequired().equalsIgnoreCase("Y"))
	    {
	    	if(transactionTypeModel.getIsStage2TxnPostingAtBank().equalsIgnoreCase("N"))
	    	{
	    		transactionTypeModel.setStage2BankCredittGlAccountNumber("");
	    		transactionTypeModel.setStage2BankDebitGlAccountNumber("");
	    	}
	    	
	    	if(transactionTypeModel.getIsStage2TxnPostingAms().equalsIgnoreCase("N") && transactionTypeModel.getIsStage2TxnPostingAms().trim().length() > 0 )
	    	{
	    		transactionTypeModel.setIsStage2ControlTransferIn("");
		    	transactionTypeModel.setStage2WalletCreditGlAccountNumber("");
		    	transactionTypeModel.setStage2WalletDebitGlAccountNumber("");
		    	
		    	transactionTypeModel.setIsStage2GlDebitAcc("");
		    	transactionTypeModel.setIsStage2GlCreditAcc("");
		    	
		    	transactionTypeModel.setStage2DebitAccNo("");
		    	transactionTypeModel.setStage2CreditAccNo("");
	    	}
	    	else if(transactionTypeModel.getIsStage2TxnPostingAms().equalsIgnoreCase("Y"))
	    	{
	    		if(transactionTypeModel.getIsStage2ControlTransferIn().equalsIgnoreCase("N"))
	    		{
	    			transactionTypeModel.setStage2WalletCreditGlAccountNumber("");
			    	transactionTypeModel.setStage2WalletDebitGlAccountNumber("");
			    	
			    	if(transactionTypeModel.getIsStage2GlCreditAcc().equalsIgnoreCase(""))
	    			{
	    				transactionTypeModel.setStage2CreditAccNo("");
	    			}
			    	
			    	if(transactionTypeModel.getIsStage2GlDebitAcc().equalsIgnoreCase(""))
	    			{
	    				transactionTypeModel.setStage2DebitAccNo("");
	    			}
	    		}
	    		else if(transactionTypeModel.getIsStage2ControlTransferIn().equalsIgnoreCase("Y")) 
	    		{
	    			transactionTypeModel.setIsStage2GlDebitAcc("");
	    			transactionTypeModel.setStage2DebitAccNo("");
	    			
	    			if(transactionTypeModel.getIsStage2GlCreditAcc().equalsIgnoreCase(""))
	    			{
	    				transactionTypeModel.setStage2CreditAccNo("");
	    			}
	    		}
	    		else if(transactionTypeModel.getIsStage2ControlTransferIn().trim().equalsIgnoreCase(""))
	    		{
	    			transactionTypeModel.setIsStage2GlDebitAcc("");
	    			transactionTypeModel.setStage2DebitAccNo("");
	    			
	    			transactionTypeModel.setIsStage2GlCreditAcc("");
	    			transactionTypeModel.setStage2CreditAccNo("");
	    			
	    			transactionTypeModel.setStage2WalletCreditGlAccountNumber("");
			    	transactionTypeModel.setStage2WalletDebitGlAccountNumber("");
	    		}
	    		
	    	}
	    }
	    return transactionTypeModel;
	}
	
	public TransactionTypeModel setStage3data(TransactionTypeModel transactionTypeModel )
	{	
		
		if( transactionTypeModel.getIsHoldAmountApplicable() != null  && transactionTypeModel.getIsHoldAmountApplicable().equalsIgnoreCase("N") && transactionTypeModel.getIsHoldAmountApplicable().trim().length() > 0 )
		{
			transactionTypeModel.setStage3HoldRelease("N");
		}
		
		if( transactionTypeModel.getIsInterestPayableApplicable() != null  && transactionTypeModel.getIsInterestPayableApplicable().equalsIgnoreCase("N") && transactionTypeModel.getIsInterestPayableApplicable().trim().length() > 0 )
		{
			transactionTypeModel.setStage3InterestPayablePostingApplicable("N");
		}
		
	    if(transactionTypeModel.getProcessorApplicable() != null && transactionTypeModel.getProcessorApplicable().trim().length() > 0 && transactionTypeModel.getProcessorApplicable().equalsIgnoreCase("Y"))
	    {
	    	transactionTypeModel.setIsStage3TxnPostingAtBank("N");
	    	transactionTypeModel.setIsStage3ControlTransferIn("");
	    	
	    	transactionTypeModel.setStage3BankCreditGlAccountNumber("");
	    	transactionTypeModel.setStage3BankDebitGlAccountNumber("");
	    	
	    	transactionTypeModel.setIsStage3TxnPostingAms("N");
	    	transactionTypeModel.setStage3WalletCreditGlAccountNumber("");
	    	transactionTypeModel.setStage3WalletDebitGlAccountNumber("");
	    	
	    	transactionTypeModel.setIsStage3GlDebitAcc("");
	    	transactionTypeModel.setIsStage3GlCreditAcc("");
	    	
	    	transactionTypeModel.setStage3DebitAccNo("");
	    	transactionTypeModel.setStage3CreditAccNo("");
	    	
	    	transactionTypeModel.setStage3HoldRelease("N");
	    	transactionTypeModel.setStage3InterestPayablePostingApplicable("N");
	    	transactionTypeModel.setStage3ProcessorFeesApplicable("N");
	    }
	    else if(transactionTypeModel.getProcessorApplicable() != null && transactionTypeModel.getProcessorApplicable().trim().length() > 0 && transactionTypeModel.getProcessorApplicable().equalsIgnoreCase("N"))
	    {
	    	if(transactionTypeModel.getIsStage3TxnPostingAtBank().equalsIgnoreCase("N"))
	    	{
	    		transactionTypeModel.setStage3BankCreditGlAccountNumber("");
	    		transactionTypeModel.setStage3BankDebitGlAccountNumber("");
	    	}
	    	
	    	if(transactionTypeModel.getIsStage3TxnPostingAms().equalsIgnoreCase("N") && transactionTypeModel.getIsStage3TxnPostingAms().trim().length() > 0 )
	    	{
	    		transactionTypeModel.setIsStage3ControlTransferIn("");
		    	transactionTypeModel.setStage3WalletCreditGlAccountNumber("");
		    	transactionTypeModel.setStage3WalletDebitGlAccountNumber("");
		    	
		    	transactionTypeModel.setIsStage3GlDebitAcc("");
		    	transactionTypeModel.setIsStage3GlCreditAcc("");
		    	
		    	transactionTypeModel.setStage3DebitAccNo("");
		    	transactionTypeModel.setStage3CreditAccNo("");
	    	}
	    	else if(transactionTypeModel.getIsStage3TxnPostingAms().equalsIgnoreCase("Y"))
	    	{
	    		if(transactionTypeModel.getIsStage3ControlTransferIn().equalsIgnoreCase("N") )
	    		{
	    			transactionTypeModel.setStage3WalletCreditGlAccountNumber("");
			    	transactionTypeModel.setStage3WalletDebitGlAccountNumber("");
			    	
			    	if(transactionTypeModel.getIsStage3GlCreditAcc().equalsIgnoreCase(""))
	    			{
	    				transactionTypeModel.setStage3CreditAccNo("");
	    			}
			    	
			    	if(transactionTypeModel.getIsStage3GlDebitAcc().equalsIgnoreCase(""))
	    			{
	    				transactionTypeModel.setStage3DebitAccNo("");
	    			}
	    		}
	    		else if(transactionTypeModel.getIsStage3ControlTransferIn().equalsIgnoreCase("Y")) 
	    		{
	    			transactionTypeModel.setIsStage3GlDebitAcc("");
	    			transactionTypeModel.setStage3DebitAccNo("");
	    			
	    			if(transactionTypeModel.getIsStage3GlCreditAcc().equalsIgnoreCase(""))
	    			{
	    				transactionTypeModel.setStage3CreditAccNo("");
	    			}
	    		}
	    		else if(transactionTypeModel.getIsStage3ControlTransferIn().trim().equalsIgnoreCase(""))
	    		{
	    			transactionTypeModel.setIsStage3GlDebitAcc("");
	    			transactionTypeModel.setStage3DebitAccNo("");
	    			
	    			transactionTypeModel.setIsStage3GlCreditAcc("");
	    			transactionTypeModel.setStage3CreditAccNo("");
	    			
	    			transactionTypeModel.setStage3WalletCreditGlAccountNumber("");
			    	transactionTypeModel.setStage3WalletDebitGlAccountNumber("");
	    		}
	    	}
	    }
	    return transactionTypeModel;
	}
	
	public TransactionTypeModel setAdditionInfoData(TransactionTypeModel transactionTypeModel )
	{
		if (transactionTypeModel.getIsZeroAmountAllow() != null && transactionTypeModel.getIsZeroAmountAllow().trim().length() > 0)
		{
			 if(transactionTypeModel.getIsZeroAmountAllow().equalsIgnoreCase("Y"))
			 {
				 transactionTypeModel.setStrGLAccountType("");
				 transactionTypeModel.setStrGLAccountNo("");
			 }
		}
		
		if(transactionTypeModel.getIsConvenienceApplicable() != null && transactionTypeModel.getIsConvenienceApplicable().trim().length() > 0)
		{
			 if(transactionTypeModel.getIsConvenienceApplicable().equalsIgnoreCase("N"))
			 {
				 transactionTypeModel.setConveniencefeeType("");
			 }
		}
		
		if(transactionTypeModel.getIsLevyFeeApplicable() != null && transactionTypeModel.getIsLevyFeeApplicable().trim().length() > 0)
		{
			 if(transactionTypeModel.getIsLevyFeeApplicable().equalsIgnoreCase("N"))
			 {
				 transactionTypeModel.setLevyFeeType("");
			 }
		}
		
		if(transactionTypeModel.getIsMscApplicable() != null && transactionTypeModel.getIsMscApplicable().trim().length() > 0)
		{
			 if(transactionTypeModel.getIsMscApplicable().equalsIgnoreCase("N"))
			 {
				 transactionTypeModel.setMscType("");
			 }
		}
		
		if(transactionTypeModel.getIsMerchantTxnAllowed() != null && transactionTypeModel.getIsMerchantTxnAllowed().trim().length() > 0 )
		{
			 if(transactionTypeModel.getIsMerchantTxnAllowed().equalsIgnoreCase("N"))
			 {
				 transactionTypeModel.setIsHoldAmountApplicable("N");;
			 }
		}
		
		if(transactionTypeModel.getIsHoldAmountApplicable() != null && transactionTypeModel.getIsHoldAmountApplicable().trim().length() > 0 )
		{
			 if(transactionTypeModel.getIsHoldAmountApplicable().equalsIgnoreCase("N"))
			 {
				 transactionTypeModel.setStage2HoldRelease("N");
				 transactionTypeModel.setStage3HoldRelease("N");
			 }
		}
		
		if(transactionTypeModel.getIsInterestPayableApplicable() != null && transactionTypeModel.getIsInterestPayableApplicable().trim().length() > 0 )
		{
			 if(transactionTypeModel.getIsInterestPayableApplicable().equalsIgnoreCase("N"))
			 {
				 transactionTypeModel.setStage2InterestPayablePostingApplicable("N");
				 transactionTypeModel.setStage3InterestPayablePostingApplicable("N");
			 }
		}
		return transactionTypeModel;
	}
	
	//added by ankit for dashboard
			@Override
			public ProcessWebResponse getTransactingTransactionTypes(DashboardRequest dashboardRequest)
			{
				ProcessWebResponse processWebResponse = new ProcessWebResponse();
				try
				{
					Integer totalCountOfTransactionTypeKeyword = transactionTypeDao.getTotalCountOfTransactionTypeKeyword();
					List<Map<String,Object>> transactingTransactionType = transactionTypeDao.getTransactingTransactionType(dashboardRequest);

						processWebResponse.setTotalTxnKeywordCount(totalCountOfTransactionTypeKeyword.toString());
						processWebResponse.setDataList(transactingTransactionType);
						processWebResponse.setCount(String.valueOf(transactingTransactionType.size()));
						processWebResponse.setMessage("Transacting Transaction Types");
						processWebResponse.setStatus("Success");
						processWebResponse.setCode("S0000");
					
				}
				catch(Exception e)
				{
					e.printStackTrace();
					processWebResponse.setMessage("Internal Server Error");
					processWebResponse.setStatus("Error");
					processWebResponse.setCode("E0000");
				}
				return processWebResponse;
			}


			@Override
			public ProcessWebResponse getNonTransactingTransactionTypes(DashboardRequest dashboardRequest)
			{
				ProcessWebResponse processWebResponse = new ProcessWebResponse();
				try 
				{
					Integer totalCountOfTransactionTypeKeyword = transactionTypeDao.getTotalCountOfTransactionTypeKeyword();
					List<Map<String,Object>> notTransactiongTransactionType = transactionTypeDao.getNonTransactingTransactionTypes(dashboardRequest);

						processWebResponse.setTotalTxnKeywordCount(totalCountOfTransactionTypeKeyword.toString());
						processWebResponse.setDataList(notTransactiongTransactionType);		
						processWebResponse.setCount(String.valueOf(notTransactiongTransactionType.size()));
						processWebResponse.setMessage("Non Transacting Transaction Types");
						processWebResponse.setStatus("Success");
						processWebResponse.setCode("S0000");

				}
				catch(Exception e)
				{
					e.printStackTrace();
					processWebResponse.setMessage("Internal Server Error");
					processWebResponse.setStatus("Error");
					processWebResponse.setCode("E0000");
				}
				return processWebResponse;
			}
			


			@Override
			public DashboardResponse getTransactionType(DashboardRequest dashboardRequest)
			{
				DashboardResponse dashboardResponse = new DashboardResponse();
				try 
				{
					Integer totalCountOfTransactionTypeKeyword = transactionTypeDao.getTotalCountOfTransactionTypeKeyword();
					Map<String, Object> transactionTypeForDashboard = transactionTypeDao.getTransactionTypeForDashboard(dashboardRequest);
					Object txnKeyword = transactionTypeForDashboard.get("txnTypeKeyword");
					if(txnKeyword == null)
					{
						transactionTypeForDashboard.replace("txnTypeKeyword", dashboardRequest.getTxnTypeKeyword());
						dashboardResponse.setTotalTxnKeywordCount(totalCountOfTransactionTypeKeyword.toString());
						dashboardResponse.setData(transactionTypeForDashboard);		
						dashboardResponse.setCount("0");
					}
					else
					{
						Object tranTypeCount = transactionTypeForDashboard.get("tranTypeCount");
						dashboardResponse.setTotalTxnKeywordCount(totalCountOfTransactionTypeKeyword.toString());
						dashboardResponse.setData(transactionTypeForDashboard);		
						dashboardResponse.setCount(String.valueOf(tranTypeCount));
					}
					
					dashboardResponse.setMessage("Selected Transaction Type Data");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setCode("S0000");
				}
				catch(Exception e)
				{
					e.printStackTrace();
					dashboardResponse.setMessage("Internal Server Error");
					dashboardResponse.setStatus("Error");
					dashboardResponse.setCode("E0000");
				}
				return dashboardResponse;
			}
			
			
			//added by ankit for dashboard

			//added by ankit for dashboard -new-
			@Override
			public DashboardResponse getControlAndPoolAccountBalance(DashboardRequest dashboardRequest)
			{
				DashboardResponse response = new DashboardResponse();
				try
				{
					
					List<Map<String, Object>> controlAndPoolAccountBalance = transactionTypeDao.getControlAndPoolAccountBalance(dashboardRequest);
					
					if(controlAndPoolAccountBalance.isEmpty())
					{
						response.setMessage("Could Not Find Data");
						response.setStatus("Error");
						response.setCode("E0000");
					}
					else
					{
						response.setData(controlAndPoolAccountBalance.get(0));
						response.setMessage("Control And Pool Accunt Balance");
						response.setStatus("Success");
						response.setCode("S0000");
					}
					return response;
				}
				catch(Exception e)
				{
					e.printStackTrace();
					response.setMessage("Internal Server Error");
					response.setStatus("Error");
					response.setCode("E0000");
				}
				return response;
			}
			//added by ankit for dashboard -new-


			@Override
			public ProcessWebResponse getTransactionTypeSearch(String keyword, String pageno, String rwcount) 
			{
				ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
				try
				{
					int offset = Utils.getOffsetValue(pageno,rwcount);
					processWebResponse = transactionTypeDao.getTransactionTypeSearch(keyword , pageno , offset);
					double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
					if(String.valueOf(pageCount).lastIndexOf(".") > 0)
					{
						String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
						pageCount = Double.parseDouble(pageCnt)+1;
					}
			        processWebResponse.setPageCount(pageCount);
				}
				catch(Exception e) {
					e.printStackTrace();
				}
				return processWebResponse;
			}
}
