package ams.cms.services.impl;

import java.math.BigDecimal;
import java.sql.Time;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import ams.cms.api.handler.MiddleWareHandler;
import ams.cms.api.model.MiddleWareBankRequestModel;
import ams.cms.config.TransactionConfig;
import ams.cms.dao.AccountStatementDao;
import ams.cms.dao.AccountTypeMasterDao;
import ams.cms.dao.ControlAccountTallyDetailsDao;
import ams.cms.dao.GLAccountStatementDao;
import ams.cms.dao.GLAccountTypeMasterDao;
import ams.cms.dao.TallyReportGenerationDao;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTypeBalanceDetails;
import ams.cms.model.AccountTypeData;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.ControlAccountTallyDetails;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.PreviousStatus;
import ams.cms.model.PullAccountModel;
import ams.cms.model.SummaryModel;
import ams.cms.model.TallyControlAccount;
import ams.cms.model.TallyDetails;
import ams.cms.model.TallyReportGeneration;
import ams.cms.model.TallyUntallyDetails;
import ams.cms.services.BankDetailsInfoService;
import ams.cms.services.GLAccountCreationService;
import ams.cms.services.PullAccountService;
import ams.cms.services.TallySystemService;
import ams.cms.util.Constants;
import ams.cms.util.ProcessResponse;
import ams.cms.utility.MiddleWareRequestModel;
import ams.cms.utility.Utils;


@Service
@Component("TallySystemService")
public class TallySystemServiceImpl implements TallySystemService 
{

	@Autowired
	private AccountStatementDao accountStatementDao; 
	
	@Autowired
	private GLAccountStatementDao glAccountStatementDao;
	
	@Autowired
	private GLAccountCreationService glAccountCreationService;
	
	@Autowired
	private GLAccountTypeMasterDao glAccountTypeMasterDao;
	
	@Autowired
	private TallyReportGenerationDao tallyReportGenerationDao;
	
	@Autowired
	private ControlAccountTallyDetailsDao controlAccountTallyDetailsDao;
	
	@Autowired
	private AccountTypeMasterDao accountTypeMasterDao;
	
	@Autowired
	private BankDetailsInfoService bankDetailsInfoService;
	
	@Autowired
	private PullAccountService pullAccountService;
	
	@Autowired
	private MiddleWareHandler middleWareHandler;

