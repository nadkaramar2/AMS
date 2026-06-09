package ams.cms.api.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.MerchantTransactionMasterDao;
import ams.cms.api.dao.impl.MerchantTransactionMasterDaoImpl;
import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.request.MerchantTransactionMasterDTO;
import ams.cms.api.response.CustomerByAccountResponse;
import ams.cms.api.response.MerchantBulkSaveData;
import ams.cms.api.response.MerchantTransactionToAccount;
import ams.cms.api.response.MerchantTxnAllResponse;
import ams.cms.api.response.MerchantTxnCollectedResponse;
import ams.cms.api.response.MerchantTxnPGReqRes;
import ams.cms.api.response.MerchantTxnPGResponse;
import ams.cms.api.response.MerchantTxnResponse;
import ams.cms.api.response.MerchantTxnSettledResponse;
import ams.cms.api.service.MerchantTransactionMasterService;
import ams.cms.config.TransactionIdCreationConfigDao;
import ams.cms.constants.TransactionType;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountStatementService;
import ams.cms.services.AccountTranMasterService;
import ams.cms.services.GLAccountStatementService;
import ams.cms.services.GLAccountTypeMasterService;
import ams.cms.services.TransactionIdService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class MerchantTransactionMasterServiceImpl implements MerchantTransactionMasterService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(MerchantTransactionMasterServiceImpl.class);
	
	@Autowired
	private MerchantTransactionMasterDaoImpl merchantTransactionMasterDaoImpl;
	
	@Autowired
	private MerchantTransactionMasterDao merchantTransactionMasterDao;
	
	@Autowired
	private AccountMasterService  accountMasterService;
	
	@Autowired
	private	TransactionIdCreationConfigDao transactionIdCreationConfigDao;
	
	@Autowired
	private GLAccountStatementService glAccountStatementService;
	
	@Autowired
	private GLAccountTypeMasterService glAccountTypeMasterService;
	
	@Autowired
	private AccountStatementService accountStatementService;
	
	@Autowired
	private AccountTranMasterService accountTranMasterService;
	
	@Autowired
	private TransactionIdService transactionIdService;
	
	@Override
	public ProcessResponse saveMerchantTxnMasterData(MerchantTransactionMaster merchantTxnMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		processResponse.setCode("S0000");
		processResponse.setStatus("Success");
		try
		{
			if (merchantTxnMaster.getAccountNumber() != null && merchantTxnMaster.getAccountNumber().trim().length() > 0)
			{
				AccountCreation accountCreation = new AccountCreation();
				accountCreation.setStrAccountNumber(merchantTxnMaster.getAccountNumber().trim());

				AccountCreation accountInfoByAccountNumber = accountMasterService.getAccountDetails(accountCreation);				
				if (accountInfoByAccountNumber != null && accountInfoByAccountNumber.getStrID() != null && accountInfoByAccountNumber.getStrID().trim().length() > 0)
				{
					String strPGTransactionId = merchantTxnMaster.getPgTxnId();
					MerchantTransactionMaster merchantTransactionMaster = new MerchantTransactionMaster();
					merchantTransactionMaster.setPgTxnId(strPGTransactionId);
					
					List<MerchantTransactionMaster> findByPGTransactionId = merchantTransactionMasterDao.findByPGTransactionId(merchantTransactionMaster);
					
					if(findByPGTransactionId != null && findByPGTransactionId.size() > 0)
					{
						
						String dbTranMode = findByPGTransactionId.get(0).getTranMode();
						if (dbTranMode != null && "collected".equalsIgnoreCase(dbTranMode.trim())) 
						{
							processResponse.setCode("S0000");
							processResponse.setStatus("Success");
							processResponse.setMessage("Already Acknowledged.");
						}
						else 
						{
							String reqTranMode = merchantTxnMaster.getTranMode();
							
							MerchantTransactionMaster updateMerchantTransactionMaster = new MerchantTransactionMaster();
							updateMerchantTransactionMaster.setPgTxnId(strPGTransactionId);
							updateMerchantTransactionMaster.setTranMode(reqTranMode);
							
							int i = merchantTransactionMasterDaoImpl.updateMerchantTxnMode(updateMerchantTransactionMaster);
							if (i > 0) 
							{
								processResponse.setCode("S0000");
								processResponse.setStatus("Success");
								processResponse.setMessage("Request Acknowledge.");
							}
						}						
					}
					else
					{
						merchantTxnMaster.setTranSettlementStatus("Not Settled Yet.");
						Double transactionAmount = merchantTxnMaster.getTransactionAmount().doubleValue();
						
						Double strPreCredAmount = accountInfoByAccountNumber.getStrPreCredAmount().doubleValue();
						Double updatedPreCredCred = transactionAmount + strPreCredAmount;
						
						accountInfoByAccountNumber.setStrPreCredAmount(new BigDecimal(updatedPreCredCred));					
						accountMasterService.addPreCredAmount(accountInfoByAccountNumber);
					
						String newTransactionId = transactionIdService.getNewTransactionId();						
						merchantTxnMaster.setTxnId(newTransactionId);
						merchantTxnMaster.setCid(accountInfoByAccountNumber.getCid());
						
						Integer key = (Integer) merchantTransactionMasterDaoImpl.save(merchantTxnMaster);
						if (key > 0)
						{
							processResponse.setMessage("Merchant Transaction Created Successfully.");
						}
						else
						{
							processResponse.setMessage("Transaction Could Not Be Saved");
						}
					}	
				}
				else
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Account Number Not Found");
				}
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Please Send Account Number!");
			}				
		} 
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error!");
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}	

	@Override
	public ProcessResponse getMerchantTxmMasterDataByAccountNumber(MerchantTransactionMaster merchantTxnMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		processResponse.setCode("S0000");
		processResponse.setStatus("Success");
		
		List<MerchantTransactionMaster> merchantAllTransactionsList = merchantTransactionMasterDao.findAllByAccountNumber(merchantTxnMaster);
		if(merchantAllTransactionsList.isEmpty())
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Collected Transactions Not Found!");
		}
		else 
		{
			processResponse.setMessage("Collected Transaction List.");
			List<MerchantTxnResponse> merchantTransactionResponseList = merchantAllTransactionsList.stream().map(transaction -> createMerchantTransactionResponse(transaction)).collect(Collectors.toList());
			processResponse.setMerchantTransactionList(merchantTransactionResponseList);
		}
		return processResponse;
	}

	@Override
	public List<MerchantTransactionMaster> updateMerchantTxnSettled(MerchantTransactionMaster merchantTxnMastger)
	{
		merchantTransactionMasterDao.updateMerchantTxnData(merchantTxnMastger);
		return null;
	}	

	@Override
	public ProcessResponse verifyMerchantTransactions(MerchantTransactionMasterDTO merchantTransactionMasterDto)
	{
		ProcessResponse processResponse = new ProcessResponse();
		List<CustomerByAccountResponse> customerAccoutByResponse = new ArrayList<>();
		List<MerchantTransactionMaster> updateMerchantTransactionMasterList = new ArrayList<>();
		double trnsfrAmount = 0d;
		
		List<GLAccountTypeMaster> updatableFromGLAccountTypeMasterList = new ArrayList<GLAccountTypeMaster>();

		List<GLAccountStatement> insertionsFromGLAccountStatementList = new ArrayList<GLAccountStatement>();
				
		List<AccountCreation> updatableToAccountMasterList = new ArrayList<AccountCreation>();
		List<GLAccountTypeMaster> updatableToGLAccountTypeMasterList = new ArrayList<GLAccountTypeMaster>();
				
		List<AccountStatement> insertionsToAccountStatementList = new ArrayList<AccountStatement>();
		List<GLAccountStatement> insertionsToGLAccountStatementList = new ArrayList<GLAccountStatement>();
				
		List<AccountTranMaster> insertionsToAccountTranMasterList =  new ArrayList<AccountTranMaster>();		
		
		List<MerchantTransactionToAccount> merchantTransactionToAccounts = merchantTransactionMasterDto.getMerchantTransactionAccounts();
		String strFromGLAccountNumber = null;
		
		List<MerchantTransactionToAccount> merhcantTxnFailedList = new ArrayList<>();
		List<MerchantTransactionToAccount> merhcantTxnSuccessList = new ArrayList<>();
		try
		{
			for(MerchantTransactionToAccount merchantTransactionToAccountData : merchantTransactionToAccounts)
			{
				String strPGTransactionId = merchantTransactionToAccountData.getStrPGTransactionId();
				MerchantTransactionMaster merchantTransactionMaster = new MerchantTransactionMaster();
				merchantTransactionMaster.setPgTxnId(strPGTransactionId);
				List<MerchantTransactionMaster> findByPGTransactionId = findByPGTransactionId(merchantTransactionMaster);
				
				//checking if pgtranId exists or not
				if(findByPGTransactionId ==null || findByPGTransactionId.isEmpty())  
				{
					merchantTransactionToAccountData.setMessage("PG TransactionId not Found");
					merhcantTxnFailedList.add(merchantTransactionToAccountData);
				}
				else
				{
					//checking date
					Date pgTranDate = findByPGTransactionId.get(0).getTranDate();
					Date verifyTranDate = merchantTransactionToAccountData.getStrTranDate();
					
					if(pgTranDate == null || verifyTranDate == null)
					{
						merchantTransactionToAccountData.setMessage("Stored or verify Date is Null");
						merhcantTxnFailedList.add(merchantTransactionToAccountData);
					}
					else
					{
						//not working properly after a day
						if(!verifyTranDate.after(pgTranDate))  
						{
							merchantTransactionToAccountData.setMessage("Please Send Proper Date to Settle Amount");
							merhcantTxnFailedList.add(merchantTransactionToAccountData);
						}
						else
						{
							String pgTranIdAccountNumber = findByPGTransactionId.get(0).getAccountNumber();
							String strToAccountNumber = merchantTransactionToAccountData.getStrToAccountNumber();
							if(!pgTranIdAccountNumber.equals(strToAccountNumber))
							{
								merchantTransactionToAccountData.setMessage("Account No Mistmatch for TransactionId");
								merhcantTxnFailedList.add(merchantTransactionToAccountData);
							}
							else
							{
								Double transactionAmount = findByPGTransactionId.get(0).getTransactionAmount().doubleValue();
								String strTransactionAmount = merchantTransactionToAccountData.getStrTransactionAmount();
								Double strTransactionAmountDouble = Double.parseDouble(strTransactionAmount);
								
								if(!transactionAmount.equals(strTransactionAmountDouble))
								{
									merchantTransactionToAccountData.setMessage("Amount Mistmatch for TransactionId");
									merhcantTxnFailedList.add(merchantTransactionToAccountData);
								}
								else
								{
									merhcantTxnSuccessList.add(merchantTransactionToAccountData);
									List<CustomerByAccountResponse> allDataRelatedToTransaction = merchantTransactionMasterDao.getAllDataRelatedToTransaction(strPGTransactionId);
									if(allDataRelatedToTransaction !=null && allDataRelatedToTransaction.size()>0)
									{
										CustomerByAccountResponse customerByAccountResponse = allDataRelatedToTransaction.get(0);
										customerAccoutByResponse.add(customerByAccountResponse);
									}
								}
							 }
						   }
						}	
					}
				}
			
				if(!customerAccoutByResponse.isEmpty())
				{
					//processing The Data for Transaction
					for(CustomerByAccountResponse customerAccountResp : customerAccoutByResponse)
					{
						String fromGLClosingBal = customerAccountResp.getGlAccountBalance();					
						String pgTxnId = customerAccountResp.getPgTxnId();
						
						amsLogger.writeInfoLog("approvveMerchantTransferEntries customerAccountResp::["+customerAccountResp+"]");
						
						String tranId = transactionIdCreationConfigDao.getTransactionId();
						customerAccountResp.setTxnId(tranId);
						
						String custTrnsfrAmount = customerAccountResp.getTransferAmount();
						amsLogger.writeInfoLog("approveGTMBulkTransferEntries transfer Amount::["+custTrnsfrAmount+"]");
						
						//From A/C Start					
						fromGLClosingBal = Utils.getReduceAmount(fromGLClosingBal, custTrnsfrAmount);
						
						GLAccountTypeMaster fromGLAccountTypeMaster = new GLAccountTypeMaster();
						
						fromGLAccountTypeMaster.setStrAccountNumber(strFromGLAccountNumber);
						fromGLAccountTypeMaster.setStrClosingBalance(Utils.stringToBigDecimal(fromGLClosingBal));
						
						updatableFromGLAccountTypeMasterList.add(fromGLAccountTypeMaster); //<---------FROM A/C 2 List----------------->					
	
						String toAccountNumber = customerAccountResp.getStrAccountNumber();					
						AccountCreation toAccountCreation = getToAccountCreationData(customerAccountResp);
						
						//-------Account Tran Master Entry Start
						customerAccountResp.setStrFromAccountTran(strFromGLAccountNumber);
						customerAccountResp.setStrToAccountTran(toAccountNumber);
						customerAccountResp.setResponseCode("00");
						AccountTranMaster accountTranMaster = getAccountTranMasterEntry(customerAccountResp);
						insertionsToAccountTranMasterList.add(accountTranMaster);//<---------2 List----------------->
						//-------Account Tran Master Entry End
						
						//------Linked GL Account-------Start						
						GLAccountTypeMaster glAccountTypeMaster = getToLinkedGLaccouAccountTypeMaster(customerAccountResp, updatableToGLAccountTypeMasterList); 
						//------Linked GL Account-------End
						
						//-------Account Statement Entry Start
						customerAccountResp.setStrAvailableBalance(toAccountCreation.getStrClosingBalance().toPlainString());
						AccountStatement accountStatement = getCreditAccountStatementEntry(customerAccountResp);
						insertionsToAccountStatementList.add(accountStatement);//<---------4 List----------------->
						//-------Account Statement Entry End
						
						//----- GLAccount Statement Start
						customerAccountResp.setGlAccountAvailableBalance(glAccountTypeMaster.getStrClosingBalance().toPlainString());
						GLAccountStatement glAccountStatement = getCreditGLAccountStatement(customerAccountResp);
						insertionsToGLAccountStatementList.add(glAccountStatement);//<---------5 List----------------->
						//----- GLAccount Statement End
	
						//-- Final Merchant Transaction Updatable List Start
						MerchantTransactionMaster merchantTransactionMaster = new MerchantTransactionMaster();
						merchantTransactionMaster.setPgTxnId(pgTxnId);
						merchantTransactionMaster.setTxnId(tranId);
						merchantTransactionMaster.setTranSettlementDate(new Date());
						merchantTransactionMaster.setTranSettlementStatus("settled");
	
						amsLogger.writeInfoLog("MerchantTransactionMaster Entries updatableMerchantTxn::["+merchantTransactionMaster+"]");
						updateMerchantTransactionMasterList.add(merchantTransactionMaster);//<---------6 List----------------->
						//-- Final Bulk Transfer Updatable List Start
						
						trnsfrAmount = trnsfrAmount + Double.parseDouble(customerAccountResp.getTransferAmount());
				}
					
				amsLogger.writeInfoLog(">>>MerchantTransactionMaster transfer Amount::["+trnsfrAmount+"]");
				String.valueOf(trnsfrAmount);
				
				//amsLogger.writeInfoLog(">>>MerchantTransactionMaster fromCustomerAccountInfo::["+fromGLAccountInfo+"]");		
				//From A/C  Entry Start					
				updateFromGLAccountListData(processResponse, updatableFromGLAccountTypeMasterList);	
				
				insertFromGLAccountStatementWithGL(processResponse, insertionsFromGLAccountStatementList);
				//From A/C  Entry End
				
				
				//To A/C Entries Start
				updateToAccountListData(processResponse, updatableToAccountMasterList, updatableToGLAccountTypeMasterList);					
				
				insertToAccountStatementWithGL(processResponse, insertionsToAccountStatementList, insertionsToGLAccountStatementList);					
				//To A/C Entries End
				
				//Tran Master Entry Start
				insertAccountTranMasterEntries(processResponse, insertionsToAccountTranMasterList);
				//Tran Master Entry End				
				
				//Merchant Transfer Entry Start
				updateCollectedMerchantTransactionListData(processResponse, updateMerchantTransactionMasterList);
					
				processResponse.setMessage("Merchant Transfer Data");
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setMerchantTransactionToAccount(merhcantTxnFailedList);				
			}				
		}
		catch(Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}		
		merchantTransactionMasterDto.setMerchantTransactionAccounts(merchantTransactionToAccounts);		
		return processResponse;
	}
	
	@Override
	public ProcessResponse CreateMerchantTransactionCollectedPaginationResponse(MerchantTransactionMaster merchantTxnMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		ProcessResponse validatedPaginationRequestData = validateThePaginationRequestData(merchantTxnMaster);
		
		if(validatedPaginationRequestData.getStatus().equals("E0000"))
		{
			processResponse.setMessage(validatedPaginationRequestData.getMessage());
			processResponse.setCode(validatedPaginationRequestData.getCode());
			processResponse.setStatus(validatedPaginationRequestData.getStatus());
		}
		else
		{
			List<MerchantTransactionMaster> merchantsAllTransactionList = merchantTransactionMasterDao.findAllCollectedTransactionsByAccountNumber(merchantTxnMaster, validatedPaginationRequestData.getOffset());
			if (merchantsAllTransactionList !=null && merchantsAllTransactionList.size() > 0) 
			{
				String transactionCount = merchantsAllTransactionList.get(0).getTotalCount();
				String totalCollectedAmount = merchantsAllTransactionList.get(0).getTotalCollectedAmount();
				
				List<MerchantTxnCollectedResponse> merchantTransactionResponseList = merchantsAllTransactionList.stream().map(this::createMerchantTransactionCollectedResponse).collect(Collectors.toList());
				
				processResponse.setMessage("Collected Transaction List.");
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setTransactionCount(transactionCount);
				processResponse.setTotalCollectedAmount(totalCollectedAmount);
				processResponse.setMerchantTransactionCollectedList(merchantTransactionResponseList);
			}
			else
			{
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
			}
		}
		return processResponse;
	}
	
	@Override
	public ProcessResponse CreateMerchantTransactionSettledPaginationResponse(MerchantTransactionMaster merchantTxnMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		ProcessResponse validatedPaginationRequestData = validateThePaginationRequestData(merchantTxnMaster);
		
		if(validatedPaginationRequestData.getStatus().equals("E0000"))
		{
			processResponse.setMessage(validatedPaginationRequestData.getMessage());
			processResponse.setCode(validatedPaginationRequestData.getCode());
			processResponse.setStatus(validatedPaginationRequestData.getStatus());
			
		}
		else
		{
			List<MerchantTransactionMaster> merchantsAllTransactionList = merchantTransactionMasterDao.findAllSettledTransactionsByAccountNumber(merchantTxnMaster, validatedPaginationRequestData.getOffset());
			if (merchantsAllTransactionList.isEmpty()) {
				
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				
			}
			else
			{
				String transactionCount = merchantsAllTransactionList.get(0).getTotalCount();
				String totalCollectedAmount = merchantsAllTransactionList.get(0).getTotalCollectedAmount();
				
				List<MerchantTxnSettledResponse> merchantTransactionResponseList = merchantsAllTransactionList.stream().map(this::createMerchantTransactionSettledResponse).collect(Collectors.toList());
				
				processResponse.setMessage("Collected Transaction List.");
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setTransactionCount(transactionCount);
				processResponse.setTotalCollectedAmount(totalCollectedAmount);
				processResponse.setMerchantTransactionSettledList(merchantTransactionResponseList);
			}
		}
		return processResponse;
	}
	
	private ProcessResponse updateCollectedMerchantTransactionListData(ProcessResponse processResponse, List<MerchantTransactionMaster> updateMerchantTransactionMasterList)
	{
		try 
		{
			if (updateMerchantTransactionMasterList!=null && updateMerchantTransactionMasterList.size() > 0) 
			{
				merchantTransactionMasterDaoImpl.batchUpdateEntryOfMerchantTransactionsListData(updateMerchantTransactionMasterList);
			}
		}
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setMessage(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
		
	}
	
	public List<MerchantTransactionMaster> findByPGTransactionId(MerchantTransactionMaster merchantTransactionMaster)
	{
		return merchantTransactionMasterDao.findByPGTransactionId(merchantTransactionMaster);
	}
	
	public boolean isPGTransactionExists(String pgTransactionId)
	{
		return merchantTransactionMasterDao.isPGTransactionExists(pgTransactionId);
	}
	
	private AccountCreation getToAccountCreationData(CustomerByAccountResponse customerByAccountResponses) 
	{
		AccountCreation toAccountCreation = null;
		try 
		{
			toAccountCreation = new AccountCreation();
			toAccountCreation.setStrAccountNumber(customerByAccountResponses.getStrAccountNumber());
			toAccountCreation.setStrAccountType(customerByAccountResponses.getStrAccountType());
			
			String updatableClosingBal = Utils.getIncreaseAmount(customerByAccountResponses.getStrClosingBalance(), customerByAccountResponses.getTransferAmount());
			toAccountCreation.setStrClosingBalance(Utils.stringToBigDecimal(updatableClosingBal));
			
			String updatablePreCredAmount = Utils.getReduceAmount(customerByAccountResponses.getStrPreCredAmount(), customerByAccountResponses.getTransferAmount());
			toAccountCreation.setStrPreCredAmount(Utils.stringToBigDecimal(updatablePreCredAmount));
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return toAccountCreation;
	}
	
	private AccountTranMaster getAccountTranMasterEntry(CustomerByAccountResponse customerByAccountResponses) 
	{
		AccountTranMaster accountTranMaster = new AccountTranMaster();
		try 
		{
			accountTranMaster.setStrTxn_id(customerByAccountResponses.getTxnId());
			
			accountTranMaster.setStrFrom_account_number(customerByAccountResponses.getStrFromAccountTran());
			accountTranMaster.setStrTo_account_number(customerByAccountResponses.getStrToAccountTran());
			
			Double txnAmountInDouble = Double.parseDouble(customerByAccountResponses.getTransferAmount());
			
			accountTranMaster.setStrTransaction_amount(new BigDecimal(txnAmountInDouble));
			accountTranMaster.setSwitchTxDate(new Date());
			
			accountTranMaster.setStrParticipantId("6");
			
			accountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());			
			accountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
			
			accountTranMaster.setStrTran_type("TRF");
			accountTranMaster.setStrResponseCode(customerByAccountResponses.getResponseCode());
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountTranMaster;
	}
	
	private GLAccountTypeMaster getToLinkedGLaccouAccountTypeMaster(CustomerByAccountResponse customerByAccountResponses, List<GLAccountTypeMaster> updatableToGLAccountTypeMasterList) 
	{
		GLAccountTypeMaster resGLAccountTypeMaster = null;
		try 
		{
			String glAccountNumber = customerByAccountResponses.getGlAccountNo().trim();
			
			boolean isDataExist = false;
			if (updatableToGLAccountTypeMasterList!=null && updatableToGLAccountTypeMasterList.size()>0) 
			{
				for (GLAccountTypeMaster glaccMaster : updatableToGLAccountTypeMasterList) 
				{
					String existingAcNo = glaccMaster.getStrAccountNumber().trim();
					if (glAccountNumber.equalsIgnoreCase(existingAcNo))
					{
						resGLAccountTypeMaster = glaccMaster;
						String updatableGLclosingBal = Utils.getIncreaseAmount(glaccMaster.getStrClosingBalance().toPlainString(), customerByAccountResponses.getTransferAmount());
						glaccMaster.setStrClosingBalance(Utils.stringToBigDecimal(updatableGLclosingBal));
						isDataExist = true;
						break;
					}
				}
			}
			if (!isDataExist) 
			{
				GLAccountTypeMaster glAccountTypeMaster = new GLAccountTypeMaster();
				
				glAccountTypeMaster.setStrAccountNumber(glAccountNumber);
				glAccountTypeMaster.setStrGLAccountType(customerByAccountResponses.getGlAccountType().trim());
				
				String updatableGLclosingBal = Utils.getIncreaseAmount(customerByAccountResponses.getGlAccountBalance(), customerByAccountResponses.getTransferAmount());
				glAccountTypeMaster.setStrClosingBalance(Utils.stringToBigDecimal(updatableGLclosingBal));
				
				resGLAccountTypeMaster = glAccountTypeMaster;
				if (updatableToGLAccountTypeMasterList!=null) 
				{
					updatableToGLAccountTypeMasterList.add(glAccountTypeMaster);
				}
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return resGLAccountTypeMaster;
	}
	
	private ProcessResponse updateFromGLAccountListData(ProcessResponse processResponse,List<GLAccountTypeMaster> updatableFromGLAccountTypeMasterList) 
	{
		try 
		{
			if (updatableFromGLAccountTypeMasterList!=null && updatableFromGLAccountTypeMasterList.size() > 0) 
			{
				glAccountTypeMasterService.updatesBatchEntryOfLinkedGLAccount(updatableFromGLAccountTypeMasterList);
			}
		}
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setMessage(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}
	
	private AccountStatement getCreditAccountStatementEntry(CustomerByAccountResponse customerByAccountResponses) 
	{
		AccountStatement accountStatement = new AccountStatement();
		try 
		{
			amsLogger.writeInfoLog("Inside getCreditAccountStatementEntry customerByAccountResponses["+customerByAccountResponses+"]");
			
			String txnAmount = customerByAccountResponses.getTransferAmount();
			amsLogger.writeInfoLog("Inside getCreditAccountStatementEntry txnAmount["+txnAmount+"]"); 
			
			accountStatement.setStrParticipantId("6");
			accountStatement.setStrAccountNumber(customerByAccountResponses.getStrAccountNumber());			
			accountStatement.setStrAccountType(customerByAccountResponses.getStrAccountType());
			
			accountStatement.setStrClosingBalance(Utils.stringToBigDecimal(customerByAccountResponses.getStrAvailableBalance()));			
			
			accountStatement.setStrTransactionAmount(Utils.stringToBigDecimal(txnAmount));		
			accountStatement.setStrTransactionID(customerByAccountResponses.getTxnId());
			
			if (customerByAccountResponses.getTxnType()!=null && customerByAccountResponses.getTxnType().trim().length()>0) 
			{
				accountStatement.setStrTransactionType(customerByAccountResponses.getTxnType().trim());		
			}
			else
			{
				accountStatement.setStrTransactionType("DPT");
			}
			if (customerByAccountResponses.getTxnNarration()!=null && customerByAccountResponses.getTxnNarration().trim().length() > 0)
			{
				accountStatement.setStrNaration(customerByAccountResponses.getTxnNarration().trim());
			}
			else
			{
				accountStatement.setStrNaration("Amount Credited Successfully.");
			}		
			accountStatement.setStrTransactionMode(TransactionType.MODE.get(accountStatement.getStrTransactionType()));
			accountStatement.setStrIsGLType("N");
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountStatement;
	}
	
	private GLAccountStatement getCreditGLAccountStatement(CustomerByAccountResponse customerByAccountResponses) 
	{
		GLAccountStatement gLAccountStatement = new GLAccountStatement();
		try 
		{
			gLAccountStatement.setStrGLAccountType(customerByAccountResponses.getGlAccountType());
			gLAccountStatement.setStrRef(customerByAccountResponses.getGlAccountDescr());		
			
			gLAccountStatement.setStrAccountNumber(customerByAccountResponses.getGlAccountNo());		
			gLAccountStatement.setStrTxnId(customerByAccountResponses.getTxnId());		
			gLAccountStatement.setTransactionDate(Utils.getCurrentDate());
			
			gLAccountStatement.setStrTranType("DPT");		
			gLAccountStatement.setStrTranMode(TransactionType.MODE.get("DPT"));	
			
			Double txnAmountInDouble = Double.parseDouble(customerByAccountResponses.getTransferAmount());
			
			gLAccountStatement.setStrAmount(new BigDecimal(txnAmountInDouble));
			gLAccountStatement.setStrClosingBalance(Utils.stringToBigDecimal(customerByAccountResponses.getGlAccountAvailableBalance()));
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return gLAccountStatement;
	}
	
	
	private ProcessResponse insertFromGLAccountStatementWithGL(ProcessResponse processResponse,List<GLAccountStatement> insertionsFromGLAccountStatementList)
	{	
		try 
		{
			if (insertionsFromGLAccountStatementList !=null && insertionsFromGLAccountStatementList.size() > 0) 
			{
				glAccountStatementService.batchEntryOfGLAccountStatement(insertionsFromGLAccountStatementList);
			}
		}
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setMessage(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}
	
	private ProcessResponse updateToAccountListData(ProcessResponse processResponse, List<AccountCreation> updatableToAccountMasterList, List<GLAccountTypeMaster> updatableToGLAccountTypeMasterList)
	{
		try 
		{
			if (updatableToAccountMasterList!=null && updatableToAccountMasterList.size() > 0) 
			{
				accountMasterService.updatesBatchEntryOfToAccount(updatableToAccountMasterList);
			}
			if (updatableToGLAccountTypeMasterList!=null && updatableToGLAccountTypeMasterList.size() > 0) 
			{
				glAccountTypeMasterService.updatesBatchEntryOfLinkedGLAccount(updatableToGLAccountTypeMasterList);
			}
		}
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setMessage(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}
	
	ProcessResponse insertToAccountStatementWithGL(ProcessResponse processResponse, List<AccountStatement> insertionsToAccountStatementList, List<GLAccountStatement> insertionsToGLAccountStatementList)
	{
		try 
		{
			if (insertionsToAccountStatementList!=null && insertionsToAccountStatementList.size() > 0) 
			{
				accountStatementService.batchEntryOfAccountStatementMaster(insertionsToAccountStatementList);
			}
			if (insertionsToGLAccountStatementList!=null && insertionsToGLAccountStatementList.size() > 0) 
			{
				glAccountStatementService.batchEntryOfGLAccountStatement(insertionsToGLAccountStatementList);
			}
		}
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setMessage(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}	
		return processResponse;
	}
	
	
	ProcessResponse insertAccountTranMasterEntries(ProcessResponse processResponse, List<AccountTranMaster> insertionsToAccountTranMasterList)
	{
		try 
		{
			if (insertionsToAccountTranMasterList!=null && insertionsToAccountTranMasterList.size() > 0) 
			{
				accountTranMasterService.batchEntryOfAccountTranMaster(insertionsToAccountTranMasterList);
			}
		}
		catch (Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setMessage(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}

	
	//Transaction is From Accounts [GL To Account]
	@Override
	public ProcessResponse verifyMerchantTransactionsNew(MerchantTransactionMasterDTO merchantTransactionMasterDto) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		
		//For Single Customer Data
		List<CustomerByAccountResponse> customerAccoutByResponse = new ArrayList<>();
		
		new ArrayList<>();
		
		new ArrayList<>();
		
		new ArrayList<GLAccountTypeMaster>();

		new ArrayList<GLAccountStatement>();
				
		//Update To Account Master Closing Balance 
		List<AccountCreation> updatableToAccountMasterList = new ArrayList<AccountCreation>();
		
		new ArrayList<AccountCreation>();
		
		new ArrayList<GLAccountTypeMaster>();
			
		new ArrayList<AccountStatement>();
		
		new ArrayList<GLAccountStatement>();
			
		new ArrayList<AccountTranMaster>();		
		
		
		List<MerchantTransactionToAccount> merhcantTxnFailedList = new ArrayList<>();
		List<MerchantTransactionToAccount> merhcantTxnSuccessList = new ArrayList<>();
		//List<MerchantTransactionToAccount> merchantTransactionResponseList = new ArrayList<>();
		
		
		//############## Processing of the Request #######################
		//List<MerchantTransactionToAccount> merchantTransactionToAccounts = merchantTransactionMasterDto.getMerchantTransactionAccounts();
		List<MerchantTransactionToAccount> merchantTransactionToAccounts = null;
		String glAccountBalance = null;
		//GLAccountNoWont be received from the Request
		//String strFromGLAccountNumber = merchantTransactionMasterDto.getStrFromGLAccountNumber();
		String strFromGLAccountNumber  = "999200000004"; //hardcoded GLAccountNumber
		
		try
		{
			for(MerchantTransactionToAccount merchantTransactionToAccountData : merchantTransactionToAccounts)
			{
				String strPGTransactionId = merchantTransactionToAccountData.getStrPGTransactionId();
				MerchantTransactionMaster merchantTransactionMaster = new MerchantTransactionMaster();
				merchantTransactionMaster.setPgTxnId(strPGTransactionId);
				List<MerchantTransactionMaster> findByPGTransactionId = findByPGTransactionId(merchantTransactionMaster);
				
				//checking if pgtranId exists or not
				if(findByPGTransactionId ==null || findByPGTransactionId.isEmpty())  
				{
					merchantTransactionToAccountData.setMessage("PG TransactionId not Found");
					merchantTransactionToAccountData.setStatus("Failed");
					merhcantTxnFailedList.add(merchantTransactionToAccountData);
				}
				else
				{
					
					Date pgTranDate = findByPGTransactionId.get(0).getTranDate();
					Date verifyTranDate = merchantTransactionToAccountData.getStrTranDate();
					
					//tran date should be equal
					if(pgTranDate.equals(verifyTranDate))
					{
						merchantTransactionToAccountData.setMessage("Stored and verify Date Mismatch");
						merchantTransactionToAccountData.setStatus("Failed");
						merhcantTxnFailedList.add(merchantTransactionToAccountData);
					}
					else
					{
						
						String pgTranIdAccountNumber = findByPGTransactionId.get(0).getAccountNumber();
						String strToAccountNumber = merchantTransactionToAccountData.getStrToAccountNumber();
						
						//account equality check
						if(!pgTranIdAccountNumber.equals(strToAccountNumber))
							{
								merchantTransactionToAccountData.setMessage("Account No Mistmatch for TransactionId");
								merchantTransactionToAccountData.setStatus("Failed");
								merhcantTxnFailedList.add(merchantTransactionToAccountData);
							}
							else
							{
								Double transactionAmount = findByPGTransactionId.get(0).getTransactionAmount().doubleValue();
								String strTransactionAmount = merchantTransactionToAccountData.getStrTransactionAmount();
								Double strTransactionAmountDouble = Double.parseDouble(strTransactionAmount);
								
								//amount equality check
								if(!transactionAmount.equals(strTransactionAmountDouble))
								{
									merchantTransactionToAccountData.setMessage("Amount Mistmatch for TransactionId");
									merchantTransactionToAccountData.setStatus("Failed");
									merhcantTxnFailedList.add(merchantTransactionToAccountData);
								}
								else
								{
									//move them to success list
									merhcantTxnSuccessList.add(merchantTransactionToAccountData);
									List<CustomerByAccountResponse> allDataRelatedToTransaction = merchantTransactionMasterDao.getAllDataRelatedToTransaction(strPGTransactionId);
									if(allDataRelatedToTransaction !=null && !allDataRelatedToTransaction.isEmpty())
									{
										merhcantTxnFailedList.add(merchantTransactionToAccountData);
										merchantTransactionToAccountData.setStatus("Success");
										merchantTransactionToAccountData.setMessage("Success");
										CustomerByAccountResponse customerByAccountResponse = allDataRelatedToTransaction.get(0);
										customerAccoutByResponse.add(customerByAccountResponse);
									}
								}
							}
						}
					}	
				}
			
			
			//success list process
			if(!customerAccoutByResponse.isEmpty())
			{
				
				GLAccountTypeMaster fromGlAccountTypeMaster = new GLAccountTypeMaster();
				fromGlAccountTypeMaster.setStrAccountNumber(strFromGLAccountNumber);
				
				CustomerByAccountResponse fromGLAccountInfo = accountMasterService.getGLAccountInfoByAccountNo(fromGlAccountTypeMaster);
				String fromGLClosingBal = fromGLAccountInfo.getGlAccountBalance();
				glAccountBalance = fromGLAccountInfo.getGlAccountBalance();
				if(glAccountBalance == null)
				{
					processResponse.setMessage("GL account Not Found");
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
				}
				else
				{
				//processing all The Fetched Data for Transaction
				for(CustomerByAccountResponse customerAccountResp : customerAccoutByResponse)
				{
					String custTransferAmount = customerAccountResp.getTransferAmount();
					amsLogger.writeInfoLog("approveMerchantBulkTransferEntries transfer Amount::["+custTransferAmount+"]");
					
					fromGLClosingBal = Utils.getReduceAmount(fromGLClosingBal, custTransferAmount);
					//add gl From list 					
					
					String toAccountNumber = customerAccountResp.getStrAccountNumber();
					AccountCreation toAccountCreation = getToAccountCreationData(customerAccountResp);
					
					for(int i = 0; i < updatableToAccountMasterList.size(); i++)
					{
						if(updatableToAccountMasterList.get(i).getStrAccountNumber().equals(toAccountNumber))
						{
							String strClosingBalance = Utils.bigDecimalToString(updatableToAccountMasterList.get(i).getStrClosingBalance());
							Double updatedBalance = Double.valueOf(strClosingBalance) - Double.valueOf(strClosingBalance);
							toAccountCreation.setStrClosingBalance(new BigDecimal(updatedBalance));
							updatableToAccountMasterList.set(i, toAccountCreation);
							break;
						}
					}
					updatableToAccountMasterList.add(toAccountCreation);					
				}
			  }
			}
			else
			{
				processResponse.setMessage("Merchant Transfer Failed Data");
				processResponse.setCode("Failed");
				processResponse.setStatus("Failed");
				processResponse.setMerchantTransactionToAccount(merhcantTxnFailedList);
			}
		}
		catch(Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			processResponse.setStatus("Failed");
			processResponse.setMessage(e.getLocalizedMessage());
		}
		return processResponse;		
	}
	
	public MerchantTxnResponse createMerchantTransactionResponse(MerchantTransactionMaster merchantTransactionMaster)
	{
		String accountNumber = merchantTransactionMaster.getAccountNumber();
		String authCode = merchantTransactionMaster.getAuthCode();
		String cid = merchantTransactionMaster.getCid();
		String entityInfo = merchantTransactionMaster.getEntityInfo();
		String entityNumber = merchantTransactionMaster.getEntityNumber();
		String mid = merchantTransactionMaster.getMid();
		String pgTxnId = merchantTransactionMaster.getPgTxnId();
		String responseCode = merchantTransactionMaster.getResponseCode();
		Double transactionAmount = merchantTransactionMaster.getTransactionAmount().doubleValue();
		Date tranDate = merchantTransactionMaster.getTranDate();
		String tranMode = merchantTransactionMaster.getTranMode();
		String txnId = merchantTransactionMaster.getTxnId();
		String tranType = merchantTransactionMaster.getTranType();
		
		MerchantTxnResponse merchantTxnResponse = new MerchantTxnResponse();
		merchantTxnResponse.setAccountNumber(accountNumber);
		merchantTxnResponse.setAuthCode(authCode);
		merchantTxnResponse.setCid(cid);
		merchantTxnResponse.setEntityInfo(entityInfo);
		merchantTxnResponse.setEntityNumber(entityNumber);
		merchantTxnResponse.setMid(mid);
		merchantTxnResponse.setPgTranId(pgTxnId);
		merchantTxnResponse.setResponseCode(responseCode);
		merchantTxnResponse.setTranAmount(transactionAmount);
		merchantTxnResponse.setTranDate(tranDate);
		merchantTxnResponse.setTranMode(tranMode);
		merchantTxnResponse.setTransactionId(txnId);
		merchantTxnResponse.setTranType(tranType);
		return merchantTxnResponse;
	}
	
	public ProcessResponse validateThePaginationRequestData(MerchantTransactionMaster merchantTxnMaster)
	{
		ProcessResponse processResponse = new ProcessResponse();
		if(merchantTxnMaster.getFromDate() == null || merchantTxnMaster.getToDate()==null)
		{
			processResponse.setStatus("Failed");
			processResponse.setCode("E0000");
			processResponse.setMessage("From Date and To Date not Provided");
		}
		else
		{
			if(merchantTxnMaster.getAccountNumber() == null)
			{
				processResponse.setStatus("Failed");
				processResponse.setCode("E0000");
				processResponse.setMessage("Account Number Not Found in Request");
			}
			
			else
			{
				AccountCreation accountCreation = new AccountCreation();
				accountCreation.setStrAccountNumber(merchantTxnMaster.getAccountNumber());
				AccountCreation accountInfoByAccountNumber = accountMasterService.getAccountDetails(accountCreation);
				if(accountInfoByAccountNumber == null)
				{
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
					processResponse.setMessage("Account Number Not Found");
				}
				else
				{
					int offset = 0;
					if (merchantTxnMaster.getPageSize()!= null && merchantTxnMaster.getPageSize().trim().length() > 0) 
					{
						if (merchantTxnMaster.getPageNumber() != null && merchantTxnMaster.getPageNumber().trim().length() > 0)
						{
							offset = Utils.getOffsetValue(merchantTxnMaster.getPageSize(), merchantTxnMaster.getPageNumber());
						}
					}
					processResponse.setStatus("Success");
					processResponse.setCode("S0000");
					processResponse.setMessage("Successfull");
					processResponse.setOffset(String.valueOf(offset));
					
				}
			}
		}

		return processResponse;
	}
	
	public MerchantTxnCollectedResponse createMerchantTransactionCollectedResponse(MerchantTransactionMaster merchantTransactionMaster)
	{
		String transactionId = merchantTransactionMaster.getTxnId();
		String transactionStatus = merchantTransactionMaster.getTranSettlementStatus();
		String transactionMode = merchantTransactionMaster.getTranMode();
		String pgTxnId = merchantTransactionMaster.getPgTxnId();
		Double amount = merchantTransactionMaster.getTransactionAmount().doubleValue();
		Double mscAmount = merchantTransactionMaster.getMscAmount().doubleValue();
		String transactionType = merchantTransactionMaster.getTranType();
		Date transactionDate = merchantTransactionMaster.getTranDate();
		String entityInfo = merchantTransactionMaster.getEntityInfo();
		String entityNumber = merchantTransactionMaster.getEntityNumber();
		String cid = merchantTransactionMaster.getCid();
		String accountNumber = merchantTransactionMaster.getAccountNumber();
		String associateAccountNumber = merchantTransactionMaster.getAssociateAccountNumber();
		
		
		MerchantTxnCollectedResponse merchantTxnResponse = new MerchantTxnCollectedResponse();
		merchantTxnResponse.setTransactionId(transactionId);
		merchantTxnResponse.setTransactionStatus(transactionStatus);
		merchantTxnResponse.setTransactionMode(transactionMode);
		merchantTxnResponse.setPgTxnId(pgTxnId);
		merchantTxnResponse.setAmount(amount);
		merchantTxnResponse.setMscAmount(mscAmount);
		merchantTxnResponse.setTransactionType(transactionType);
		merchantTxnResponse.setTransactionDate(Utils.simpleDateTimeFormat.format(transactionDate));		
		
		merchantTxnResponse.setEntityInfo(entityInfo);
		merchantTxnResponse.setEntityNumber(entityNumber);
		merchantTxnResponse.setCid(cid);
		merchantTxnResponse.setAccountNumber(accountNumber);
		merchantTxnResponse.setAssociateAccountNumber(associateAccountNumber);
		return merchantTxnResponse;
	}
	public MerchantTxnSettledResponse createMerchantTransactionSettledResponse(MerchantTransactionMaster merchantTransactionMaster) 
	{
		String transactionId = merchantTransactionMaster.getTxnId();
		String transactionStatus = merchantTransactionMaster.getTranSettlementStatus();
		String pgTxnId = merchantTransactionMaster.getPgTxnId();
		Double amount = merchantTransactionMaster.getTransactionAmount().doubleValue();
		String transactionType = merchantTransactionMaster.getTranType();
		String entityInfo = merchantTransactionMaster.getEntityInfo();
		String entityNumber = merchantTransactionMaster.getEntityNumber();
		String cid = merchantTransactionMaster.getCid();
		Date tranSettlementDate = merchantTransactionMaster.getTranSettlementDate();
		String accountNumber = merchantTransactionMaster.getAccountNumber();
		String associateAccountNumber = merchantTransactionMaster.getAssociateAccountNumber();

		MerchantTxnSettledResponse merchantTxnResponse = new MerchantTxnSettledResponse();
		merchantTxnResponse.setTransactionId(transactionId);
		merchantTxnResponse.setTransactionStatus(transactionStatus);
		merchantTxnResponse.setPgTxnId(pgTxnId);
		merchantTxnResponse.setSettledAmount(amount);
		merchantTxnResponse.setSettledDate(Utils.simpleDateTimeFormat.format(tranSettlementDate));
		merchantTxnResponse.setTransactionType(transactionType);
		merchantTxnResponse.setEntityInfo(entityInfo);
		merchantTxnResponse.setEntityNumber(entityNumber);
		merchantTxnResponse.setCid(cid);
		merchantTxnResponse.setAcccountNumber(accountNumber);
		merchantTxnResponse.setAssociateAccountNumber(associateAccountNumber);
		return merchantTxnResponse;
	}

	@Override
	public ProcessResponse processMerchantTransactionBulkData(List<MerchantTxnPGReqRes> merchantTxnPGReqResList) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
			List<MerchantTxnPGResponse> merchantTxnPGResponse = new ArrayList<>();
			boolean responseStatus = false;
			
			GLAccountTypeMaster fromGLAccountTypeMaster = new GLAccountTypeMaster();
			fromGLAccountTypeMaster.setStrAccountNumber("999920000002");    //hard-coded the GL Account Number
			fromGLAccountTypeMaster.setStrGLAccountType("FEE");
			
			//This whole thing will go inside for loop[Even from GL Account Number]
			//data of all the valid Transaction Id's	
			for (MerchantTxnPGReqRes merchantTxnPGReqRes : merchantTxnPGReqResList)
			{
				List<GLAccountTypeMaster> dataOfGLAccount = glAccountTypeMasterService.getDataOfGLAccount(fromGLAccountTypeMaster);
	    	
		    	if(dataOfGLAccount == null || dataOfGLAccount.isEmpty())
		    	{
		    		processResponse.setStatus("Failed");
		    		processResponse.setCode("E0000");
		    		processResponse.setMessage("GL Account Not Found For Merchant Transaction");
		    		return processResponse;
		    	}
		    	else
		    	{
				
					MerchantTxnPGReqRes verifiedMerchantTxn = verifyMerchantTxnBulkData(merchantTxnPGReqRes);
					if(verifiedMerchantTxn.getStatus().equals("Failed"))
					{
						String status = verifiedMerchantTxn.getStatus();
						String strPGTransactionId = verifiedMerchantTxn.getStrPGTransactionId();
						MerchantTxnPGResponse merchantTxnPGResponseData = new MerchantTxnPGResponse();
						merchantTxnPGResponseData.setStatus(status);
						merchantTxnPGResponseData.setPgTransactionId(strPGTransactionId);
						merchantTxnPGResponseData.setMessage(verifiedMerchantTxn.getMessage());
						merchantTxnPGResponse.add(merchantTxnPGResponseData);
					}
					else
					{
						String strPGTransactionId = verifiedMerchantTxn.getStrPGTransactionId();
						List<CustomerByAccountResponse> allDataRelatedToMerchantTransaction = merchantTransactionMasterDao.getAllDataRelatedToTransaction(strPGTransactionId);
						if(allDataRelatedToMerchantTransaction == null || allDataRelatedToMerchantTransaction.isEmpty())
						{
							MerchantTxnPGResponse merchantTxnPGResponseData = new MerchantTxnPGResponse();
							merchantTxnPGResponseData.setStatus("Failed");
							merchantTxnPGResponseData.setMessage("Data not Found for Pg tran Id");
							merchantTxnPGResponseData.setPgTransactionId(strPGTransactionId);
							merchantTxnPGResponse.add(merchantTxnPGResponseData);
						}
						else
						{
							CustomerByAccountResponse currentCustByAccountResponse = allDataRelatedToMerchantTransaction.get(0);
							//validate the pre-cred and cumulative balance
							ProcessResponse validationResult = verifyPreCredAndCumulativeBalance(currentCustByAccountResponse);
						    if (validationResult.getCode().equals("E0000"))
						    {
								MerchantTxnPGResponse merchantTxnPGRes = new MerchantTxnPGResponse();
								merchantTxnPGRes.setStatus("Failed");
								merchantTxnPGRes.setMessage(validationResult.getMessage());
								merchantTxnPGRes.setPgTransactionId(validationResult.getPgTxnId());
								merchantTxnPGResponse.add(merchantTxnPGRes);
						    }
						    else 
						    {
						    	MerchantBulkSaveData merchantsTransactionDataModels = processToAuthorizeMerchantTransactionNew(dataOfGLAccount.get(0),currentCustByAccountResponse);
						    	
						    	updateAndSaveTransactionData(merchantsTransactionDataModels);
						    	
						    	MerchantTxnPGResponse merchantTxnPGRes = new MerchantTxnPGResponse();
								merchantTxnPGRes.setStatus("Success");
								merchantTxnPGRes.setMessage("Success");
								merchantTxnPGRes.setPgTransactionId(strPGTransactionId);
								merchantTxnPGResponse.add(merchantTxnPGRes);
						    	responseStatus = true;
						    }
						}
					}
				}
	    	}
			
			if(responseStatus)
			{
				processResponse.setMerchantTxnPgResponse(merchantTxnPGResponse);
		    	processResponse.setMessage("Merchant Transaction List");
		    	processResponse.setStatus("Success");
		    	processResponse.setCode("S0000");
				
			}
			else 
			{
				processResponse.setMerchantTxnPgResponse(merchantTxnPGResponse);
				processResponse.setStatus("Failed");
		    	processResponse.setCode("E000");
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;	
	}
	
	private MerchantTxnPGReqRes verifyMerchantTxnBulkData(MerchantTxnPGReqRes merchantTxnPgReqRes)
	{
		String strPGTransactionId = merchantTxnPgReqRes.getStrPGTransactionId();
		try
		{
			MerchantTransactionMaster merchantTransactionMaster = new MerchantTransactionMaster();
			merchantTransactionMaster.setPgTxnId(strPGTransactionId);
			List<MerchantTransactionMaster> findByPGTransactionId = findByPGTransactionId(merchantTransactionMaster);
			
			//checking if pgtranId exists or not
			if(findByPGTransactionId == null || findByPGTransactionId.isEmpty())  
			{
				merchantTxnPgReqRes.setMessage("PG TransactionId not Found");
				merchantTxnPgReqRes.setStatus("Failed");
			}
			else
			{
				String tranSettlementStatus = findByPGTransactionId.get(0).getTranSettlementStatus();
				if(tranSettlementStatus.equals("settled"))
				{
					merchantTxnPgReqRes.setMessage("PG TransactionId is Settled");
					merchantTxnPgReqRes.setStatus("Failed");
				}
				else
				{
					Date pgTranDate = findByPGTransactionId.get(0).getTranDate();
					Date verifyTranDate = merchantTxnPgReqRes.getStrTranDate();
					
					//tran date should be equal
					if(pgTranDate.equals(verifyTranDate))
					{
						merchantTxnPgReqRes.setMessage("Stored and verify Date Mismatch");
						merchantTxnPgReqRes.setStatus("Failed");	
					}
					else
					{
						String pgTranIdAccountNumber = findByPGTransactionId.get(0).getAccountNumber();
						String strToAccountNumber = merchantTxnPgReqRes.getStrToAccountNumber();
						
						//account equality check
						if(!pgTranIdAccountNumber.equals(strToAccountNumber))
						{
							merchantTxnPgReqRes.setMessage("Account No Mistmatch for TransactionId");
							merchantTxnPgReqRes.setStatus("Failed");
						}
						else
						{
							Double transactionAmount = findByPGTransactionId.get(0).getTransactionAmount().doubleValue();
							String strTransactionAmount = merchantTxnPgReqRes.getStrTransactionAmount();
							Double strTransactionAmountDouble = Double.parseDouble(strTransactionAmount);
							
							//amount equality check
							if(!transactionAmount.equals(strTransactionAmountDouble))
							{
								merchantTxnPgReqRes.setMessage("Amount Mistmatch for TransactionId");
								merchantTxnPgReqRes.setStatus("Failed");
							}
							else
							{
								merchantTxnPgReqRes.setMessage("");
								merchantTxnPgReqRes.setStatus("Success");
								return merchantTxnPgReqRes;
							}
						}
					}
				}
			}
		}
		catch(Exception e)
		{
			amsLogger.writeInfoLog("Exception Occured In verifyMerchantTxnBulkData::"
					+ "[PGTxnId="+strPGTransactionId+","+"]");
		}
		return merchantTxnPgReqRes;	
	}
	
	private ProcessResponse verifyPreCredAndCumulativeBalance(CustomerByAccountResponse customerByAccountResponse) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		amsLogger.writeInfoLog("Inside Validate PreCre and Cumulative Balance For Merchant");
		try 
		{
			if (!(customerByAccountResponse.getStrStatus().equalsIgnoreCase("active"))) 
			{
				processResponse.setCode("E0000");
				processResponse.setMessage("To Account is not active!!");
			}				
			else 
			{
				double transferAmount = Double.parseDouble(customerByAccountResponse.getTransferAmount());
				double availableBalance = Double.parseDouble(customerByAccountResponse.getStrClosingBalance());
				double strPreCredAmount = Double.parseDouble(customerByAccountResponse.getStrPreCredAmount());
				double actualClosingBalance = availableBalance + strPreCredAmount + transferAmount;				
				String strActiveTier = customerByAccountResponse.getStrActiveTier();
				
				amsLogger.writeInfoLog("Inside validateToAccounts Current Active Tier=["+strActiveTier+"]");
				double cummulativeBalance = 0d; 
				if ("tier1".equalsIgnoreCase(strActiveTier)) 
				{
					cummulativeBalance = Double.parseDouble(customerByAccountResponse.getTier1CummBalance());
				}
				else if ("tier2".equalsIgnoreCase(strActiveTier)) 
				{
					cummulativeBalance = Double.parseDouble(customerByAccountResponse.getTier2CummBalance());
				}
				else
				{
					cummulativeBalance = Double.parseDouble(customerByAccountResponse.getTier3CummBalance());
				}
				
				amsLogger.writeInfoLog("Inside validateToAccounts actualClosingBalance=["+actualClosingBalance+"]cummulativeBalance=["+cummulativeBalance+"]");
				if (actualClosingBalance > cummulativeBalance) 
				{
					processResponse.setCode("E0000");
					processResponse.setMessage("Cummulative Account Balance Breached!!");
				}
				else
				{
					processResponse.setCode("S0000");
					processResponse.setMessage("Success");
					processResponse.setMessage("");
				}
			}
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setMessage(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return processResponse;		
	}
	
	private void updateAndSaveTransactionData(MerchantBulkSaveData merchantsTransactionDataModels)
	{
		GLAccountTypeMaster fromGLAccountTypeMaster = merchantsTransactionDataModels.getFromGLAccountTypeMaster();
		GLAccountStatement fromGLAccountStatement = merchantsTransactionDataModels.getFromGLAccountStatement();
		AccountCreation toAccountCreation = merchantsTransactionDataModels.getToAccountCreation();
		AccountStatement toAccountStatement = merchantsTransactionDataModels.getToAccountStatement();
		GLAccountTypeMaster toGLAccountTypeMaster = merchantsTransactionDataModels.getToGLAccountTypeMaster();
		GLAccountStatement toGLAccountStatement = merchantsTransactionDataModels.getToGLAccountStatement();
		AccountTranMaster accountTranMaster = merchantsTransactionDataModels.getAccountTranMaster();
		MerchantTransactionMaster merchantTransactionMaster = merchantsTransactionDataModels.getMerchantTransactionMaster();
		try
		{
			//[1]From GL Account Balance Update
			glAccountTypeMasterService.updateGLAccountTypeDetails(fromGLAccountTypeMaster);
			//[1]From GL Account Balance Update
			
			//[2]From GL Account Statement
			glAccountStatementService.addGLAccountStatementData(fromGLAccountStatement);
			//[2]From GL Account Statement
			
			//[3]TO Account Balance And Pre Cred Update
			accountMasterService.updatesPreCredAndAccountBalance(toAccountCreation);
			//[3]TO Account Balance And Pre Cred Update
			
			//[4]TO Account Statement
			accountStatementService.addAccountStatement(toAccountStatement);
			//[4]TO Account Statement
			
			//[5]TO GL Link Account Balance Update
			glAccountTypeMasterService.updateGLAccountTypeDetails(toGLAccountTypeMaster);
			//[5]TO GL Link Account Balance Update
			
			//[6]From GL Account Statement
			glAccountStatementService.addGLAccountStatementData(toGLAccountStatement);
			//[6]From GL Account Statement
			
			//[7]ACCOUNT TRAN MASTER ENTRY
			accountTranMasterService.addEntryInAccountTranMasterData(accountTranMaster);
			//[7]ACCOUNT TRAN MASTER ENTRY
			
			//[8]MERCHANT TXN MASTER UPDATE
			merchantTransactionMasterDaoImpl.updateMerchantTxnData(merchantTransactionMaster);
			//[8]MERCHANT TXN MASTER UPDATE
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
	}
	
	private MerchantBulkSaveData processToAuthorizeMerchantTransactionNew(GLAccountTypeMaster glAccountTypeMaster, CustomerByAccountResponse customerAccountResp)
	{
		
			MerchantBulkSaveData merchantBulkSaveData = new MerchantBulkSaveData();
			
			//REQUIRED ACCOUNT DATA
			String fromGLAccountNumber = glAccountTypeMaster.getStrAccountNumber();
			String fromGLAccountType = glAccountTypeMaster.getStrGLAccountType();
			String fromGLAccountDescription = glAccountTypeMaster.getStrGLAccountDescription();
			String toAccountNumber = customerAccountResp.getStrAccountNumber();
			String toAccountType = customerAccountResp.getStrAccountType();
			String toLinkedGLAccountNumber = customerAccountResp.getGlAccountNo();
			String toLinkedGLAccountType = customerAccountResp.getGlAccountType();
			amsLogger.writeInfoLog("In processToAuthorizeMerchantTransactionNew::FromGLAccountNumber=["+fromGLAccountNumber+"],"+"toAccountNumber=["+toAccountNumber+"],toLinkedGLAccountNumber=["+toLinkedGLAccountNumber+"]");
			
			//REQURIED SHARED DATA
			String transferAmount = customerAccountResp.getTransferAmount();
			String pgTxnId = customerAccountResp.getPgTxnId();
			String newAmsTransactionId = transactionIdService.getNewTransactionId();
			customerAccountResp.setTxnId(newAmsTransactionId);
			
			amsLogger.writeInfoLog("approve Mercant BulkTransferEntries:: [PGTxnId="+pgTxnId+","+"custTrnsfrAmount="+transferAmount+","+ ""+"TranId="+newAmsTransactionId+"]");
			

			//[1][START] FROM GL ACCOUNT CLOSING BALANCE
			GLAccountTypeMaster fromGLAccountTypeMaster = new GLAccountTypeMaster();
			String newClosingBalance = Utils.getReduceAmount(glAccountTypeMaster.getStrClosingBalance().toPlainString(),transferAmount);
			fromGLAccountTypeMaster.setStrAccountNumber(fromGLAccountNumber);
			fromGLAccountTypeMaster.setStrGLAccountType(fromGLAccountType);
			fromGLAccountTypeMaster.setStrClosingBalance(Utils.stringToBigDecimal(newClosingBalance));
			merchantBulkSaveData.setFromGLAccountTypeMaster(fromGLAccountTypeMaster);
			//[1][END] FROM GL ACCOUNT CLOSING BALANCE
			
			//[2][START] From GL Statement
			customerAccountResp.setGlAccountAvailableBalance(newClosingBalance);
			
			customerAccountResp.setFromGLAccountNumber(fromGLAccountNumber);
			customerAccountResp.setFromGLAccountType(fromGLAccountType);
			customerAccountResp.setFromGLAccountDescription(fromGLAccountDescription);
			
			GLAccountStatement fromGLAccountStatement = getDebitGLAccountStatement(customerAccountResp);
			merchantBulkSaveData.setFromGLAccountStatement(fromGLAccountStatement);
			//[2][End] From GL Statement
			
			//[3][START] TO ACCOUNT NUMBER 
			AccountCreation toAccountCreation = new AccountCreation();
			String updatedClosingBal = Utils.getIncreaseAmount(customerAccountResp.getStrClosingBalance(), transferAmount);
			toAccountCreation.setStrClosingBalance(Utils.stringToBigDecimal(updatedClosingBal));
			String updatedPreCredAmount = Utils.getReduceAmount(customerAccountResp.getStrPreCredAmount(), transferAmount);
			toAccountCreation.setStrPreCredAmount(Utils.stringToBigDecimal(updatedPreCredAmount));
			toAccountCreation.setStrAccountNumber(toAccountNumber);
			toAccountCreation.setStrAccountType(toAccountType);
			toAccountCreation.setStrClosingBalance(Utils.stringToBigDecimal(updatedClosingBal));
			toAccountCreation.setStrPreCredAmount(Utils.stringToBigDecimal(updatedPreCredAmount));
			merchantBulkSaveData.setToAccountCreation(toAccountCreation);
			//[3][START] TO ACCOUNT NUMBER
			
			
			//[4][START] TO Account Statement Entry Start
			customerAccountResp.setStrAvailableBalance(updatedClosingBal);
			customerAccountResp.setStrPreCredAmount(updatedPreCredAmount);
			AccountStatement toAccountStatement = getCreditAccountStatementEntry(customerAccountResp);
			merchantBulkSaveData.setToAccountStatement(toAccountStatement);
			//[4][END] TO Account Statement Entry Start
			
			//[5][START] ACCOUNT TRANSACTION MASTER
			customerAccountResp.setStrFromAccountTran(fromGLAccountNumber);
			customerAccountResp.setStrToAccountTran(toAccountNumber);
			customerAccountResp.setResponseCode("00");
			AccountTranMaster accountTranMaster = getAccountTranMasterEntry(customerAccountResp);
			merchantBulkSaveData.setAccountTranMaster(accountTranMaster);
			//[5][END] ACCOUNT TRANSACTION MASTER
			
			//[6][START] LINKED GL ACCOUNT TYPE MASTER
			GLAccountTypeMaster toLinkedGLAccountTypeMaster = new GLAccountTypeMaster();
			String linkedGLClosingBalance = customerAccountResp.getGlAccountBalance();
			toLinkedGLAccountTypeMaster.setStrAccountNumber(toLinkedGLAccountNumber);
			toLinkedGLAccountTypeMaster.setStrGLAccountType(toLinkedGLAccountType);
			String increaseClosingBalance = Utils.getIncreaseAmount(linkedGLClosingBalance, transferAmount);
			toLinkedGLAccountTypeMaster.setStrClosingBalance(Utils.stringToBigDecimal(increaseClosingBalance));
			merchantBulkSaveData.setToGLAccountTypeMaster(toLinkedGLAccountTypeMaster);
			//[6][END] LINKED GL ACCOUNT TYPE MASTER
			
			//[7][START] GLAccount Statement
			customerAccountResp.setGlAccountAvailableBalance(increaseClosingBalance);
			GLAccountStatement toGLAccountStatement = getCreditGLAccountStatement(customerAccountResp);
			merchantBulkSaveData.setToGLAccountStatement(toGLAccountStatement);
			//[7][END] GLAccount Statement
			
			//[8][START] MERCHANT SETTLEMENT UPDATE
			MerchantTransactionMaster merchantTransactionMaster = new MerchantTransactionMaster();
			merchantTransactionMaster.setPgTxnId(pgTxnId);
			merchantTransactionMaster.setTxnId(newAmsTransactionId);
			merchantTransactionMaster.setTranSettlementDate(new Date());
			merchantTransactionMaster.setTranSettlementStatus("settled");
			merchantBulkSaveData.setMerchantTransactionMaster(merchantTransactionMaster);
			amsLogger.writeInfoLog("MerchantTransactionMaster Entries updatableMerchantTxn::["+merchantTransactionMaster+"]");
			//[8][START] MERCHANT SETTLEMENT UPDATE
			
			return merchantBulkSaveData;
	}
	
	private GLAccountStatement getDebitGLAccountStatement(CustomerByAccountResponse customerByAccountResponses) 
	{
		GLAccountStatement gLAccountStatement = new GLAccountStatement();
		try 
		{
			gLAccountStatement.setStrGLAccountType(customerByAccountResponses.getFromGLAccountType());
			gLAccountStatement.setStrAccountNumber(customerByAccountResponses.getFromGLAccountNumber());
			gLAccountStatement.setStrRef(customerByAccountResponses.getFromGLAccountDescription());		
			gLAccountStatement.setStrClosingBalance(Utils.stringToBigDecimal(customerByAccountResponses.getGlAccountAvailableBalance()));
					
			gLAccountStatement.setStrTxnId(customerByAccountResponses.getTxnId());		
			gLAccountStatement.setTransactionDate(Utils.getCurrentDate());
			
			gLAccountStatement.setStrTranType("WDL");		
			gLAccountStatement.setStrTranMode(TransactionType.MODE.get("WDL"));	
			
			Double txnAmountInDouble = Double.parseDouble(customerByAccountResponses.getTransferAmount());
			
			gLAccountStatement.setStrAmount(new BigDecimal(txnAmountInDouble));
			
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return gLAccountStatement;
	}

	//added by ankit [start]
	@Override
	public ProcessResponse getMerchantTxnMasterByTillAccountNumber(MerchantTransactionMaster merchantTransactionMaster) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		ProcessResponse validatedPaginationRequestData = validateTheTillManagerPaginationRequestData(merchantTransactionMaster);
		
		if(validatedPaginationRequestData.getCode().equals("E0000"))
		{
			processResponse.setMessage(validatedPaginationRequestData.getMessage());
			processResponse.setCode(validatedPaginationRequestData.getCode());
			processResponse.setStatus(validatedPaginationRequestData.getStatus());
		}
		else
		{
			merchantTransactionMaster.setTranMode("Collected");
			List<MerchantTransactionMaster> merchantsAllTransactionList = merchantTransactionMasterDao.findAllCollectedTransactionsByTillAccountNumber(merchantTransactionMaster, validatedPaginationRequestData.getOffset());
			if (merchantsAllTransactionList !=null && merchantsAllTransactionList.size() > 0) 
			{
				String transactionCount = merchantsAllTransactionList.get(0).getTotalCount();
				String totalCollectedAmount = merchantsAllTransactionList.get(0).getTotalCollectedAmount();
				
				List<MerchantTxnCollectedResponse> merchantTransactionResponseList = merchantsAllTransactionList.stream().map(this::createMerchantTransactionCollectedResponse).collect(Collectors.toList());
				
				processResponse.setMessage("Collected Transaction List.");
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setTransactionCount(transactionCount);
				processResponse.setTotalCollectedAmount(totalCollectedAmount);
				processResponse.setMerchantTransactionCollectedList(merchantTransactionResponseList);
			}
			else
			{
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
			}
		}
		return processResponse;
	}

	@Override
	public ProcessResponse getAllMerchantTxnMasterByTillAccountNumber(MerchantTransactionMaster merchantTransactionMaster) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		ProcessResponse validatedPaginationRequestData = validateTheTillManagerPaginationRequestData(merchantTransactionMaster);
		
		if(validatedPaginationRequestData.getCode().equals("E0000"))
		{
			processResponse.setMessage(validatedPaginationRequestData.getMessage());
			processResponse.setCode(validatedPaginationRequestData.getCode());
			processResponse.setStatus(validatedPaginationRequestData.getStatus());
		}
		else
		{
			List<MerchantTransactionMaster> merchantsAllTransactionList = merchantTransactionMasterDao.findAllTransactionsByTillAccountNumber(merchantTransactionMaster, validatedPaginationRequestData.getOffset());
			
			if (merchantsAllTransactionList !=null && merchantsAllTransactionList.size() > 0) 
			{
				String transactionCount = merchantsAllTransactionList.get(0).getTotalCount();
				String totalAmount = merchantsAllTransactionList.get(0).getTotalAmount();
				
				List<MerchantTxnAllResponse> merchantTransactionResponseList = merchantsAllTransactionList.stream().map(this::createAllMerchantTransactionResponse).collect(Collectors.toList());
				
				processResponse.setMessage("All Transaction List.");
				processResponse.setCode("S0000");
				processResponse.setStatus("Success");
				processResponse.setTransactionCount(transactionCount);
				processResponse.setTotalAmount(totalAmount);
				processResponse.setMerchantTxnAllAccount(merchantTransactionResponseList);
			}
			else
			{
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
			}
		}
		return processResponse;
	}
	
	private ProcessResponse validateTheTillManagerPaginationRequestData(MerchantTransactionMaster merchantTxnMaster) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		if(merchantTxnMaster.getFromDate() == null || merchantTxnMaster.getToDate()==null)
		{
			processResponse.setStatus("Failed");
			processResponse.setCode("E0000");
			processResponse.setMessage("From Date and To Date not Provided");
		}
		else
		{
			int offset = 0;
			if (merchantTxnMaster.getPageSize()!= null && merchantTxnMaster.getPageSize().trim().length() > 0) 
			{
				if (merchantTxnMaster.getPageNumber() != null && merchantTxnMaster.getPageNumber().trim().length() > 0)
				{
					offset = Utils.getOffsetValue(merchantTxnMaster.getPageSize(), merchantTxnMaster.getPageNumber());
				}
			}
			processResponse.setStatus("Success");
			processResponse.setCode("S0000");
			processResponse.setMessage("Successfull");
			processResponse.setOffset(String.valueOf(offset));
			
			/*if(merchantTxnMaster.getAssociateAccountNumber() == null)
			{
				processResponse.setStatus("Failed");
				processResponse.setCode("E0000");
				processResponse.setMessage("Till Account Number Not Found in Request");
			}
			
			else
			{*/
					
			//}
		}

		return processResponse;
	}
	
	public MerchantTxnAllResponse createAllMerchantTransactionResponse(MerchantTransactionMaster merchantTransactionMaster) 
	{
		String transactionId = merchantTransactionMaster.getTxnId();
		String pgTxnId = merchantTransactionMaster.getPgTxnId();
		Double amount = merchantTransactionMaster.getTransactionAmount().doubleValue();
		String transactionType = merchantTransactionMaster.getTranType();
		String entityInfo = merchantTransactionMaster.getEntityInfo();
		String entityNumber = merchantTransactionMaster.getEntityNumber();
		String cid = merchantTransactionMaster.getCid();
		Date tranDate = merchantTransactionMaster.getTranDate();
		String tranMode = merchantTransactionMaster.getTranMode();
		
		String tranSettlementStatus = merchantTransactionMaster.getTranSettlementStatus();
		Date tranSettlementDate = merchantTransactionMaster.getTranSettlementDate();
		String tranSettled = merchantTransactionMaster.getTranSettled();
		String tranSettledAmount = merchantTransactionMaster.getTranSettledAmount().toPlainString();
		
		String tranHold = merchantTransactionMaster.getTranHold();
		Double tranHoldAmount = merchantTransactionMaster.getTranHoldAmount().doubleValue();
		Date tranHoldDate = merchantTransactionMaster.getTranHoldDate();
		
		Double mscAmount = merchantTransactionMaster.getMscAmount().doubleValue();
		BigDecimal mscVatAmount = merchantTransactionMaster.getMscVatAmount();
		BigDecimal levyFeeAmount = merchantTransactionMaster.getLevyFeeAmount();
		BigDecimal convenienceFeeAmount = merchantTransactionMaster.getConvenienceFeeAmount();
		BigDecimal convenienceFeeVatAmount = merchantTransactionMaster.getConvenienceFeeVatAmount();
		String associateAccountNumber = merchantTransactionMaster.getAssociateAccountNumber();
		
		String bankRefNo = merchantTransactionMaster.getBankRefNo();
		String paymentProcessSource = merchantTransactionMaster.getPaymentProcessSource();
		String processorSource = merchantTransactionMaster.getProcessorSource();
		
		MerchantTxnAllResponse merchantTxnResponse = new MerchantTxnAllResponse();
		merchantTxnResponse.setTransactionId(transactionId);
		merchantTxnResponse.setPgTxnId(pgTxnId);
		merchantTxnResponse.setTransactionAmount(String.valueOf(amount));
		merchantTxnResponse.setTransactionType(transactionType);
		merchantTxnResponse.setEntityInfo(entityInfo);
		merchantTxnResponse.setEntityNumber(entityNumber);
		merchantTxnResponse.setCid(cid);
		merchantTxnResponse.setTranDate(tranDate);
		
		String authCode = merchantTxnResponse.getAuthCode();
		
		merchantTxnResponse.setMscAmount(mscAmount);
		merchantTxnResponse.setMscVatAmount(mscVatAmount);
		merchantTxnResponse.setLevyFeeAmount(levyFeeAmount);
		merchantTxnResponse.setConvenienceFeeAmount(convenienceFeeAmount);
		merchantTxnResponse.setConvenienceFeeVatAmount(convenienceFeeVatAmount);
		merchantTxnResponse.setAssociateAccountNumber(associateAccountNumber);
		merchantTxnResponse.setAuthCode(authCode);
		
		merchantTxnResponse.setBankRefNo(bankRefNo);
		merchantTxnResponse.setPaymentProcessSource(paymentProcessSource);
		merchantTxnResponse.setProcessorSource(processorSource);
		
		merchantTxnResponse.setTranMode(tranMode);
		
		merchantTxnResponse.setTranSettled(tranSettled);
		merchantTxnResponse.setTranSettlementDate(tranSettlementDate);
		merchantTxnResponse.setTranSettlementStatus(tranSettlementStatus);
		merchantTxnResponse.setSettledAmount(tranSettledAmount);
		
		merchantTxnResponse.setTranHold(tranHold);
		merchantTxnResponse.setTranHoldAmount(tranHoldAmount);
		merchantTxnResponse.setTranHoldDate(tranHoldDate);
		
		return merchantTxnResponse;
	}

	@Override
	public ProcessWebResponse getTillManagerTxnSearch(String keyword, String fromDate, String toDate, String pageno,String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = merchantTransactionMasterDao.getTillManagerTxnSearch(keyword,fromDate,toDate,pageno , offset);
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

	@Override
	public ProcessWebResponse getMerchantTxnSearch(String keyword, String fromDate, String toDate, String pageno,String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = merchantTransactionMasterDao.getMerchantTxnSearch(keyword,fromDate,toDate,pageno ,offset);
			if(processWebResponse.getCode().equalsIgnoreCase("S0000")) {
			
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
	    	}
        }
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}
	
	@Override
	public ProcessWebResponse getMerchantTxnPaginationData(MerchantTransactionMaster merchantTransactionMaster,String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = merchantTransactionMasterDao.getMerchantTxnPaginationData(merchantTransactionMaster,pageno,offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return processWebResponse;
	}
	
	@Override
	public ProcessWebResponse merchantTransactionSettledPaginationResponse(MerchantTransactionMaster merchantTransactionMaster, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = merchantTransactionMasterDao.merchantTransactionSettledPaginationResponse(merchantTransactionMaster,pageno,offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return processWebResponse;
	}
	
}
