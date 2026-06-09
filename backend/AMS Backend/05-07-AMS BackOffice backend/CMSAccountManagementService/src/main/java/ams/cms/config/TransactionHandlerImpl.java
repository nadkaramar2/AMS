
package ams.cms.config;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DecimalFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.api.handler.ExternalTransactionHandler;
import ams.cms.constants.TransactionType;
import ams.cms.handler.impl.AccountLoadMasterHandlerImpl;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountCreditCardTransactionModel;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.DeviceInfo;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.RevolvingCreditCardMaster;
import ams.cms.model.RevolvingCreditCardTxnMaster;
import ams.cms.model.TxnData;
import ams.cms.model.TxnReqRes;
import ams.cms.services.AccountCreditCardTxnServices;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountStatementService;
import ams.cms.services.AccountTranMasterService;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.services.MccWiseInterestService;
import ams.cms.services.RevolvingCreditCardMasterService;
import ams.cms.services.RevolvingCreditCardService;
import ams.cms.services.RevolvingCreditCardTxnService;
import ams.cms.services.RevolvingCreditInterestTxnService;
import ams.cms.services.TierAccountMasterService;
import ams.cms.services.TransactionTypeService;
import ams.cms.txn.handler.AccountTxnMasterHandler;
import ams.cms.txn.handler.GLTransactionHandler;
import ams.cms.txn.handler.TransactionValidator;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Component
public class TransactionHandlerImpl implements TransactionHandler
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountLoadMasterHandlerImpl.class);
	
	@Autowired 
	AccountMasterService accountMasterService;

	@Autowired 
	AccountStatementService accountStatementService;

	@Autowired 
	AccountTypeMasterService accountTypeMasterService;

	@Autowired 
	AccountTranMasterService accountTranMasterService;

	@Autowired 
	RevolvingCreditCardMasterService revolvingCreditCardMasterService;

	@Autowired 
	MccWiseInterestService mccWiseInterestService;

	@Autowired 
	RevolvingCreditCardTxnService revolvingCreditCardTxnService;

	@Autowired 
	RevolvingCreditInterestTxnService revolvingCreditInterestTxnService;
	
	@Autowired
	AccountCreditCardTxnServices accountCreditCardTxnServices;
	
	@Autowired
	TransactionIdCreationConfigDao transactionIdCreationConfigDao;
	
	@Autowired
	TransactionValidator transactionValidator;
	
	@Autowired
	RevolvingCreditCardService revolvingCreditCardService;
	
	@Autowired
	GLTransactionHandler glTransactionHandler;
	
	@Autowired
	TransactionTypeService transactionTypeService;
	
	@Autowired
	AccountTxnMasterHandler accountTxnMasterHandler;
	
	@Autowired
	ExternalTransactionHandler externalTransactionHandler;
	
	@Autowired
	TierAccountMasterService tierAccountMasterService;
	
	@Override 
	public void getTransactionData(AccountCreation accountCreation) throws Exception { }

	@Override 
	public TxnReqRes processTransaction(TxnReqRes txnReqRes)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		processResponse.setCode("S0000");
		processResponse.setStatus("Success");
		txnReqRes.setResponse(processResponse);
		TxnData txnData = null;
		TransactionConfig transactionConfig = new TransactionConfig();
		try 
		{
			txnData = txnReqRes.getTxnData();
			
			String processingCode = txnData.getDe003_processing_code();
			
			String transactionType = transactionTypeService.getTranTypeByProcessinCode(processingCode);
			txnData.setTran_type(transactionType);
			
			String txnId = transactionIdCreationConfigDao.getTransactionId();
			txnData.setTxn_id(Long.parseLong(txnId));
			transactionConfig.setTxnId(txnId);
			transactionConfig.setAccountTranType(transactionType);
			if(txnData.getDe022_pos_entry_mode() == null)
			{
				txnData.setDe022_pos_entry_mode("");
			}
			
			addTranMasterRequestEntry(txnReqRes); //Adding Tran Master Request Entry [POS & SIMULATOR]
			
			txnReqRes.getHeader().setMti(Utils.getResponseMTI(txnReqRes.getHeader().getMti()));
			
			AccountCreation accountCreationObj = new AccountCreation();
			accountCreationObj.setStrAccountNumber(txnData.getAccountNumber());
			accountCreationObj.setStrAccountType(txnData.getAccountType());			
			
			AccountCreation accountCreation = accountMasterService.getSenderAccountInformation(accountCreationObj);
			accountCreation.setStrAccountNumber(txnData.getAccountNumber());
			
			if("Active".equalsIgnoreCase(accountCreation.getStrAccounTypeStatus())) //<------ Account Type Status CHECK POINT
			{
				if("Active".equalsIgnoreCase(accountCreation.getStrStatus()))//<------ Account Status CHECK POINT
				{
					//TransactionConfig transactionConfig = new TransactionConfig();
					transactionConfig.setAccountCreation(accountCreation);
					
					transactionConfig = getTransactionConfigInstance(txnReqRes, transactionConfig);
					
					transactionConfig = transactionValidator.txnValidate(transactionConfig);//<------  Validation Check POINT
					//Added by Pankaj P [start]
					if("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName))
					{
						if(transactionConfig.getAccountTranType() != null && transactionConfig.getAccountTranType().equalsIgnoreCase("DPT"))
						{
							transactionConfig = transactionValidator.validateCummulativeBalanceLimit(transactionConfig);
						}
					}
					//Added by Pankaj P [End]
					if ("S0000".equalsIgnoreCase(transactionConfig.getCode())) 
					{
						txnReqRes = updatesAccountMaster(txnReqRes, accountCreation);
						//Added by Pankaj [Start]
						if("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
						{
							if(transactionConfig.getAccountTranType() != null && !transactionConfig.getAccountTranType().equalsIgnoreCase("DPT")) 
							{
								transactionConfig = externalTransactionHandler.updateLimitValues(transactionConfig);
								tierAccountMasterService.updateCummAvailableBalance(transactionConfig.getTierAccountMaster());
							}
						}
						//Added by Pankaj [End]
						if ("S0000".equalsIgnoreCase(txnReqRes.getResponse().getCode()))
						{
							txnReqRes = addProcess(txnReqRes, accountCreation);
							if ("S0000".equalsIgnoreCase(txnReqRes.getResponse().getCode()))
							{
								String authCode = Utils.getAlphaNumericString();
								txnData.setDe038_auth_code(authCode);
								transactionConfig.setAuthCode(authCode);
								txnData.setDe007_transaction_date(Utils.simpleDateTimeFormat.format(Utils.getCurrentDate()));
								
								DeviceInfo deviceInfo = new DeviceInfo();
								deviceInfo.setTerminalType("POS");
								deviceInfo.setKeyExchangeType("D");
								deviceInfo.setIsTidRiskEnable("N");
								deviceInfo.setIsMidRiskEnable("Y");
								
								txnReqRes.setDeviceInfo(deviceInfo);
								
								//Creating GL Entry Start
								GLAccountTypeMaster glAccountTypeMaster = new GLAccountTypeMaster();
								glAccountTypeMaster.setTranId(String.valueOf(txnData.getTxn_id()));
								
								glAccountTypeMaster.setUserAccountType(accountCreation.getStrGLAccountType()); //Added Linked GL Account Type
								glAccountTypeMaster.setStrGLAccountType("VGL");
								
								glAccountTypeMaster.setTranType(transactionType);
								glAccountTypeMaster.setStrGLAccountDescription(TransactionType.LOAD_BAL);
								
								transactionConfig.setGlAccountTypeMaster(glAccountTypeMaster);	
								
								glTransactionHandler.addAndUpdateGLAccount(transactionConfig);
								//Creating GL Entry End
								
								processResponse.setCode("S0000");
								processResponse.setStatus("Success");
								processResponse.setMessage("Transaction SucessFull.");
								processResponse.setDesc("Transaction SucessFull.");
								txnReqRes.setResponse(processResponse);
								txnData.setDe039_response("00");								
							}
						}
					}
					else
					{
						processResponse.setCode("E0000");
						processResponse.setStatus("Failed");
						processResponse.setMessage(transactionConfig.getMessage());
						processResponse.setDesc(transactionConfig.getMessage());
						txnReqRes.setResponse(processResponse);
					}
				}
				else 
				{
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Account Deactivated.");
					processResponse.setDesc("Account Deactivated.");
					txnReqRes.setResponse(processResponse);
				}
			}
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Account Type Deactivated.");
				processResponse.setDesc("Account Type Deactivated.");
				txnReqRes.setResponse(processResponse);
			}
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			amsLogger.writeInfoLog("Exception::::::"+e);
			txnReqRes.setResponse(processResponse);
		}
		
		if (txnData!=null && !"S0000".equalsIgnoreCase(txnReqRes.getResponse().getCode())) 
		{
			txnData.setDe039_response("06"); //For Error
		}
		//addTranMasterResponseEntry(txnReqRes);
		transactionConfig.setResponseCode(txnData.getDe039_response());
		accountTxnMasterHandler.updateAccountTranMastersColumn(transactionConfig);
		
		return txnReqRes;
	}
	
	public TxnReqRes validateTxnLimits(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		TxnData txnData = txnReqRes.getTxnData();
		String amount = null;
		if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
		{
			DecimalFormat df = new DecimalFormat("0.00");
			amount = df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00);
		} 
		else
		{
			amount = txnData.getDe004_amount();
		}
		
		ProcessWebResponse processResponse = txnReqRes.getResponse();		
		double amnt = Utils.stringToDouble(amount);
		if( accountCreation.getStrAvailableDailyLimit().doubleValue() < amnt )
		{
			processResponse.setMessage("Daily Limit Amount Breached.");
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			return txnReqRes; 
		} 
		if(accountCreation.getStrAvailableMonthlyLimit().doubleValue() < amnt )
		{
			processResponse.setMessage("Monthly Limit Amount Breached."); 
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			return txnReqRes;
		}
		if(accountCreation.getStrAvailableYearlyLimit().doubleValue() < amnt )
		{
			processResponse.setMessage("Yearly Limit Amount Breached.");
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			return txnReqRes; 
		}
		return txnReqRes; 
	}

	@Override
	public TxnReqRes addCreditCardTxns(TxnReqRes txnReqRes, AccountCreation accountCreation) 
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			TxnData txnData = txnReqRes.getTxnData();
			if(accountCreation.getStrRevolvingCredit().equalsIgnoreCase("Y"))
			{ 
				RevolvingCreditCardMaster revolvingCreditCardMaster = new RevolvingCreditCardMaster();
				
				String billingYearAndMonthAndDay = Utils.getBillingYearAndMonthAndDay(accountCreation.getStrBillingCycleDate());
				amsLogger.writeInfoLog("billingYearAndMonthAndDay::["+billingYearAndMonthAndDay+"]");
				
				String billingMonthAndDay = billingYearAndMonthAndDay.substring(billingYearAndMonthAndDay.indexOf("-") + 1);
				amsLogger.writeInfoLog("billingMonthAndDay::["+billingMonthAndDay+"]");
				
				revolvingCreditCardMaster.setStrBillingMonthAndDay(billingMonthAndDay);				
				revolvingCreditCardMaster.setStrGracePeriodInDays(new BigInteger(accountCreation.getRevolvingGracePeriodInDays()));
				
				String remainingGracePeriod = revolvingCreditCardService.getRemainingGracePeriodInDays(revolvingCreditCardMaster);

				RevolvingCreditCardTxnMaster revolvingCreditCardTxnMaster = new RevolvingCreditCardTxnMaster();
				revolvingCreditCardTxnMaster.setStrAccountNumber(accountCreation.getStrAccountNumber());
				revolvingCreditCardTxnMaster.setStrAccountType(accountCreation.getStrAccountType());
				
				if (accountCreation.getStrTotalOutstandingBal().doubleValue() == 0)
				{
					//remainingGracePeriod = revolvingCreditCardMasterService.getGracePeriod(accountCreation.getStrAccountType());
					accountCreation.setStrGracePeriodStartDate(Utils.getLocalDate());
					//accountCreation.setStrAvailableGracePeriod(remainingGracePeriod);
					accountCreation.setStrAvailableGracePeriod(new BigInteger(accountCreation.getRevolvingGracePeriodInDays()));
					
					//Adding Payment Due date Start
					Date paymentDueDate = Utils.getPaymentDueDate(billingYearAndMonthAndDay, Integer.parseInt(accountCreation.getRevolvingGracePeriodInDays()));
					accountCreation.setPayementDueDate(paymentDueDate);
					//Adding Payment Due date End
					
					updategracePeriodDate(txnReqRes, accountCreation);
				}
				
				revolvingCreditCardTxnMaster.setStrRemaningGracePeriod(new BigInteger(remainingGracePeriod));				
				revolvingCreditCardTxnMaster.setStrParticipantId(String.valueOf(txnData.getParticipant_id()));
				revolvingCreditCardTxnMaster.setStrMcc(txnData.getDe018_mcc());
				
				//revolvingCreditCardTxnMaster.setStrTxnAmount(txnData.getDe004_amount());
				//POS Transaction changes
				if (txnData.getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
				{
					DecimalFormat df = new DecimalFormat("0.00");
					revolvingCreditCardTxnMaster.setStrTxnAmount(new BigDecimal(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00)));
				} 
				else 
				{
					revolvingCreditCardTxnMaster.setStrTxnAmount(new BigDecimal(txnData.getDe004_amount()));
				}
				
				revolvingCreditCardTxnMaster.setTxnDate(new Date());
				revolvingCreditCardTxnMaster.setTxnTime(Utils.getFormattedCurrentTime());
				revolvingCreditCardTxnMaster.setStrTxnId(txnData.getTxn_id()+"");
				
				revolvingCreditCardTxnService.addAccountTransactionData(revolvingCreditCardTxnMaster);
			} 
			else 
			{ 
				AccountCreditCardTransactionModel accountCreditCardTransactionModel = new AccountCreditCardTransactionModel();
				accountCreditCardTransactionModel.setStrAccountNumber(accountCreation.getStrAccountNumber());
				accountCreditCardTransactionModel.setStrParticipantID(String.valueOf(txnData.getParticipant_id()));
				accountCreditCardTransactionModel.setStrMcc(txnData.getDe018_mcc());
				//accountCreditCardTransactionModel.setStrTransactionAmount(txnData.getDe004_amount());
				if (txnData.getDe022_pos_entry_mode().equalsIgnoreCase("810"))
				{
					DecimalFormat df = new DecimalFormat("0.00");
				//	accountCreditCardTransactionModel.setStrTransactionAmount(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
					accountCreditCardTransactionModel.setStrTransactionAmount(new BigDecimal(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00)));
				}
				else
				{
					accountCreditCardTransactionModel.setStrTransactionAmount(new BigDecimal(txnData.getDe004_amount()));
				}
				accountCreditCardTransactionModel.setStrAccountType(accountCreation.getStrAccountType());
				accountCreditCardTransactionModel.setStrTransactionId(txnData.getTxn_id()+"");
				accountCreditCardTransactionModel.setStrIsPaid("N");
				
				accountCreditCardTxnServices.addAccountCreditCardTxn(accountCreditCardTransactionModel);
			}
			
			updateTotalOutstanding(txnReqRes, accountCreation);
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During addCreditCardTxns");
		}
		return txnReqRes;
	}

	@Override
	public TxnReqRes updateAccountBalance(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			double txnAmount = 0.00;
			if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810"))
			{
				txnAmount = Utils.stringToDouble(Utils.decimalFormat.format(Double.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
			} 
			else
			{
				txnAmount = Utils.stringToDouble(Utils.decimalFormat.format(Double.valueOf(txnReqRes.getTxnData().getDe004_amount())));
			}
			double updatedClosingBalance;
			if(txnReqRes.getTxnData().getTran_type() != null && txnReqRes.getTxnData().getTran_type().equalsIgnoreCase("DPT"))
			{
				 updatedClosingBalance = accountCreation.getStrClosingBalance().doubleValue() + txnAmount ;
			}
			else
			{
				 updatedClosingBalance =accountCreation.getStrClosingBalance().doubleValue() - txnAmount ;
			}
			accountCreation.setStrClosingBalance(new BigDecimal(updatedClosingBalance));
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During updateAccountBalance");
		}
		return txnReqRes;
	}

	@Override
	public TxnReqRes addAccountStatmentEntry(TxnReqRes txnReqRes, AccountCreation accountCreation) 
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			AccountStatement accountStatement = new AccountStatement();
			String txnAmount = null;
			if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
			{
				txnAmount = Utils.decimalFormat.format(Double.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00);
			}
			else
			{
				txnAmount = Utils.decimalFormat.format(Double.valueOf(txnReqRes.getTxnData().getDe004_amount()));
			}
			//double strNewClosingBalance = 0d;
			double strNewClosingBalance = accountCreation.getStrClosingBalance().doubleValue();
			amsLogger.writeInfoLog("Transaction Type:::["+txnReqRes.getTxnData().getTran_type()+"]");
			if(txnReqRes.getTxnData().getTran_type() != null && txnReqRes.getTxnData().getTran_type().equalsIgnoreCase("DPT"))
			{
				//strNewClosingBalance = Utils.stringToDouble(accountCreation.getStrClosingBalance()) + Utils.stringToDouble(txnAmount);
				accountStatement.setStrTransactionMode(TransactionType.TransactionMode.CREDIT);
				accountStatement.setStrNaration("Transaction Successfully Credited.");
			}
			else
			{
				// strNewClosingBalance = Utils.stringToDouble(accountCreation.getStrClosingBalance()) - Utils.stringToDouble(txnAmount);
				 accountStatement.setStrTransactionMode(TransactionType.TransactionMode.DEBIT);
				 accountStatement.setStrNaration("Transaction Successfully Debited.");
			}
			
			accountStatement.setStrParticipantId(accountCreation.getStrParticipantID());
			accountStatement.setStrAccountNumber(accountCreation.getStrAccountNumber());
			accountStatement.setStrAccountType(accountCreation.getStrAccountType());
			
			accountStatement.setStrClosingBalance(new BigDecimal(strNewClosingBalance));
			accountStatement.setStrTransactionAmount(Utils.stringToBigDecimal(txnAmount));
			accountStatement.setStrParticipantId(String.valueOf(txnReqRes.getTxnData().getParticipant_id()));			
			accountStatement.setStrTransactionID(String.valueOf(txnReqRes.getTxnData().getTxn_id()));
			accountStatement.setStrIsGLType("N");
			accountStatement.setStrTransactionType(txnReqRes.getTxnData().getTran_type());
			
			accountStatementService.addAccountTransactionData(accountStatement);			
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During addAccountStatmentEntry");
		}
		return txnReqRes;
	}

	@Override
	public void addTranMasterRequestEntry(TxnReqRes txnReqRes)
	{
		try
		{
			TxnData txnData = txnReqRes.getTxnData();
			
			AccountTranMaster accountTranMaster = new AccountTranMaster();
			accountTranMaster.setStrTxn_id(txnData.getTxn_id()+"");
			accountTranMaster.setStrAccountNumber(txnData.getAccountNumber());
			if(txnData.getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
			{
				accountTranMaster.setStrTransaction_amount(new BigDecimal(Double.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
			}
			else
			{
				accountTranMaster.setStrTransaction_amount(new BigDecimal(Double.valueOf(txnData.getDe004_amount())));
			}
			accountTranMaster.setSwitchTxDate(new Date());
			accountTranMaster.setStrParticipantId(String.valueOf(txnData.getParticipant_id()));
			accountTranMaster.setStrMcc(txnData.getDe018_mcc());
			accountTranMaster.setStrMcc(txnData.getDe018_mcc());
			accountTranMaster.setStrMti(txnReqRes.getHeader().getMti());
			
			accountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());			
			accountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
			
			accountTranMaster.setStrRRN(txnData.getDe037_rrn());
			accountTranMaster.setStrTID(txnData.getDe041_terminal_id());
			accountTranMaster.setStrStan(txnData.getDe011_stan());
			accountTranMaster.setStrMid(txnData.getDe042_mid());
			accountTranMaster.setStrTran_type(txnData.getTran_type());
			
			accountTranMasterService.addAccountTransactionData(accountTranMaster);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void addTranMasterResponseEntry(TxnReqRes txnReqRes)
	{
		try
		{
			TxnData txnData = txnReqRes.getTxnData();
			
			AccountTranMaster accountTranMaster = new AccountTranMaster();
			accountTranMaster.setStrTxn_id(txnData.getTxn_id()+"");
			accountTranMaster.setStrAccountNumber(txnData.getAccountNumber());
			//accountTranMaster.setStrTransaction_amount(txnData.getDe004_amount());
			if(txnData.getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
			{
				DecimalFormat df = new DecimalFormat("0.00");
			//	accountTranMaster.setStrTransaction_amount(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
				accountTranMaster.setStrTransaction_amount(new BigDecimal(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00)));

			}
			else
			{
				accountTranMaster.setStrTransaction_amount(new BigDecimal(txnData.getDe004_amount()));
			}
			accountTranMaster.setSwitchTxDate(new Date());
			accountTranMaster.setStrMcc(txnData.getDe018_mcc());
			accountTranMaster.setStrParticipantId(txnData.getParticipant_id()+"");
			accountTranMaster.setStrMti(txnReqRes.getHeader().getMti());
			
			accountTranMaster.setStrLocal_tran_date(Utils.getCurrentDate());			
			accountTranMaster.setStrLocal_tran_time(Utils.getFormattedCurrentTime());
			
			accountTranMaster.setStrRRN(txnData.getDe037_rrn());
			accountTranMaster.setStrTID(txnData.getDe041_terminal_id());
			accountTranMaster.setStrStan(txnData.getDe011_stan());
			accountTranMaster.setStrMid(txnData.getDe042_mid());
			accountTranMaster.setStrAuthCode(txnData.getDe038_auth_code());
			accountTranMaster.setStrTran_type(txnData.getTran_type());

			accountTranMaster.setStrResponseCode(txnReqRes.getTxnData().getDe039_response());
			accountTranMasterService.addAccountTransactionData(accountTranMaster);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public TxnReqRes validateBalance(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			TxnData txnData = txnReqRes.getTxnData();
			
			//double txnAmount = Utils.stringToDouble(txnData.getDe004_amount());
			double txnAmount = 0.00;
			if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
			{
				DecimalFormat df = new DecimalFormat("0.00");
				txnAmount = Utils.stringToDouble(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
			} 
			else
			{
				txnAmount = Utils.stringToDouble(txnReqRes.getTxnData().getDe004_amount());
			}
			double availableBalance = accountCreation.getStrClosingBalance().doubleValue();
			
			if( availableBalance < txnAmount)
			{
				processResponse.setMessage("Insufficient Balance.");
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				txnReqRes.setResponse(processResponse);
			}
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			txnReqRes.setResponse(processResponse);
			return txnReqRes; 
		}
		return txnReqRes;
	}

	@Override
	public TxnReqRes validateCreditLimits(TxnReqRes txnReqRes, AccountCreation accountCreation) 
	{
		TxnData txnData = txnReqRes.getTxnData();
		//double txnAmount = Utils.stringToDouble(txnData.getDe004_amount());
		double txnAmount = 0.00;
		if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
		{
			DecimalFormat df = new DecimalFormat("0.00");
			txnAmount = Utils.stringToDouble(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
		}
		else
		{
			txnAmount = Utils.stringToDouble(txnReqRes.getTxnData().getDe004_amount());
		}
		
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		double strAblCreditLimit = accountCreation.getStrAvailableCreditLimit().doubleValue();
		
		if(strAblCreditLimit < txnAmount) 
		{
			processResponse.setMessage("Available Credit Limit balance Amount Exceeded."); 
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			txnReqRes.setResponse(processResponse);
		}
		return txnReqRes;
	}

	@Override
	public TxnReqRes validationProcess(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			//txnReqRes = validateTxnLimits(txnReqRes, accountCreation);
			//Added By Pankaj Start
			if("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName))
			{
				TransactionConfig transactionConfig = new TransactionConfig();	
				transactionConfig = externalTransactionHandler.getTierInfoByCustID(accountCreation);				
				transactionConfig = externalTransactionHandler.validateDailyTxnTierLimits(transactionConfig);
				if (!"S0000".equalsIgnoreCase(transactionConfig.getCode())) 
				{
					txnReqRes.getResponse().setMessage(transactionConfig.getMessage());
					return txnReqRes;
				}
			}
			else
			{
				txnReqRes = validateTxnLimits(txnReqRes, accountCreation);		
			}
			//Added By Pankaj End
			if (!"S0000".equalsIgnoreCase(txnReqRes.getResponse().getCode())) 
			{
				return txnReqRes;
			}
			
			if ("C".equalsIgnoreCase(accountCreation.getAccountCategoryType()))
			{
				txnReqRes = validateCreditLimits(txnReqRes, accountCreation);
			}
			else 
			{
				txnReqRes = validateBalance(txnReqRes, accountCreation);
			}			
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During Validation");
			txnReqRes.setResponse(processResponse);
			return txnReqRes; 
		}
		return txnReqRes;
	}

	@Override
	public TxnReqRes updatesAccountMaster(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			//Added changes For nigeria based Start
			if(!"NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
			{
				updatesTxnLimits(txnReqRes, accountCreation);	
			}
			//Added changes For nigeria based End
			if ("C".equalsIgnoreCase(accountCreation.getAccountCategoryType()))
			{
				updatesCreditLimits(txnReqRes, accountCreation);
			}			
			updateAccountBalance(txnReqRes, accountCreation);			
			accountMasterService.updateAccountCreationFields(accountCreation);//Updating Account_Master Table
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During updatesAccountMaster");
		}
		return txnReqRes;
		
	}

	@Override
	public TxnReqRes updatesTxnLimits(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			double txnAmount = 0.00;
			if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
			{
				txnAmount = Utils.stringToDouble(Utils.decimalFormat.format(Double.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
			} 
			else
			{
				txnAmount = Utils.stringToDouble(Utils.decimalFormat.format(Double.valueOf(txnReqRes.getTxnData().getDe004_amount())));
			}
			double strNewDailyLimit = 0d;
			double strNewMonthlylimit = 0d ;
			double strNewYearlyLimit = 0d ;
			if(txnReqRes.getTxnData().getTran_type() != null && txnReqRes.getTxnData().getTran_type().equalsIgnoreCase("DPT"))
			{
				 strNewDailyLimit = accountCreation.getStrAvailableDailyLimit().doubleValue() + txnAmount;
				 strNewMonthlylimit = accountCreation.getStrAvailableMonthlyLimit().doubleValue() + txnAmount; 
				 strNewYearlyLimit = accountCreation.getStrAvailableYearlyLimit().doubleValue() + txnAmount;
				
			}
			else
			{
				 strNewDailyLimit = accountCreation.getStrAvailableDailyLimit().doubleValue() - txnAmount;
				 strNewMonthlylimit =accountCreation.getStrAvailableMonthlyLimit().doubleValue() - txnAmount; 
				 strNewYearlyLimit = accountCreation.getStrAvailableYearlyLimit().doubleValue() - txnAmount;
			}
			accountCreation.setStrAvailableDailyLimit(new BigDecimal(strNewDailyLimit));
			accountCreation.setStrAvailableMonthlyLimit(new BigDecimal(strNewMonthlylimit));
			accountCreation.setStrAvailableYearlyLimit(new BigDecimal(strNewYearlyLimit));
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During updatesTxnLimits");
		}
		return txnReqRes;
	}

	@Override
	public TxnReqRes updatesCreditLimits(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			double updatedAvailableCrdLimit;
			//double txnAmount = Utils.stringToDouble(txnReqRes.getTxnData().getDe004_amount());
			double txnAmount = 0.00;
			if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
			{
				DecimalFormat df = new DecimalFormat("0.00");
				txnAmount = Utils.stringToDouble(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
			}
			else
			{
				txnAmount = Utils.stringToDouble(txnReqRes.getTxnData().getDe004_amount());
			}
			if(txnReqRes.getTxnData().getTran_type() != null && txnReqRes.getTxnData().getTran_type().equalsIgnoreCase("DPT"))
			{
				updatedAvailableCrdLimit = accountCreation.getStrAvailableCreditLimit().doubleValue() + txnAmount;
			}
			else
			{
				updatedAvailableCrdLimit = accountCreation.getStrAvailableCreditLimit().doubleValue() - txnAmount;
			}
			accountCreation.setStrAvailableCreditLimit(new BigDecimal(updatedAvailableCrdLimit));
			
			//accountMasterService.updateCreditLimitValues(accountCreation);
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During updatesCreditLimits"); 
		}
		return txnReqRes;
	}

	@Override
	public TxnReqRes addProcess(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			addAccountStatmentEntry(txnReqRes, accountCreation);
			
			if ("C".equalsIgnoreCase(accountCreation.getAccountCategoryType()))
			{
				addCreditCardTxns(txnReqRes, accountCreation);
			}
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error During addProcess");
		}
		return txnReqRes;
	}
	
	public  TxnReqRes updategracePeriodDate(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			accountMasterService.updategracePeriodDate(accountCreation);
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			txnReqRes.setResponse(processResponse);
			return txnReqRes; 
		}
		
		return txnReqRes;
	}
	
	public TxnReqRes updateTotalOutstanding(TxnReqRes txnReqRes, AccountCreation accountCreation)
	{
		ProcessWebResponse processResponse = txnReqRes.getResponse();
		try
		{
			//double txnAmount = Utils.stringToDouble(txnReqRes.getTxnData().getDe004_amount());
			double txnAmount = 0.00;
			if (txnReqRes.getTxnData().getDe022_pos_entry_mode()!=null && txnReqRes.getTxnData().getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
			{
				DecimalFormat df = new DecimalFormat("0.00");
				txnAmount = Utils.stringToDouble(df.format(Long.valueOf(txnReqRes.getTxnData().getDe004_amount()) / 100.00));
			} 
			else
			{
				txnAmount = Utils.stringToDouble(txnReqRes.getTxnData().getDe004_amount());
			}
			double strNewOutSatndingCreditLimit;
			if(txnReqRes.getTxnData().getTran_type() != null && txnReqRes.getTxnData().getTran_type().equalsIgnoreCase("DPT"))
			{
				strNewOutSatndingCreditLimit = accountCreation.getStrTotalOutstandingBal().doubleValue() + txnAmount;
			}
			else
			{
				 strNewOutSatndingCreditLimit = accountCreation.getStrTotalOutstandingBal().doubleValue() - txnAmount;
			}
			
			AccountCreation accountCretion = new AccountCreation();
			accountCretion.setStrTotalOutstandingBal(new BigDecimal(strNewOutSatndingCreditLimit));
			accountCretion.setStrAccountNumber(accountCreation.getStrAccountNumber());
			
			accountMasterService.updateTotalOutstanding(accountCreation);
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			txnReqRes.setResponse(processResponse);
			return txnReqRes; 
		}
		return txnReqRes;
	}
	@Override
	public TxnReqRes viewAccountMasterDetails(TxnData txnData) {
		// TODO Auto-generated method stub
		return null;
	}
	//Added by Sunny Soni for getting TransactionConfig instance Start
	private TransactionConfig getTransactionConfigInstance(TxnReqRes txnReqRes, TransactionConfig transactionConfig) 
	{
		TxnData txnData = txnReqRes.getTxnData();
		transactionConfig.setAccountTranType(txnData.getTran_type().trim());
		transactionConfig.setTxnId(String.valueOf(txnData.getTxn_id()));
		
		//POS Transaction Changes Start
		if (txnData.getDe022_pos_entry_mode().equalsIgnoreCase("810")) 
		{
			transactionConfig.setTxnAmount(Utils.decimalFormat.format(Double.valueOf(txnData.getDe004_amount()) / 100.00));
		} 
		else
		{
			transactionConfig.setTxnAmount(Utils.decimalFormat.format(Double.valueOf(txnData.getDe004_amount())));
		}
		//POS Transaction Changes End
		
		transactionConfig.setParticipantId(String.valueOf(txnData.getParticipant_id()));
		transactionConfig.setGlTranType(txnData.getTran_type().trim());
		
		transactionConfig.setMcc(txnData.getDe018_mcc());
		transactionConfig.setStrMti(txnReqRes.getHeader().getMti());		
		transactionConfig.setRrn(txnData.getDe037_rrn());
		transactionConfig.setTid(txnData.getDe041_terminal_id());
		transactionConfig.setStan(txnData.getDe011_stan());
		transactionConfig.setMid(txnData.getDe042_mid());
		transactionConfig.setProcessingCode(txnData.getDe003_processing_code());
		
		return transactionConfig;
	}
	//Added by Sunny Soni for getting TransactionConfig instance End
}