	public <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) 
	{
			Set<Object> seen = new HashSet<>();
		    return t -> seen.add(keyExtractor.apply(t));
	}
	
	DecimalFormat formatter = new DecimalFormat("#,##,##,##,##,##,##,##0.00");
	SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
	
	
	@Override
	public ProcessResponse getSummaryDetailsBasedOnDate(SummaryModel summaryModel) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		SummaryModel summaryModelData = new SummaryModel();
		
		summaryModelData.setStartDate(summaryModel.getStartDate());
		summaryModelData.setEndDate(summaryModel.getEndDate());
		
		//Getting Control Account Blance
		Double controlAccountBalanceFormat = 0.00;
		String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
		if(strControlAccountBalance != null) 
		{
			controlAccountBalanceFormat = Double.parseDouble(strControlAccountBalance);
		summaryModelData.setControlAccountBlance(formatter.format(controlAccountBalanceFormat)); 
		
		//get PollAccountBlance Amt
		TransactionConfig transactionConfig = new TransactionConfig();
		summaryModelData.setPoolAccountBlance(null);
		
		//3 = get Account statement Details based on Date And Type Will Be CREDIT And DEBIT
		AccountStatement accountStatement = new AccountStatement();
		accountStatement.setFromDate(summaryModel.getStartDate());
		accountStatement.setToDate(summaryModel.getEndDate());
		List<AccountStatement> accountStatementsWithModeAsCredit = accountStatementDao.getAccountStatementListByDates(accountStatement);
		
		if(accountStatementsWithModeAsCredit.size()>0 && accountStatementsWithModeAsCredit!= null) 
		{
			AccountTypeData accountTypeData = new AccountTypeData(); 
			List<TallyDetails> finalTallyDetailsList = new ArrayList<>();
			
			//Group all Data By Account Type Wise
			Map<String, List<AccountStatement>> accountStatementForCredit = accountStatementsWithModeAsCredit.stream().collect(Collectors.groupingBy(AccountStatement::getStrAccountType));	
			accountStatementForCredit.forEach((accountType,v) -> {
				List<AccountStatement> accountStatementList = accountStatementForCredit.get(accountType);
				TallyDetails tallyDetails = new TallyDetails();
				
				//sort the data based On Credit And Debit 
				List<AccountStatement> creditList = accountStatementList.stream().filter(a -> a.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)).collect(Collectors.toList());
				List<AccountStatement> debitList = accountStatementList.stream().filter(a -> a.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)).collect(Collectors.toList());
				
				//get descrption based on account type
				AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
				accountTypeMaster.setStrAccountType(accountType);
				List<AccountTypeMaster> description = accountTypeMasterDao.getAccountDescription(accountTypeMaster);
		      	//change to Query
				double creditNoOfTxnDoubleAmt ;
				double debitNoOfTxnDoubleAmt;
				//change not to hit database again if size is there then only
				AccountStatement accountStatementObj = new AccountStatement();
				accountStatementObj.setFromDate(summaryModel.getStartDate());
				accountStatementObj.setToDate(summaryModel.getEndDate());
				accountStatementObj.setStrTranMode(Constants.CREDIT);
				accountStatementObj.setStrAccountType(accountType);
				String creditNoOfTxnAmt = accountStatementDao.getAccountStatementListAmt(accountStatementObj);
				if(creditNoOfTxnAmt != null) 
				{
				 creditNoOfTxnDoubleAmt = Double.parseDouble(creditNoOfTxnAmt);
				}
				else 
				{
				 creditNoOfTxnDoubleAmt = 0.00;
				}
				accountStatementObj.setStrTranMode(Constants.DEBIT);
				accountStatementObj.setStrAccountType(accountType);
				String debitNoOfTxnAmt = accountStatementDao.getAccountStatementListAmt(accountStatementObj);
				if(debitNoOfTxnAmt != null) 
				{
					 debitNoOfTxnDoubleAmt = Double.parseDouble(debitNoOfTxnAmt);
				}
				else
				{
					 debitNoOfTxnDoubleAmt = 0.00;			
				}
				
					  tallyDetails.setAccountType(accountType +" - "+description.get(0).getStrDescription());
					  tallyDetails.setCreditNoOfTxn(String.valueOf(creditList.size()));
					  tallyDetails.setCreditNoOfTxnAmt(formatter.format(creditNoOfTxnDoubleAmt));
					  tallyDetails.setDebitNoOfTxn(String.valueOf(debitList.size()));
					  tallyDetails.setDebitNoOfTxnAmt(formatter.format(debitNoOfTxnDoubleAmt));
					  finalTallyDetailsList.add(tallyDetails);
					});
					
		     Integer  totalCreditNoOfTxn =  finalTallyDetailsList.stream().map(x -> x.getCreditNoOfTxn()).mapToInt(s -> Integer.parseInt(s)).sum();      
		     double totalCreditNoOfTxnAmt = finalTallyDetailsList.stream().map(s  -> s.getCreditNoOfTxnAmt().replace(",", "")).mapToDouble( s -> Double.parseDouble(s) ).sum();
		     Integer  totalDebitNoOfTxn =  finalTallyDetailsList.stream().map(x -> x.getDebitNoOfTxn()).mapToInt(s -> Integer.parseInt(s)).sum();
		     double totalDebitNoOfTxnAmt = finalTallyDetailsList.stream().map(s  -> s.getDebitNoOfTxnAmt().replace(",", "")).mapToDouble( s -> Double.parseDouble( s ) ).sum();  
			
			 accountTypeData.setTallydetails(finalTallyDetailsList);
			 accountTypeData.setTotalCreditNoOfTxn(String.valueOf(totalCreditNoOfTxn));
			 accountTypeData.setTotalCreditNoOfTxnAmt(formatter.format(totalCreditNoOfTxnAmt));
			 accountTypeData.setTotalDebitNoOfTxn(String.valueOf(totalDebitNoOfTxn));
			 accountTypeData.setTotalDebitNoOfTxnAmt(formatter.format(totalDebitNoOfTxnAmt));
			 summaryModelData.setAccountTypeWiseList(accountTypeData);
			}
		
		//get All  Gl Statement Based on C/D 
		GLAccountStatement glAccountStatement = new GLAccountStatement();
		glAccountStatement.setFromDate(summaryModel.getStartDate());
		glAccountStatement.setToDate(summaryModel.getEndDate());
		List<GLAccountStatement> glAccountStatements = glAccountStatementDao.getGlDetailsBasedOnDateAndAccountType(glAccountStatement);
		if(glAccountStatements.size() >0)
		{
			AccountTypeData accountTypeData = new AccountTypeData(); 
			List<TallyDetails> finalTallyDetailsList = new ArrayList<>();
			
			//sort the Data Based On Gl Account Type
			Map<String, List<GLAccountStatement>> glAccountStatementForCredit = glAccountStatements.stream().collect(Collectors.groupingBy(GLAccountStatement::getStrGLAccountType));	
			glAccountStatementForCredit.forEach((accountType,v) -> {
				
				//get descrption based on account type
				GLAccountTypeMaster glAccountTypeMaster = new GLAccountTypeMaster();
				glAccountTypeMaster.setStrGLAccountType(accountType);
				//getSingleGLAccountTypeMasterObj
				GLAccountTypeMaster description = glAccountTypeMasterDao.getSingleGLAccountTypeMasterObj(glAccountTypeMaster);
			
				List<GLAccountStatement> glAccountStatementList = glAccountStatementForCredit.get(accountType);
				TallyDetails tallyDetails = new TallyDetails();
				
				//sort the data based On Credit And Debit 
				List<GLAccountStatement> glCreditList = glAccountStatementList.stream().filter(a -> a.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)).collect(Collectors.toList());
				List<GLAccountStatement> glDebitList = glAccountStatementList.stream().filter(a -> a.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)).collect(Collectors.toList());
				//change to Query
				double creditNoOfTxnDoubleAmt ;
				double debitNoOfTxnDoubleAmt;
				GLAccountStatement glAccountStatementObj = new GLAccountStatement();
				glAccountStatementObj.setFromDate(summaryModel.getStartDate());
				glAccountStatementObj.setToDate(summaryModel.getEndDate());
				if(glCreditList.size()>0) 
				{
					glAccountStatementObj.setStrTranMode(Constants.CREDIT);
					glAccountStatementObj.setStrGLAccountType(accountType);
					String creditNoOfTxnAmt = glAccountStatementDao.getGlAccountStatementListAmt(glAccountStatementObj);
					if(creditNoOfTxnAmt != null) 
					{
						creditNoOfTxnDoubleAmt = Double.parseDouble(creditNoOfTxnAmt);
					}
					else 
					{
						 creditNoOfTxnDoubleAmt = 0.00;
					}
					
				}
				else 
				{
					 creditNoOfTxnDoubleAmt = 0.00;
				}
				
				if(glDebitList.size()>0) 
				{
					glAccountStatementObj.setStrTranMode(Constants.DEBIT);
					glAccountStatementObj.setStrGLAccountType(accountType);
					String debitNoOfTxnAmt = glAccountStatementDao.getGlAccountStatementListAmt(glAccountStatementObj);
					if(debitNoOfTxnAmt != null) 
					{
						debitNoOfTxnDoubleAmt = Double.parseDouble(debitNoOfTxnAmt);
					}
					else 
					{
						debitNoOfTxnDoubleAmt = 0.00;	
					}
				}
				else 
				{
					debitNoOfTxnDoubleAmt = 0.00;	
				}
				
					  tallyDetails.setAccountType(accountType +" - "+description.getStrGLAccountDescription());
					  tallyDetails.setCreditNoOfTxn(String.valueOf(glCreditList.size()));
					  tallyDetails.setCreditNoOfTxnAmt(formatter.format(creditNoOfTxnDoubleAmt));
					  tallyDetails.setDebitNoOfTxn(String.valueOf(glDebitList.size()));
					  tallyDetails.setDebitNoOfTxnAmt(formatter.format(debitNoOfTxnDoubleAmt));
					  finalTallyDetailsList.add(tallyDetails);
					});
			
				Integer  totalCreditNoOfTxn =  finalTallyDetailsList.stream().map(x -> x.getCreditNoOfTxn()).mapToInt(s -> Integer.parseInt(s)).sum(); 
				double totalCreditNoOfTxnAmt = finalTallyDetailsList.stream().map(s  -> s.getCreditNoOfTxnAmt().replace(",", "")).mapToDouble( s -> Double.parseDouble( s ) ).sum();    
				Integer  totalDebitNoOfTxn =  finalTallyDetailsList.stream().map(x -> x.getDebitNoOfTxn()).mapToInt(s -> Integer.parseInt(s)).sum();
				double totalDebitNoOfTxnAmt = finalTallyDetailsList.stream().map(s  -> s.getDebitNoOfTxnAmt().replace(",", "")).mapToDouble( s -> Double.parseDouble( s) ).sum();
				
			 accountTypeData.setTallydetails(finalTallyDetailsList);
			 accountTypeData.setTotalCreditNoOfTxn(String.valueOf(totalCreditNoOfTxn));
			 accountTypeData.setTotalCreditNoOfTxnAmt(formatter.format(totalCreditNoOfTxnAmt));
			 accountTypeData.setTotalDebitNoOfTxn(String.valueOf(totalDebitNoOfTxn));
			 accountTypeData.setTotalDebitNoOfTxnAmt(formatter.format(totalDebitNoOfTxnAmt));
			 summaryModelData.setGlAccountTypeWiseList(accountTypeData);
			}
		
		if(glAccountStatements.size()==0 && accountStatementsWithModeAsCredit.size()==0) {
			processResponse.setCode("E0000");
			processResponse.setMessage("No Transaction Available");
			return processResponse;
		}
		
		String accountTypeDebitAmt = "0.00";
		String glAccountTypeDebitAmt = "0.00";
		String accountTypeCreditAmt = "0.00";
		String glAccountTypeCreditAmt = "0.00";
		AccountTypeData totalAccountTypeData = summaryModelData.getAccountTypeWiseList();
		if(totalAccountTypeData != null) 
		{
			accountTypeDebitAmt = totalAccountTypeData.getTotalDebitNoOfTxnAmt();
			accountTypeCreditAmt = totalAccountTypeData.getTotalCreditNoOfTxnAmt();

		}
		AccountTypeData totalGlAccountTypeData = summaryModelData.getGlAccountTypeWiseList();
		if(totalGlAccountTypeData != null) 
		{
			glAccountTypeDebitAmt = totalGlAccountTypeData.getTotalDebitNoOfTxnAmt();
			glAccountTypeCreditAmt = totalGlAccountTypeData.getTotalCreditNoOfTxnAmt();
			
		}
		String status = null;
		double totalDebit = 0.00 ;
		double totalCredit = 0.00;
		 totalDebit = (Double.parseDouble(accountTypeDebitAmt.replace(",", ""))) + (Double.parseDouble(glAccountTypeDebitAmt.replace(",", "")))  ;
		 totalCredit =(Double.parseDouble(accountTypeCreditAmt.replace(",", ""))) + (Double.parseDouble(glAccountTypeCreditAmt.replace(",", "")))  ;
			if(totalDebit==totalCredit) 
			{
				status = Constants.TAILED;
			}
			else 
			{
				status = Constants.UNTAILED;
			}	
		
		summaryModelData.setTotalCredit(formatter.format(totalCredit));
		summaryModelData.setTotalDebit(formatter.format(totalDebit));
		summaryModelData.setStatus(status);
		
		processResponse.setCode("S0000");
		processResponse.setMessage("Data Fetch Scussefully");
		processResponse.setSummaryModel(summaryModelData);	
		}
		else 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Control Account Balance Not Found");
		}
		return processResponse;
	}

	@Override
	public ProcessResponse getTallyUntallyDetailsBasedOnTxn(SummaryModel summaryModel)
	{
		ProcessResponse processResponse = new ProcessResponse();
        List<TallyUntallyDetails> finalTallyUntallyDetails 	= new ArrayList<>();	
   
		//get all Account Statement 
		AccountStatement accountStatement = new AccountStatement();
		accountStatement.setFromDate(summaryModel.getStartDate());
		accountStatement.setToDate(summaryModel.getEndDate());
		List<AccountStatement> accountStatementsWithModeAsCreditAndDebit = accountStatementDao.getAccountStatementListByDates(accountStatement);
	
		if(accountStatementsWithModeAsCreditAndDebit.size()>0) 
		{
		
			List<AccountStatement> distinctAccountStatementList = accountStatementsWithModeAsCreditAndDebit.stream().filter(distinctByKey(p -> p.getStrTransactionID())).collect(Collectors.toList());
			
			distinctAccountStatementList.forEach( accountStatementData -> {
			
				String txnType = accountStatementData.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)?Constants.DEBIT:Constants.CREDIT;
				
				//1 chek in same table with same txn if and diffrent mode
				Optional<AccountStatement> accountStatementDataObj = accountStatementsWithModeAsCreditAndDebit.stream().filter(e -> e.getStrTransactionID().equalsIgnoreCase(accountStatementData.getStrTransactionID()) && e.getStrTranMode().equalsIgnoreCase(txnType)).findFirst();
				if(accountStatementDataObj.isPresent()) 
				{
	
					AccountStatement accountStatementObj = accountStatementDataObj.get();
					AccountStatement accountStatementObj2 = accountStatementData;
					
					//convert string to float and then round off it 
				    double accountTypeDoubleCreditTxnAmt = accountStatementObj2.getStrTransactionAmount().doubleValue();    
					double accountTypeDoubleDebitTxnAmt = accountStatementObj.getStrTransactionAmount().doubleValue(); 
					
					// if found then create object
					TallyUntallyDetails tallyUntallyDetails = new TallyUntallyDetails();
					tallyUntallyDetails.setCreditaccountno(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)?accountStatementObj2.getStrAccountNumber():accountStatementObj.getStrAccountNumber());
					tallyUntallyDetails.setCreditaccounttype(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)?accountStatementObj2.getStrAccountType():accountStatementObj.getStrAccountType());
					tallyUntallyDetails.setCreditamount(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)?formatter.format(accountTypeDoubleCreditTxnAmt):formatter.format(accountTypeDoubleDebitTxnAmt));
					tallyUntallyDetails.setDateoftxn(accountStatementObj2.getStrTxnDate());
					tallyUntallyDetails.setDebitaccountno(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)?accountStatementObj2.getStrAccountNumber():accountStatementObj.getStrAccountNumber());
					tallyUntallyDetails.setDebitamount(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)?formatter.format(accountTypeDoubleCreditTxnAmt):formatter.format(accountTypeDoubleDebitTxnAmt));
					tallyUntallyDetails.setTimeoftxn(accountStatementObj2.getStrTxnTime());
					tallyUntallyDetails.setDebitaccounttype(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)?accountStatementObj2.getStrAccountType():accountStatementObj.getStrAccountType());
					tallyUntallyDetails.setTxnid(accountStatementObj2.getStrTransactionID());
					finalTallyUntallyDetails.add(tallyUntallyDetails);
				}
				else 
				{
					//get All ThirdParty Gl Account Statement 
					GLAccountStatement glAccountStatement = new GLAccountStatement();
					glAccountStatement.setFromDate(summaryModel.getStartDate());
					glAccountStatement.setToDate(summaryModel.getEndDate());
					List<GLAccountStatement> glAccountStatements = glAccountStatementDao.getGlDetailsBasedOnDateAndAccountType(glAccountStatement);
			
					//serch in gl account master
					Optional<GLAccountStatement> glAccountStatementDataObj  = glAccountStatements.stream().filter(e -> e.getStrTxnId().equalsIgnoreCase(accountStatementData.getStrTransactionID()) && e.getStrTranMode().equalsIgnoreCase(txnType) && !(e.getStrGLAccountType().equalsIgnoreCase("CTR"))).findFirst();
				    if(glAccountStatementDataObj.isPresent()) 
				    {
				    	
				    	GLAccountStatement glaccountStatementObj = glAccountStatementDataObj.get();
				    	AccountStatement accountStatementObj2 = accountStatementData;
				    	double accountTypeDoubleCreditTxnAmt = accountStatementObj2.getStrTransactionAmount().doubleValue();    
						double accountTypeDoubleDebitTxnAmt = glaccountStatementObj.getStrAmount().doubleValue(); 
								
				    	// if found then create object
						TallyUntallyDetails tallyUntallyDetails = new TallyUntallyDetails();
						tallyUntallyDetails.setCreditaccountno(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)?accountStatementObj2.getStrAccountNumber():glaccountStatementObj.getStrAccountNumber());
						tallyUntallyDetails.setCreditaccounttype(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)?accountStatementObj2.getStrAccountType():glaccountStatementObj.getStrGLAccountType());
						tallyUntallyDetails.setCreditamount(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.CREDIT)?formatter.format(accountTypeDoubleCreditTxnAmt):formatter.format(accountTypeDoubleDebitTxnAmt));
						tallyUntallyDetails.setDateoftxn(accountStatementObj2.getStrTxnDate());
						tallyUntallyDetails.setDebitaccountno(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)?accountStatementObj2.getStrAccountNumber():glaccountStatementObj.getStrAccountNumber());
						tallyUntallyDetails.setDebitamount(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)?formatter.format(accountTypeDoubleCreditTxnAmt):formatter.format(accountTypeDoubleDebitTxnAmt));
						tallyUntallyDetails.setTimeoftxn(accountStatementObj2.getStrTxnTime());
						tallyUntallyDetails.setDebitaccounttype(accountStatementObj2.getStrTranMode().equalsIgnoreCase(Constants.DEBIT)?accountStatementObj2.getStrAccountType():glaccountStatementObj.getStrGLAccountType());
						tallyUntallyDetails.setTxnid(accountStatementObj2.getStrTransactionID());
						finalTallyUntallyDetails.add(tallyUntallyDetails);
				    }
				}
			
			});
			processResponse.setCode("S0000");
			processResponse.setMessage("Data Fetch Scussefully");
			processResponse.setTallyUntallyDetails(finalTallyUntallyDetails);
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("No Account Statements Found");
			
		}
		return processResponse;
	}

	
	@Override
	public ProcessResponse getTallyControlAccount() 
	{
		ProcessResponse processResponse =  new ProcessResponse();
		List<AccountTypeBalanceDetails> accountTypeList = new ArrayList<>();
		List<AccountTypeBalanceDetails> glAccountTypeList = new ArrayList<>();
		TallyControlAccount tallyControlAccount = new TallyControlAccount();
		String poolAccountBlance = null ;
		
		//2 . we have to get control Account Blance 
		String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
		if(strControlAccountBalance != null) 
		{
		
		//3. we have to get Pool Account Blance 
			 MiddleWareRequestModel middleWareRequestModel = new MiddleWareRequestModel();
				
			MiddleWareBankRequestModel middleBankRequestModel = new MiddleWareBankRequestModel();
			middleBankRequestModel.setParticipantId("6");
			MiddleWareBankRequestModel middleWareAppInfoData = bankDetailsInfoService.getRequestDataForBank(middleBankRequestModel); //Get middleware_app_info appId, auditId
			if(middleWareAppInfoData != null) 
			{
				
				middleWareRequestModel.setAppId(middleWareAppInfoData.getAppId());
				middleWareRequestModel.setAuditId(middleWareAppInfoData.getAuditId());
				middleWareRequestModel.setChannelCode(middleWareAppInfoData.getChannelCode());
				middleWareRequestModel.setMiddleWareAppInfoData(middleWareAppInfoData);				
					
				//Get Pool Account Info  And Set in Transaction Config 
				PullAccountModel pullAccountModel = new PullAccountModel();
				pullAccountModel.setStrPoolAccountBankCode("044");
				 
				//Getting middleware_app_info data from database
				PullAccountModel pullAccountModelObj= pullAccountService.getPullAccountModelByBankCode(pullAccountModel);		
				if(pullAccountModelObj != null) 
				{	
					TransactionConfig transactionConfig = new TransactionConfig();
					transactionConfig.setCode("S0000");
					transactionConfig.setMiddleWareRequestModel(middleWareRequestModel);
					transactionConfig.setPullAccountModel(pullAccountModelObj);
							
					transactionConfig = middleWareHandler.getPullAccountInformation(transactionConfig);
					
					if(transactionConfig != null && "S0000".equalsIgnoreCase(transactionConfig.getCode()) )
					{
						poolAccountBlance = transactionConfig.getPoolAccountBalanceInfo().getAvailableBalance();
					}	
				}			
			}
			
					
			
		//4. we have to get Account Type Wise Blance 
		List<GLAccountTypeMaster> accountTypeBlance = glAccountTypeMasterDao.getAccountTypeTypeWiseBlance();
		if(accountTypeBlance != null) 
		{
			double totalAccountTypeBalance = 0 ;
			for(GLAccountTypeMaster accountType: accountTypeBlance) 
			{
				double balance = accountType.getStrClosingBalance().doubleValue();
				totalAccountTypeBalance = totalAccountTypeBalance + balance;
				AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
				accountTypeBalanceDetails.setAccountType(accountType.getStrGLAccountType());
				accountTypeBalanceDetails.setBlance(formatter.format(balance));
				accountTypeList.add(accountTypeBalanceDetails);
			}
			
		//5. we have to get Gl Account Type Wise Blance 
		List<GLAccountTypeMaster> glAccountTypeBlance = glAccountTypeMasterDao.getGlAccountTypeTypeWiseBlance();
		if(glAccountTypeBlance != null) 
		{
			double totalGlBalance = 0 ;	
			for(GLAccountTypeMaster glAccountType: glAccountTypeBlance) 
			{
				double balance = glAccountType.getStrClosingBalance().doubleValue();
				totalGlBalance = totalGlBalance + balance;
				AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
				accountTypeBalanceDetails.setAccountType(glAccountType.getStrGLAccountType());
				accountTypeBalanceDetails.setBlance(formatter.format(balance));
				glAccountTypeList.add(accountTypeBalanceDetails);
				
			}
		//view it 
		tallyControlAccount.setAccountTypeBlance(accountTypeList);
		tallyControlAccount.setControlAccountBlance(strControlAccountBalance);
		tallyControlAccount.setGlAccountTypeWiseBlance(glAccountTypeList);
		tallyControlAccount.setPoolAccountBlance(poolAccountBlance);
		tallyControlAccount.setGlAccountTypeWiseBlanceTotal(formatter.format(totalGlBalance));
		tallyControlAccount.setAccountTypeBlanceTotal(formatter.format(totalAccountTypeBalance));
		
		//6 .save the data in table 
		TallyReportGeneration tallyReportGeneration = new TallyReportGeneration();
		tallyReportGeneration.setDateOfGeneration(Utils.getCurrentDate());
		tallyReportGeneration.setTimeOfGeneration(Utils.getCurrentSqlTime());
		tallyReportGeneration.setAccountTypeTotalBalance(Utils.stringToBigDecimal(formatter.format(totalAccountTypeBalance)));	
		tallyReportGeneration.setControlAccountBalance(Utils.stringToBigDecimal(strControlAccountBalance));
		tallyReportGeneration.setGlAccountTypeTotalBalance(Utils.stringToBigDecimal(formatter.format(totalGlBalance)));
		tallyReportGeneration.setPoolAccountBalance(Utils.stringToBigDecimal(poolAccountBlance));
		//save the data in TallyReport 
		tallyReportGenerationDao.save(tallyReportGeneration);
		
		processResponse.setCode("E0000");
		processResponse.setMessage("Data Fetch Scussefully");	
		processResponse.setTallyControlAccount(tallyControlAccount);
		
		}
		 else
		  {  
			processResponse.setCode("E0000");
			processResponse.setMessage("Gl Account Type  Blance Not Found");	
		}
		 }
		 else 
		 {
				processResponse.setCode("E0000");
				processResponse.setMessage("Account Type  Blance Not Found");	
		  }		
		}
		else 
		{
			processResponse.setCode("E0000");
			processResponse.setMessage("Control Account Blance Not Found");
		}
		return processResponse;
	}

	@Override
	public ProcessResponse getControlAccountTallyDetails(ControlAccountTallyDetails tallyReportGeneration) throws ParseException 
	{
		
		ProcessResponse processResponse = new ProcessResponse(); 
		List<TallyControlAccount> finalTallyControlAccountList = new ArrayList<>();
		List<AccountTypeBalanceDetails> accountTypeList = new ArrayList<>();
		List<AccountTypeBalanceDetails> glAccountTypeList = new ArrayList<>();

		
	    
	    
	    
		//1 check the date it is there or not 
		if(tallyReportGeneration.getDate() != null    ) {
			
			  
		
		// get data from the database one time with date 
		List<ControlAccountTallyDetails> controlAccountTallyDetailsListBasedOnDate = controlAccountTallyDetailsDao.controlAccountTallyDetailsList(tallyReportGeneration);
		List<PreviousStatus> pStatus = new ArrayList<>();
					
			//check the time it is there or not 
			if(tallyReportGeneration.getTime() != null) 
			{
				
				//1 hit direct from database with date and time and get the data 
				if(controlAccountTallyDetailsListBasedOnDate.size()>0) 
				{
					String inputDate = tallyReportGeneration.getDate() + " 00:00:00.0";
					String inputTime = tallyReportGeneration.getTime();
					
					List<ControlAccountTallyDetails> controlAccountTallyDetailsList = new ArrayList<>();
					
					controlAccountTallyDetailsListBasedOnDate.forEach(i ->
					{
						String genDate = String.valueOf(i.getDateOfGeneration());
						String genTime = String.valueOf(i.getTimeOfGeneration());
						if(genDate.equalsIgnoreCase(inputDate) && genTime.equalsIgnoreCase(inputTime) ) {
							controlAccountTallyDetailsList.add(i);
						}
					});
					
					//group by time 
					Map<Time, List<ControlAccountTallyDetails>> accountStatementForCredit = controlAccountTallyDetailsListBasedOnDate.stream().collect(Collectors.groupingBy(ControlAccountTallyDetails::getTimeOfGeneration));	
					
					accountStatementForCredit.forEach((accountType,v) -> {
						System.out.println("---Key->>>>"+accountType+"----------Value-->>>>"+v.size()+"-----");
						PreviousStatus previousStatusObj = new PreviousStatus();
						previousStatusObj.setDate(String.valueOf(simpleDateFormat.format(v.get(0).getDateOfGeneration())));
						previousStatusObj.setTime(String.valueOf(accountType));
						pStatus.add(previousStatusObj);
						
					});
				
					//call common api to view the data
					processResponse = ControlTallyReport(controlAccountTallyDetailsList,pStatus);
					
				}else {
					processResponse.setCode("E0000");
					processResponse.setMessage("No Records Found");
				}
	
				
			}else {
				
				String currentDateformat = simpleDateFormat.format(Utils.getCurrentDate());
			    Date currentDate = 	simpleDateFormat.parse(currentDateformat);
			    
			    Date dDate = simpleDateFormat.parse(tallyReportGeneration.getDate());
			    String userDateFormat = simpleDateFormat.format(dDate);
			    Date userDate = simpleDateFormat.parse(userDateFormat);
				
			    
			  //only date is there then 
				if(controlAccountTallyDetailsListBasedOnDate.size()>0) 
				{
			
                Map<Time, List<ControlAccountTallyDetails>> accountStatementForCredit = controlAccountTallyDetailsListBasedOnDate.stream().collect(Collectors.groupingBy(ControlAccountTallyDetails::getTimeOfGeneration));	
					accountStatementForCredit.forEach((accountType,v) -> {
						PreviousStatus previousStatusObj = new PreviousStatus();
						previousStatusObj.setDate(String.valueOf(simpleDateFormat.format(v.get(0).getDateOfGeneration())));
						previousStatusObj.setTime(String.valueOf(accountType));
						pStatus.add(previousStatusObj);
						
					});
				}
			    
				//if it is previous date then dont save it only view it previous status and return it 
				if(userDate.equals(currentDate)) {
				
				double totalAccountTypeBalance = 0.00 ;
				double totalGlBalance = 0.00 ;	
				
				//2 . we have to get control Account Balance 
				String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
				if(strControlAccountBalance != null) 
				{
				
				//3. we have to get Pool Account Balance 
				String poolAccountBlance = null;
				
				 MiddleWareRequestModel middleWareRequestModel = new MiddleWareRequestModel();
					
					MiddleWareBankRequestModel middleBankRequestModel = new MiddleWareBankRequestModel();
					middleBankRequestModel.setParticipantId("6");
					MiddleWareBankRequestModel middleWareAppInfoData = bankDetailsInfoService.getRequestDataForBank(middleBankRequestModel); //Get middleware_app_info appId, auditId
					if(middleWareAppInfoData != null) 
					{				
						middleWareRequestModel.setAppId(middleWareAppInfoData.getAppId());
						middleWareRequestModel.setAuditId(middleWareAppInfoData.getAuditId());
						middleWareRequestModel.setChannelCode(middleWareAppInfoData.getChannelCode());
						middleWareRequestModel.setMiddleWareAppInfoData(middleWareAppInfoData);				
							
						//Get Pool Account Info  And Set in Transaction Config 
						PullAccountModel pullAccountModel = new PullAccountModel();
						pullAccountModel.setStrPoolAccountBankCode("044");
						 
						//Getting middleware_app_info data from database
						PullAccountModel pullAccountModelObj= pullAccountService.getPullAccountModelByBankCode(pullAccountModel);		
						if(pullAccountModelObj != null) 
						{
							
							TransactionConfig transactionConfig = new TransactionConfig();
							transactionConfig.setCode("S0000");
							transactionConfig.setMiddleWareRequestModel(middleWareRequestModel);
							transactionConfig.setPullAccountModel(pullAccountModelObj);
									
							transactionConfig = middleWareHandler.getPullAccountInformation(transactionConfig);
							
							if(transactionConfig != null && "S0000".equalsIgnoreCase(transactionConfig.getCode()) ) {
								poolAccountBlance = transactionConfig.getPoolAccountBalanceInfo().getAvailableBalance();
							}
							
						}			
					}
					
				
				
			
				//4. we have to get Account Type Wise Balance 
				List<GLAccountTypeMaster> accountTypeBlance = glAccountTypeMasterDao.getAccountTypeTypeWiseBlance();
				if(accountTypeBlance.size()>0) 
				{			
					for(GLAccountTypeMaster accountType: accountTypeBlance)
					{
						double balance = accountType.getStrClosingBalance().doubleValue();
						totalAccountTypeBalance = totalAccountTypeBalance + balance;
						AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
						accountTypeBalanceDetails.setAccountType(accountType.getStrGLAccountType());
						accountTypeBalanceDetails.setBlance(formatter.format(balance));
						accountTypeList.add(accountTypeBalanceDetails);
						
						ControlAccountTallyDetails controlAccountTallyDetailsObj = new ControlAccountTallyDetails();
						controlAccountTallyDetailsObj.setDateOfGeneration(Utils.getCurrentDate());
						controlAccountTallyDetailsObj.setTimeOfGeneration(Utils.getCurrentSqlTime());
						controlAccountTallyDetailsObj.setControlAccountBalance(Utils.stringToBigDecimal(strControlAccountBalance));
						controlAccountTallyDetailsObj.setPoolAccountBalance(Utils.stringToBigDecimal(poolAccountBlance));
						controlAccountTallyDetailsObj.setAccountType(accountType.getStrGLAccountType());
						controlAccountTallyDetailsObj.setAccountTypeBalance(accountType.getStrClosingBalance());
						controlAccountTallyDetailsObj.setThirdPartyAllow("N");
						controlAccountTallyDetailsDao.save(controlAccountTallyDetailsObj);
					}
				}
					
				//5. we have to get Gl Account Type Wise Balance 
				List<GLAccountTypeMaster> glAccountTypeBlance = glAccountTypeMasterDao.getGlAccountTypeTypeWiseBlance();
				if(glAccountTypeBlance != null) 
				{
					for(GLAccountTypeMaster glAccountType: glAccountTypeBlance) 
					{
						double balance = glAccountType.getStrClosingBalance().doubleValue();
						totalGlBalance = totalGlBalance + balance;
						AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
						accountTypeBalanceDetails.setAccountType(glAccountType.getStrGLAccountType());
						accountTypeBalanceDetails.setBlance(formatter.format(balance));
						glAccountTypeList.add(accountTypeBalanceDetails);
						
						//save in new Tabel
						ControlAccountTallyDetails controlAccountTallyDetailsObj = new ControlAccountTallyDetails();
						controlAccountTallyDetailsObj.setDateOfGeneration(Utils.getCurrentDate());
						controlAccountTallyDetailsObj.setTimeOfGeneration(Utils.getCurrentSqlTime());
						controlAccountTallyDetailsObj.setControlAccountBalance(Utils.stringToBigDecimal(strControlAccountBalance));
						controlAccountTallyDetailsObj.setPoolAccountBalance(Utils.stringToBigDecimal(poolAccountBlance));
						controlAccountTallyDetailsObj.setAccountType(glAccountType.getStrGLAccountType());
						controlAccountTallyDetailsObj.setAccountTypeBalance(glAccountType.getStrClosingBalance());
						controlAccountTallyDetailsObj.setThirdPartyAllow("Y");
						controlAccountTallyDetailsDao.save(controlAccountTallyDetailsObj);
					}
				}
				//save in table
				TallyControlAccount tallyControlAccount = new TallyControlAccount();
				tallyControlAccount.setPreviousStatus(pStatus);
				tallyControlAccount.setDate(String.valueOf(Utils.getLocalDate()));
				tallyControlAccount.setTime(String.valueOf(Utils.getLocalTime()));
				tallyControlAccount.setAccountTypeBlance(accountTypeList);
				tallyControlAccount.setControlAccountBlance(strControlAccountBalance);
				tallyControlAccount.setGlAccountTypeWiseBlance(glAccountTypeList);
				tallyControlAccount.setPoolAccountBlance(poolAccountBlance);
				tallyControlAccount.setGlAccountTypeWiseBlanceTotal(formatter.format(totalGlBalance));
				tallyControlAccount.setAccountTypeBlanceTotal(formatter.format(totalAccountTypeBalance));
				finalTallyControlAccountList.add(tallyControlAccount);
				
				
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetched Scussefuly");
				processResponse.setTallyControlAccount(tallyControlAccount);
				
				
				}else {
					processResponse.setCode("E0000");
					processResponse.setMessage("Control Account Blance Not Found");
				}	
			}else if(userDate.before(currentDate)){
				// only view Dates
				if(pStatus.size()>0) {
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetched Scussefuly");
				processResponse.setPreviousStatusList(pStatus);
				}else {
					processResponse.setCode("E0000");
					processResponse.setMessage("No Records Found");	
				}
				
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Select Previous Date Or Current Date");	
			}
			}
		}	
		return processResponse;
		
	}
	//shedular
	@Override
	@Transactional
	public ProcessResponse generateTallyReport(String test) 
	{
			
		ProcessResponse processResponse =  new ProcessResponse();
		List<AccountTypeBalanceDetails> accountTypeList = new ArrayList<>();
		List<AccountTypeBalanceDetails> glAccountTypeList = new ArrayList<>();
		double totalAccountTypeBalance = 0.00 ;
		double totalGlBalance = 0.00 ;	
		
		//2 . we have to get control Account Blance 
		String strControlAccountBalance = glAccountCreationService.getAllGLTogetherBalance();
		if(strControlAccountBalance != null) 
		{
		
		//3. we have to get Pool Account Blance 
		String poolAccountBlance = null;
		 MiddleWareRequestModel middleWareRequestModel = new MiddleWareRequestModel();
			
			MiddleWareBankRequestModel middleBankRequestModel = new MiddleWareBankRequestModel();
			middleBankRequestModel.setParticipantId("6");
			MiddleWareBankRequestModel middleWareAppInfoData = bankDetailsInfoService.getRequestDataForBank(middleBankRequestModel); //Get middleware_app_info appId, auditId
			if(middleWareAppInfoData != null)
			{
				
				middleWareRequestModel.setAppId(middleWareAppInfoData.getAppId());
				middleWareRequestModel.setAuditId(middleWareAppInfoData.getAuditId());
				middleWareRequestModel.setChannelCode(middleWareAppInfoData.getChannelCode());
				middleWareRequestModel.setMiddleWareAppInfoData(middleWareAppInfoData);				
					
				//Get Pool Account Info  And Set in Transaction Config 
				PullAccountModel pullAccountModel = new PullAccountModel();
				pullAccountModel.setStrPoolAccountBankCode("044");
				 
				//Getting middleware_app_info data from database
				PullAccountModel pullAccountModelObj= pullAccountService.getPullAccountModelByBankCode(pullAccountModel);		
				if(pullAccountModelObj != null) {
					
					TransactionConfig transactionConfig = new TransactionConfig();
					transactionConfig.setCode("S0000");
					transactionConfig.setMiddleWareRequestModel(middleWareRequestModel);
					transactionConfig.setPullAccountModel(pullAccountModelObj);
							
					transactionConfig = middleWareHandler.getPullAccountInformation(transactionConfig);
					
					if(transactionConfig != null && "S0000".equalsIgnoreCase(transactionConfig.getCode()) ) {
						poolAccountBlance = transactionConfig.getPoolAccountBalanceInfo().getAvailableBalance();
					}
					
				}			
			}
			
	
		//4. we have to get Account Type Wise Blance 
		List<GLAccountTypeMaster> accountTypeBlance = glAccountTypeMasterDao.getAccountTypeTypeWiseBlance();
		if(accountTypeBlance.size()>0) {
			
			for(GLAccountTypeMaster accountType: accountTypeBlance) 
			{
				double balance = accountType.getStrClosingBalance().doubleValue();
				totalAccountTypeBalance = totalAccountTypeBalance + balance;
				AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
				accountTypeBalanceDetails.setAccountType(accountType.getStrGLAccountType());
				accountTypeBalanceDetails.setBlance(formatter.format(balance));
				accountTypeList.add(accountTypeBalanceDetails);
				
				ControlAccountTallyDetails controlAccountTallyDetails = new ControlAccountTallyDetails();
				controlAccountTallyDetails.setDateOfGeneration(Utils.getCurrentDate());
				controlAccountTallyDetails.setTimeOfGeneration(Utils.getCurrentSqlTime());
			//	controlAccountTallyDetails.setControlAccountBalance(formatter.format(strControlAccountBalance));
				controlAccountTallyDetails.setControlAccountBalance(new BigDecimal(formatter.format(strControlAccountBalance)));

				controlAccountTallyDetails.setPoolAccountBalance(Utils.stringToBigDecimal(poolAccountBlance));
				controlAccountTallyDetails.setAccountType(accountType.getStrGLAccountType());
				controlAccountTallyDetails.setAccountTypeBalance(accountType.getStrClosingBalance());
				controlAccountTallyDetails.setThirdPartyAllow("Y");
				controlAccountTallyDetailsDao.save(controlAccountTallyDetails);
			}
		}
			
		//5. we have to get Gl Account Type Wise Blance 
		List<GLAccountTypeMaster> glAccountTypeBlance = glAccountTypeMasterDao.getGlAccountTypeTypeWiseBlance();
		if(glAccountTypeBlance != null) 
		{
			for(GLAccountTypeMaster glAccountType: glAccountTypeBlance) {
				double balance = glAccountType.getStrClosingBalance().byteValue();
				totalGlBalance = totalGlBalance + balance;
				AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
				accountTypeBalanceDetails.setAccountType(glAccountType.getStrGLAccountType());
				accountTypeBalanceDetails.setBlance(formatter.format(balance));
				glAccountTypeList.add(accountTypeBalanceDetails);
				
				//save in new Tabel
				ControlAccountTallyDetails controlAccountTallyDetails = new ControlAccountTallyDetails();
				controlAccountTallyDetails.setDateOfGeneration(Utils.getCurrentDate());
				controlAccountTallyDetails.setTimeOfGeneration(Utils.getCurrentSqlTime());
				controlAccountTallyDetails.setControlAccountBalance(new BigDecimal(strControlAccountBalance));
				controlAccountTallyDetails.setPoolAccountBalance(Utils.stringToBigDecimal(poolAccountBlance));
				controlAccountTallyDetails.setAccountType(glAccountType.getStrGLAccountType());
				controlAccountTallyDetails.setAccountTypeBalance(glAccountType.getStrClosingBalance());
				controlAccountTallyDetails.setThirdPartyAllow("N");
				controlAccountTallyDetailsDao.save(controlAccountTallyDetails);
			}
		}
		//
		
		//6 .save the data in table 
		TallyReportGeneration tallyReportGeneration = new TallyReportGeneration();
		tallyReportGeneration.setDateOfGeneration(Utils.getCurrentDate());
		tallyReportGeneration.setTimeOfGeneration(Utils.getCurrentSqlTime());
		tallyReportGeneration.setAccountTypeTotalBalance(BigDecimal.valueOf(totalAccountTypeBalance));	
		tallyReportGeneration.setControlAccountBalance(Utils.stringToBigDecimal(strControlAccountBalance));
		tallyReportGeneration.setGlAccountTypeTotalBalance(BigDecimal.valueOf(totalGlBalance));
		tallyReportGeneration.setPoolAccountBalance(Utils.stringToBigDecimal(poolAccountBlance));
		//save the data in TallyReport 
		tallyReportGenerationDao.save(tallyReportGeneration);
		System.out.println("Data Saved in TallyReportGeneration");
		processResponse.setCode("S0000");
		processResponse.setMessage("Report Generated Scussefully");	
		
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Control Account Blance Not Found");
		}
		return processResponse;
	}
	//common api 
	public ProcessResponse ControlTallyReport(List<ControlAccountTallyDetails> controlAccountTallyDetails , List<PreviousStatus> previousStatus) {
		ProcessResponse processResponse = new ProcessResponse();
		List<TallyControlAccount> finalTallyControlAccountList = new ArrayList<>();
		List<AccountTypeBalanceDetails> accountTypeList = new ArrayList<>();
		List<AccountTypeBalanceDetails> glAccountTypeList = new ArrayList<>();
		
		double totalAccountTypeBalance = 0 ;
	    double totalGlBalance = 0 ;	
	    	
		if(controlAccountTallyDetails.size()>0) {
			
			
			List<ControlAccountTallyDetails> accountTypeWiseObj1 = controlAccountTallyDetails.stream().filter(i -> i.getThirdPartyAllow().equalsIgnoreCase("N")).collect(Collectors.toList());
			if(accountTypeWiseObj1.size()>0) 
			{
				for(ControlAccountTallyDetails controlAccountTallyObj : accountTypeWiseObj1 ) 
				{
					double balance = controlAccountTallyObj.getAccountTypeBalance().doubleValue();
					totalAccountTypeBalance = totalAccountTypeBalance + balance;
					Double amt = controlAccountTallyObj.getAccountTypeBalance().doubleValue();
					AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
					accountTypeBalanceDetails.setAccountType(controlAccountTallyObj.getAccountType());
					accountTypeBalanceDetails.setBlance(formatter.format(amt));
					accountTypeList.add(accountTypeBalanceDetails);
				}
				

				//get GlAccountTypeWiseObj
				List<ControlAccountTallyDetails> glAccountTypeWiseObj = controlAccountTallyDetails.stream().filter(i -> i.getThirdPartyAllow().equalsIgnoreCase("Y")).collect(Collectors.toList());
				if(glAccountTypeWiseObj.size()>0) 
				{
					for(ControlAccountTallyDetails glControlAccountTallyObj : glAccountTypeWiseObj)
					{
						double balance = glControlAccountTallyObj.getAccountTypeBalance().doubleValue();
						totalGlBalance = totalGlBalance + balance;
					//	Double amt = glControlAccountTallyObj.getAccountTypeBalance();
						Double amt = glControlAccountTallyObj.getAccountTypeBalance().doubleValue();

						
						AccountTypeBalanceDetails accountTypeBalanceDetails = new AccountTypeBalanceDetails();
						accountTypeBalanceDetails.setAccountType(glControlAccountTallyObj.getAccountType());
						accountTypeBalanceDetails.setBlance(formatter.format(amt));
						glAccountTypeList.add(accountTypeBalanceDetails);
					}
				}
				
				
				String controlAccountBalance = controlAccountTallyDetails.get(0).getControlAccountBalance().toPlainString();
				String poolAccountBalance = controlAccountTallyDetails.get(0).getPoolAccountBalance().toPlainString();
				
				
				//view it 
				
				//save in table
				TallyControlAccount tallyControlAccount = new TallyControlAccount();
				tallyControlAccount.setPreviousStatus(previousStatus);
				tallyControlAccount.setDate(String.valueOf(simpleDateFormat.format(controlAccountTallyDetails.get(0).getDateOfGeneration())));
				tallyControlAccount.setTime(String.valueOf(controlAccountTallyDetails.get(0).getTimeOfGeneration()));
				tallyControlAccount.setAccountTypeBlance(accountTypeList);
				tallyControlAccount.setControlAccountBlance(controlAccountBalance);
				tallyControlAccount.setGlAccountTypeWiseBlance(glAccountTypeList);
				tallyControlAccount.setPoolAccountBlance(poolAccountBalance);
				tallyControlAccount.setGlAccountTypeWiseBlanceTotal(formatter.format(totalGlBalance));
				tallyControlAccount.setAccountTypeBlanceTotal(formatter.format(totalAccountTypeBalance));
				finalTallyControlAccountList.add(tallyControlAccount);
				
				
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetched Scussefuly");
				processResponse.setTallyControlAccount(tallyControlAccount);
			}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("No Data Found");
		}
		return processResponse;
	}
	
	}
