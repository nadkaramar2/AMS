package ams.cms.services.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.model.AccountBalanceResponse;
import ams.cms.api.model.AccountCreationResponse;
import ams.cms.api.model.AccountMaster;
import ams.cms.api.model.AccountTxnBalanceRequest;
import ams.cms.api.model.RefundRequest;
import ams.cms.api.model.ReverseTransactionRequest;
import ams.cms.api.model.UserTransactionModel;
import ams.cms.api.request.OnBoardingRequest;
import ams.cms.api.response.CustomerByAccountResponse;
import ams.cms.api.response.DashboardResponse;
import ams.cms.config.CommonConstants;
import ams.cms.dao.AccountMasterDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.AccountTypeWiseWalletMaster;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.MultiCurrencyWalletAccountMaster;
import ams.cms.model.MultiCurrencyWalletAccountTypeMaster;
import ams.cms.model.TierAccountMaster;
import ams.cms.model.WalletAccountMaster;
import ams.cms.services.AccountMasterService;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.services.AccountTypeWiseWalletService;
import ams.cms.services.MultiCurrencyWalletAccountService;
import ams.cms.services.MultiCurrencyWalletAccountTypeService;
import ams.cms.services.TierAccountMasterService;
import ams.cms.services.WalletAccountMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.AccountMasterResponse;
import ams.cms.utility.Utils;

@Service
public class AccountMasterServiceImpl implements AccountMasterService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountMasterServiceImpl.class);
	
	@Autowired
	AccountMasterDao accountMasterDao;
	
	@Autowired
	AccountTypeWiseWalletService accountTypeWiseWalletService;
	
	@Autowired
	WalletAccountMasterService walletAccountMasterService; 
	
	@Autowired
	TierAccountMasterService tierAccountMasterService;
	
	@Autowired
	AccountTypeMasterService accountTypeMasterService;
	
	@Autowired
	MultiCurrencyWalletAccountService multiCurrencyWalletAccountService;
	
	@Autowired
	MultiCurrencyWalletAccountTypeService multiCurrencyWalletAccountTypeService;
	
	@Override
	public AccountCreation getAccountInformation(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.getAccountInformation(accountCreation);
	}
	
	@Override
	public AccountCreation saveAccountInformation(AccountCreation accountCreation) throws Exception
	{
	//	accountCreation.setStrPreCredAmount(0d);
	//	accountCreation.setStrEarMarkAmount(0d);
		accountCreation.setStrPreCredAmount(BigDecimal.valueOf(0d));
		accountCreation.setStrEarMarkAmount(BigDecimal.valueOf(0d));

		
		accountMasterDao.save(accountCreation);
		return accountCreation;
	}
	
	@Override
	public List<AccountCreation> getAccountInformationList() throws Exception 
	{
		return accountMasterDao.findAll();
	}
	
	@Override
	public List<AccountCreation> getAccountInformationList(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.getAccountInformationList(accountCreation);
	}
	
	@Override
	public List<AccountCreation> getAccountInformationListById(String id) throws Exception 
	{
		return accountMasterDao.getAccountInformationListById(id);
	}
	
	@Override
	public int updateAccountCreationFromInstanceAccount(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.updateAccountCreationFromInstanceAccount(accountCreation);
	}
	
	@Override
	public int updateAccountCreation(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.updateAccountCreation(accountCreation);
	}
	
	@Override
	public List<AccountCreation> getAccountInformationListByTypes(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.getAccountInformationListByTypes(accountCreation);
	}
	
	@Override
	public int[] batchEntryOfInstanAccount(List<AccountCreation> accountCreationlist) throws Exception 
	{
		return accountMasterDao.batchEntryOfInstanAccount(accountCreationlist);
	}
	
	@Override
	public int createSubAccountForWallet(AccountCreation accountCreation) throws Exception 
	{
		int result = 0;
		try 
		{
			String accountNumber = accountCreation.getStrAccountNumber();
			String strCreatedBy = accountCreation.getStrCreatedBy();
			
			List<AccountTypeWiseWalletMaster> listDataAccountTypeWiseWalletMasters = getAccountTypeWiseWalletMasters(accountCreation) ;
			
			if (listDataAccountTypeWiseWalletMasters!=null && listDataAccountTypeWiseWalletMasters.size() > 0) 
			{
				List<WalletAccountMaster> listOfWalletAccountMasters = new ArrayList<WalletAccountMaster>();
				for(AccountTypeWiseWalletMaster accountTypeWiseWalletMaster : listDataAccountTypeWiseWalletMasters)
				{
					WalletAccountMaster walletAccountMaster = new WalletAccountMaster();
					
					walletAccountMaster.setStrAccountNumber(accountNumber);
					walletAccountMaster.setStrCreatedBy(strCreatedBy);
					walletAccountMaster.setStrDateOfCreation(new Date());
					
					walletAccountMaster.setStrParticipantID(accountTypeWiseWalletMaster.getStrParticipantID());
					walletAccountMaster.setStrAccountType(accountTypeWiseWalletMaster.getStrAccounType());
					walletAccountMaster.setStrMccCode(accountTypeWiseWalletMaster.getStrMccCode());
					walletAccountMaster.setStrPercentage(Utils.stringToBigDecimal(accountTypeWiseWalletMaster.getStrParticipantID()));					
					
					String walletAccounNo = walletAccountMasterService.generateWalletAccountNumber(walletAccountMaster);
					walletAccountMaster.setStrWalletAccountNumber(walletAccounNo);
					
					listOfWalletAccountMasters.add(walletAccountMaster);
				}
				if (listOfWalletAccountMasters.size() > 0) 
				{
					result = walletAccountMasterService.createWalletAccountBasedOnMccWise(listOfWalletAccountMasters);
					if (result > 0) 
					{
						return result;
					}
				}
			}
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return result;
	}
	
	//Get account list based on participant id and account type
	private List<AccountTypeWiseWalletMaster> getAccountTypeWiseWalletMasters(AccountCreation accountCreation) 
	{
		List<AccountTypeWiseWalletMaster> listData = null;
		try 
		{
			AccountTypeWiseWalletMaster accountTypeWiseWalletMaster = new AccountTypeWiseWalletMaster();
			accountTypeWiseWalletMaster.setStrParticipantID(accountCreation.getStrParticipantID());
			accountTypeWiseWalletMaster.setStrAccounType(accountCreation.getStrAccountType());
			
			listData = accountTypeWiseWalletService.getAccountTypeWiseWalletMasterList(accountTypeWiseWalletMaster);
			
			if (listData != null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return listData;
	}

	@Override
	public String getAvailableBalanceBasedOnAccountTypeAndNumber(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.getAvailableBalanceBasedOnAccountTypeAndNumber(accountCreation);
	}
	
	@Override
	public List<AccountCreationResponse> getAccountProfilelist(AccountCreation accountCreation) throws Exception
	{
		List<AccountCreation> accountProfilelist = accountMasterDao.getAccountProfilelist(accountCreation);
		
		List<AccountCreationResponse>  accountCreationResponselist= new ArrayList<>();
		for (int i = 0; i < accountProfilelist.size(); i++) 
		{
			AccountCreation accountCreationData=accountProfilelist.get(i);
			
			AccountCreationResponse mapaccountCreationToAccountCreationResponselist = mapaccountCreationToAccountCreationResponselist(accountCreationData);
			accountCreationResponselist.add(mapaccountCreationToAccountCreationResponselist);
		}
		return accountCreationResponselist;	
     }
	
	private AccountCreationResponse mapaccountCreationToAccountCreationResponselist(AccountCreation accountCreationData)
	{
		
		AccountCreationResponse accountCreationResponse = new AccountCreationResponse();
		accountCreationResponse.setStrParticipantID((accountCreationData.getStrParticipantID()!=null) ? accountCreationData.getStrParticipantID() : "");                                                  
		accountCreationResponse.setStrAccountType((accountCreationData.getStrAccountType()!=null) ? accountCreationData.getStrAccountType() : "");                                         
		accountCreationResponse.setStrAccountNumber((accountCreationData.getStrAccountNumber()!=null) ? accountCreationData.getStrAccountNumber() : "");                                    
		accountCreationResponse.setStrTitle((accountCreationData.getStrTitle()!=null) ? accountCreationData.getStrTitle() : "");
		accountCreationResponse.setStrFirstName((accountCreationData.getStrFirstName() !=null) ? accountCreationData.getStrFirstName() : "");      
		accountCreationResponse.setStrMiddleName((accountCreationData.getStrMiddleName() !=null) ? accountCreationData.getStrMiddleName() : "");                                                         
		accountCreationResponse.setStrLastName((accountCreationData.getStrLastName() !=null) ? accountCreationData.getStrLastName() : "");                                              
		accountCreationResponse.setStrEmailID((accountCreationData.getStrEmailID() !=null) ? accountCreationData.getStrEmailID() : "");                                        
		accountCreationResponse.setStrMobileNo((accountCreationData.getStrMobileNo() !=null) ? accountCreationData.getStrMobileNo() : "");                                        
		accountCreationResponse.setStrAddress1((accountCreationData.getStrAddress1() !=null) ? accountCreationData.getStrAddress1() : "");                                        
		accountCreationResponse.setStrAddress2((accountCreationData.getStrAddress2() !=null) ? accountCreationData.getStrAddress2() : "");                                             
		accountCreationResponse.setStrAddress3((accountCreationData.getStrAddress3() !=null) ? accountCreationData.getStrAddress3() : "");                                             
		accountCreationResponse.setStrPinCode((accountCreationData.getStrPinCode() !=null) ? accountCreationData.getStrPinCode() : "");                                                    
		accountCreationResponse.setStrCity((accountCreationData.getStrCity() !=null) ? accountCreationData.getStrCity() : "");                                                         
		accountCreationResponse.setStrState((accountCreationData.getStrState() !=null) ? accountCreationData.getStrState() : "");                                                
		//accountCreationResponse.setStrDateOfCreation(accountCreationData.getStrDateOfCreation());
		
		accountCreationResponse.setStrAccountIssueDate((accountCreationData.getStrAccountIssueDate() !=null) ? accountCreationData.getStrAccountIssueDate() : "");  
		accountCreationResponse.setStrLastloginDate((accountCreationData.getStrLastloginDate() !=null) ? accountCreationData.getStrLastloginDate() : ""); 
		
		return accountCreationResponse;
	}


	@Override
	public List<AccountBalanceResponse> getAccountBalanceView(AccountCreation accountCreation) 
	{
		List<AccountCreation> accountBalancelist=accountMasterDao.getAccountBalanceView(accountCreation);
		
		List<AccountBalanceResponse>  accountBalanceResponselist= new ArrayList<>();
		for (int i = 0; i < accountBalancelist.size(); i++) 
		{
			AccountCreation accountBalanceData=accountBalancelist.get(i);
			AccountBalanceResponse mapaccountBalanceToAccountBalanceResponselist=mapaccountBalanceToAccountBalanceResponselist(accountBalanceData);
			accountBalanceResponselist.add(mapaccountBalanceToAccountBalanceResponselist);
		}
		return accountBalanceResponselist;	
	}
	private AccountBalanceResponse mapaccountBalanceToAccountBalanceResponselist(AccountCreation accountBalanceData) 
	{
		AccountBalanceResponse accountBalanceResponse=new AccountBalanceResponse();
		accountBalanceResponse.setStrClosingBalance(Utils.bigDecimalToString(accountBalanceData.getStrClosingBalance()));
		return accountBalanceResponse;
	}

	@Override
	public int updateBalanceRelatedData(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.updateBalanceRelatedData(accountCreation);
	}

	@Override
	public List<AccountCreation> getClosingBalance(AccountTxnBalanceRequest accountTxnBalanceRequest) {
		List<AccountCreation> accountClosingBalance = accountMasterDao.getAccountClosingBalance(accountTxnBalanceRequest);
		return accountClosingBalance;
	}

	@Override
	public List<AccountCreation> getAccountIssueData(AccountCreation accountCreation) {
		return accountMasterDao.getAccountIssueData(accountCreation);
	}

	@Override
	public AccountCreation getOutstandingAccount(AccountCreation accountCreation) {
		return accountMasterDao.getOutstandingAccount(accountCreation);
	}

	@Override
	public int updateAccountAfterLinkedCard(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.updateAccountAfterLinkedCard(accountCreation);
	}
	
	@Override
	public int updateLastLoginDate(AccountCreation accountCreation)
	{
		return accountMasterDao.updateLastLoginDate(accountCreation);
	}

	@Override
	public boolean isAccountAlreadyExist(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.isAccountAlreadyExist(accountCreation);
	}

	@Override
	public boolean isCustomerAccountAlreadyConfigured(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.isCustomerAccountAlreadyConfigured(accountCreation);
	}
	
	@Override
	public AccountMaster getAccountDetails(AccountMaster accountMaster ) {
		return accountMasterDao.getAccountDetails(accountMaster);
	}

	@Override
	public int updateAccountMasterFields(AccountMaster accountMaster) throws Exception {
		return accountMasterDao.updateAccountMasterFields(accountMaster);
	}
	
	@Override
	public AccountCreation viewAccountMasterDetails(AccountCreation accountCreation) 
	{	
		return accountMasterDao.viewAccountMasterDetails(accountCreation);
	}

	@Override
	public int updateBalnceLimitValues(AccountCreation accountCreation) {
	
		return accountMasterDao.updateBalnceLimitValues(accountCreation);
	}

	@Override
	public AccountCreation getSenderAccountInformation(AccountCreation accountCreation) throws Exception
	{
		if (accountCreation!=null && accountCreation.getStrCustId()!=null) 
		{
			return accountMasterDao.getSenderAccountInformation(accountCreation);
		}
		return accountMasterDao.getSenderAccountInformationWithoutCustId(accountCreation);
	}

	@Override
	public AccountCreation getRecipientAccountInformation(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.getRecipientAccountInformation(accountCreation);
	}

	@Override
	public List<AccountCreation> getSignInDataFromApp(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.getSignInDataFromApp(accountCreation);
	}

	@Override
	public List<AccountCreation> getUpdatedAccountsListForApp(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.getUpdatedAccountsListForApp(accountCreation);
	}
	
	@Override
	public int updateAccountMasterFieldsBasedOnQuery(String updateQuery) throws Exception {
		return accountMasterDao.updateAccountMasterFieldsBasedOnQuery(updateQuery);
	}

	@Override
	public void updateAccountMasterSomeFields(AccountCreation accountCreation) throws Exception {
		accountMasterDao.update(accountCreation);
	}

	@Override
	public int updateCreditLimitValues(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.updateCreditLimitValues(accountCreation);
	}

	@Override
	public int updateLimitValues(AccountCreation accountCreation) throws Exception 
	{
		return accountMasterDao.updateLimitValues(accountCreation);
	}

	@Override
	public AccountCreation updategracePeriodDate(AccountCreation accountCreation) 
	{
		return accountMasterDao.updategracePeriodDate(accountCreation);
	}

	@Override
	public int updateTotalOutstanding(AccountCreation accountCreation) 
	{		
		return accountMasterDao.updateTotalOutstanding(accountCreation);
	}

	@Override
	public int updateAccountBalance(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.updateAccountBalance(accountCreation);
	}

	@Override
	public int updateAccountCreationFields(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.updateAccountCreationFields(accountCreation);
	}
	
	//created by ankit
	@Override
	public List<AccountCreation> getAccountBalanceAndName(AccountCreation accountCreation) {
		return accountMasterDao.getAcountNameAndBalance(accountCreation);
	}
	//created by ankit
	
	@Override
	public AccountMaster getAccountQRDetails(AccountMaster accountMaster) {
		return accountMasterDao.getAccountQRDetails(accountMaster);
	}

	@Override
	public int updateTransactionLimit(AccountCreation accountCreation) 
	{
		return accountMasterDao.updateTransactionLimit(accountCreation);
	}

	@Override
	public AccountCreation getTransactionLimits(AccountCreation accountCreation) 
	{
		return accountMasterDao.getTransactionLimits(accountCreation);
	}
	
	@Override
	public AccountMaster getAccountNameByAccountNo(AccountMaster accountMaster) {
		return accountMasterDao.getAccountNameByAccountNo(accountMaster);
	}
	
	//created by ankit on 15-04-2023
	@Override
	public List<AccountCreation> verifyMerchantForRefundRequest(RefundRequest refundRequest) 
	{
		String strMerchantCustId = refundRequest.getStrMerchantCustId();
		String strMerchantAccountNo = refundRequest.getStrMerchantAccountNo();
		String strMerchantAccountType = refundRequest.getStrMerchantAccountType();
		
		AccountCreation accountCreation = new AccountCreation();
		accountCreation.setStrAccountType(strMerchantAccountType);
		accountCreation.setStrAccountNumber(strMerchantAccountNo);
		accountCreation.setStrCustId(strMerchantCustId);
		
		List<AccountCreation> merchantVerified = accountMasterDao.isMerchantVerified(accountCreation);
		
		return merchantVerified;
	}
	//created by ankit on 15-04-2023

	@Override
	public int verifyMerchantForRefundTransaction(ReverseTransactionRequest refundTransactionRequest) {
		
		AccountCreation accountCreation = new AccountCreation();
		accountMasterDao.getAccountInfoAndStatus(accountCreation);
		return 0;
	}

	//created by ankit on 16-04-2023
	@Override
	public List<AccountCreation> getAccountInfoAndStatus(AccountCreation accountCreation) {
		List<AccountCreation> merchantStatus = accountMasterDao.getAccountInfoAndStatus(accountCreation);
		return merchantStatus;
	}
	//created by ankit on 16-04-2023

	//created by ankit on 16-04-2023
	@Override
	public int updateOnlyBalance(AccountCreation accountCreation) {
		return accountMasterDao.updateOnlyBalance(accountCreation);
	}
	//created by ankit on 16-04-2023

	//created by ankit on 17-04-2023
	@Override
	public List<AccountCreation> getReceiverInfromation(AccountCreation accountCreation) {
		return accountMasterDao.getReceiverInformation(accountCreation);
	}
	//created by ankit on 17-04-2023

	//created by ankit on 18-04-2023
	@Override
	public List<AccountCreation> getAccountInfoByAccountNumber(AccountCreation accountCreation) {
		return accountMasterDao.getTransactionPayeeDetailsByAccountNumber(accountCreation);
	}
	//created by ankit on 18-04-2023

	//created by ankit on 18-04-2023
	@Override
	public List<AccountCreation> getTransactionPayeeDetailsByAccountNo(AccountCreation toAccountCreation) {
		return accountMasterDao.getTransactionPayeeDetailsByAccountNumber(toAccountCreation);
	}
	//created by ankit on 18-04-2023
	
	//Added by Pankaj Pawar Start
	@Override
	public AccountMaster getAccountInfo(AccountMaster accountMaster) {
		return accountMasterDao.getAccountInfo(accountMaster);
	}

	@Override
	public int updatePerformTxnValues(AccountCreation accountCreation) {
		return accountMasterDao.updatePerformTxnValues(accountCreation);
	}

	@Override
	public List<AccountMaster> getAccountInfoList(UserTransactionModel userTransactionModel) {
		return accountMasterDao.getAccountInfoList(userTransactionModel);
	}
	//Added by Pankaj Pawar End

	@Override
	public AccountCreation getRecipientAccountInformationWithoutCustId(AccountCreation accountCreation) 
	{
		return accountMasterDao.getRecipientAccountInformationWithoutCustId(accountCreation);
	}
	
	
	@Override
	public AccountCreation getClosingBalanceonAccTypeAccNo(AccountCreation accountCreation) {
		return accountMasterDao.getClosingBalanceonAccTypeAccNo(accountCreation);
	}

	@Override
	public int updateClosingBalance(AccountCreation accountCreation) {
		return accountMasterDao.updateClosingBalance(accountCreation);
	}
	
	@Override
	public List<AccountCreation> getRegCustWithLinkAccount(AccountCreation accountCreation)
	{
		return accountMasterDao.getRegCustWithLinkAccount(accountCreation);
	}

	//Added by Pankaj [start]
	@Override
	public AccountCreation getTierInfoByCustID(AccountCreation accountCreation) {
		return accountMasterDao.getTierInfoByCustID(accountCreation);
	}
	//Added by Pankaj [End]

	@Override
	public List<AccountMasterResponse> getAccountInformationForClosingAccount(AccountCreation accountCreation) 
	{
		return accountMasterDao.getAccountInformationForClosingAccount(accountCreation);
	}
	
	//created by ankit on 03-06-2023
	@Override
	public List<AccountCreation> getAccountHolderName(AccountCreation accountCreation) {
		return  accountMasterDao.getAccountHolderName(accountCreation);	
	}
	//created by ankit on 03-06-2023

	//created by ankit 06-06-2023
	@Override
	public List<AccountCreation> findByAccountNumber(AccountCreation accountCreation) {
		return accountMasterDao.findByAccountNumber(accountCreation);
	}
	//created by ankit 06-06-2023

 
	
	//ear mark and don't update the closing balance just check if there's closing balance
	@Override
	public void earMarkAccount(AccountCreation account) 
	{
		try
		{
			double earMark= account.getStrEarMarkAmount().doubleValue();
			
			AccountCreation accountCreation = new AccountCreation();
			accountCreation.setStrAccountType(account.getStrAccountType());
			accountCreation.setStrAccountNumber(account.getStrAccountNumber());
			
			AccountCreation fetchedAccount = accountMasterDao.getEarMarkAndClosingBalance(accountCreation);
			
			double fethcedEarMark = fetchedAccount.getStrEarMarkAmount().doubleValue();
			double newEarMark = earMark + fethcedEarMark;
			
			String strClosingBalance = Utils.bigDecimalToString(fetchedAccount.getStrClosingBalance());
			
			double closingBalance = Double.parseDouble(strClosingBalance);
			Double newClosingBalance = closingBalance - earMark;
			String strNewClosingBalance = String.valueOf(newClosingBalance);
			
			account.setStrClosingBalance(new BigDecimal(newClosingBalance));
			account.setStrEarMarkAmount( new BigDecimal(newEarMark));
			accountMasterDao.updateEarMark(account);
		}catch(Exception e) 
		{
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
	}
	
	@Override
	public void reduceEarBalance(AccountCreation accountCreation) {
		accountMasterDao.reduceEarMarkAmount(accountCreation);
	}

	@Override
	public void preCredAccount(AccountCreation accountMaster) {
		accountMasterDao.preCredAccount(accountMaster);
	}

	@Override
	public void creditPreCred(AccountCreation accountCreation) 
	{
	}

	@Override
	public void earMarkTransactionAmount(AccountCreation accountCreation) {
		accountMasterDao.earMarkTransactionAmount(accountCreation);
	}

	@Override
	public void addPreCredAmount(AccountCreation accountCreation)
	{
		accountMasterDao.addPreCredAmount(accountCreation);
	}

	@Override
	public CustomerByAccountResponse getCustomerAccountInfoByAccountNo(AccountCreation accountCreation) {
		return accountMasterDao.getCustomerAccountInfoByAccountNo(accountCreation);
	}

	@Override
	public CustomerByAccountResponse getCustomerAccountInfoByAccountNoForNonNigeria(AccountCreation accountCreation) {
		return accountMasterDao.getCustomerAccountInfoByAccountNoForNonNigeria(accountCreation);
	}

	@Override
	public int[] batchEntryOfEarMarkUpdates(List<AccountCreation> accountCreationlist) throws Exception {
		return accountMasterDao.batchEntryOfEarMarkUpdates(accountCreationlist);
	}

	@Override
	public int[] batchEntryOfPredCredUpdates(List<AccountCreation> accountCreationlist) throws Exception {
		return accountMasterDao.batchEntryOfPredCredUpdates(accountCreationlist);
	}

	@Override
	public int updatePreCredAmountOfCustomerAccount(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.updatePreCredAmountOfCustomerAccount(accountCreation);
	}

	@Override
	public int updateEarMarkAmountOfCustomerAccount(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.updateEarMarkAmountOfCustomerAccount(accountCreation);
	}

	@Override
	public String getUpdatablePreCredAmount(String existingPreCredAmount, String txnAmount) 
	{
		String updatablePreCredAmount = null;
		try
		{
			double existingPreCredAmt = Double.parseDouble(existingPreCredAmount);
			double txnAmt = Double.parseDouble(txnAmount);
			
			double totalAmt = existingPreCredAmt + txnAmt;
			
			updatablePreCredAmount = Utils.decimalFormat.format(totalAmt);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return updatablePreCredAmount;
	}

	@Override
	public String getUpdatableEarMarkAmount(String existingEarMarkAmount, String txnAmount) 
	{
		String updatableEarMarkAmount = null;
		try
		{
			double existingEarMarkAmt = Double.parseDouble(existingEarMarkAmount);
			double txnAmt = Double.parseDouble(txnAmount);
			
			double totalAmt = existingEarMarkAmt + txnAmt;
			
			updatableEarMarkAmount = Utils.decimalFormat.format(totalAmt);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return updatableEarMarkAmount;
	}

	@Override
	public String getUpdatableReducePreCredAmount(String existingPreCredAmount, String txnAmount) 
	{
		String updatablePreCredAmount = null;
		try
		{
			double existingPreCredAmt = Double.parseDouble(existingPreCredAmount);
			double txnAmt = Double.parseDouble(txnAmount);
			
			double totalAmt = existingPreCredAmt - txnAmt;
			
			updatablePreCredAmount = Utils.decimalFormat.format(totalAmt);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return updatablePreCredAmount;
	
	}

	@Override
	public String getUpdatableReduceEarMarkAmount(String existingEarMarkAmount, String txnAmount) {

		String updatableEarMarkAmount = null;
		try
		{
			double existingEarMarkAmt = Double.parseDouble(existingEarMarkAmount);
			double txnAmt = Double.parseDouble(txnAmount);
			
			double totalAmt = existingEarMarkAmt - txnAmt;
			
			updatableEarMarkAmount = Utils.decimalFormat.format(totalAmt);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return updatableEarMarkAmount;
	
	}

	@Override
	public String getUpdatableReduceAccountMasterData(String existingAmount, String txnAmount) 
	{
		String updatableFieldValue = null;
		try 
		{
			double existingAmt = Double.parseDouble(existingAmount);
			double txnAmt = Double.parseDouble(txnAmount);
			
			double totalAmt = existingAmt - txnAmt;
			
			updatableFieldValue = Utils.decimalFormat.format(totalAmt);
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return updatableFieldValue;
	}

	@Override
	public int[] updatesBatchEntryOfToAccount(List<AccountCreation> accountCreationlist) throws Exception {
		return accountMasterDao.updatesBatchEntryOfToAccount(accountCreationlist);
	}

	@Override
	public int[] updatesBatchEntryOfFromAccount(List<AccountCreation> accountCreationlist) throws Exception {
		return accountMasterDao.updatesBatchEntryOfFromAccount(accountCreationlist);
	}

	@Override
	public int[] updatesBatchEntryOfLimitsAccountMasterFields(List<AccountCreation> accountCreationlist) throws Exception {
		return accountMasterDao.updatesBatchEntryOfLimitsAccountMasterFields(accountCreationlist);
	}

	@Override
	public AccountCreation saveAutoCreationInfo(AccountCreation accountCreation, AccountTypeMaster accountTypeMaster) 
	{
		try 
		{
			accountCreation.setBirthDate(accountCreation.getBirthDate());
			accountCreation.setStrDateOfCreation(new Date());
			
			accountCreation = saveAccountInformation(accountCreation);				
			if (accountCreation.getStrID() != null) 
			{
				//Added Changes for Nigeria based Start
				if("NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
				{
					if ( !(accountTypeMaster.getStrAccountTypeCategory().equalsIgnoreCase("C"))) 
					{
						TierAccountMaster tierAccountMaster = new TierAccountMaster();
						
						tierAccountMaster.setStrCustId(accountCreation.getStrCustId());
						tierAccountMaster.setStrAccountNo(accountCreation.getStrAccountNumber());
						tierAccountMaster.setStrAccountType(accountCreation.getStrAccountType());
						tierAccountMaster.setStrMobileNo(accountCreation.getStrMobileNo());
						tierAccountMaster.setStrCreatedBy(accountCreation.getStrCreatedBy());
						
						tierAccountMasterService.saveTierAccountMaster(tierAccountMaster);
					}
				}
				//Added Changes for Nigeria based End
				if(!"NIGERIA".equalsIgnoreCase(CommonConstants.applicationName)) 
				{
					//Added for Updating Last Account Number Start				
					accountTypeMaster.setStrLastAccNumber(accountCreation.getStrAccountNumber());
					int i = accountTypeMasterService.updateLastAccountNumber(accountTypeMaster);
					System.out.println("Response of Updated Last Account Number::"+i);
					//Added for Updating Last Account Number End
				}
					
				//condition to create wallet based on allow wallet Start
				if (accountTypeMaster.getStrIsAllowWallet().equalsIgnoreCase("Y"))  
				{
					createSubAccountForWallet(accountCreation);
				}
				//condition to create wallet based on allow wallet End
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountCreation;	
	}
		
	@Override
	public AccountCreation getAccountLimitInfoToCompareTransferAmount(AccountCreation accountCreation) {
		return accountMasterDao.getAccountLimitInfoToCompareTransferAmount(accountCreation);
	}

	@Override
	public AccountCreation getCumlativeBalanceCompareTransAmt(AccountCreation accountCreation) {		
		return accountMasterDao.getCumlativeBalanceCompareTransAmt(accountCreation);
	}

	@Override
	public int updateAccountBalanceWithoutAccountType(AccountCreation accountCreation) throws Exception {
		return accountMasterDao.updateAccountBalanceWithoutAccountType(accountCreation);
	}

	//added by sunil Y , 2023-07-10 started
	@Override
	public boolean isAccountAlreadyExistBasedOnType(AccountMaster accountMaster) 
	{
		boolean isAccountExist = false;
		try 
		{
			AccountMaster accountMasterObj = accountMasterDao.getAccountTypeIsExist(accountMaster);
			if(accountMasterObj != null && accountMasterObj.getStrStatus() != null) 
			{
				if(accountMasterObj.getStrStatus().equalsIgnoreCase("Active")) 
				{
					isAccountExist = true;
				}
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return isAccountExist;
	}
	
	@Override
	public CustomerByAccountResponse getGLAccountInfoByAccountNo(GLAccountTypeMaster glAccountTypeMaster) {
		return accountMasterDao.getGLAccountInfoByAccountNo(glAccountTypeMaster);
	}

	@Override
	public CustomerByAccountResponse getGLAccountInfoByAccountNoForNonNigeria(GLAccountTypeMaster glAccountTypeMaster) {
		return accountMasterDao.getGLAccountInfoByAccountNoForNonNigeria(glAccountTypeMaster);
	}
	
	@Override
	public List<AccountCreation> getAccoutBalanceList(AccountCreation accountCreation) 
	{
		return accountMasterDao.getAccoutBalanceList(accountCreation);
	}
	
	@Override
	public ProcessWebResponse getIssuedAccuntBasedOnCardLinkedPaginationData(AccountCreation accountCreation,
			long pageno, long rwcount) {
		ProcessWebResponse processResponse = accountMasterDao.getIssuedAccuntBasedOnCardLinkedPaginationData(accountCreation,pageno,rwcount);
		return processResponse;
	}
	
	@Override
	public ProcessWebResponse getAccountInformationListPaginationData(AccountCreation accountCreation, long pageno,
			long rwcount) {
		
		ProcessWebResponse processResponse = accountMasterDao.getAccountInformationListPaginationData(accountCreation,pageno,rwcount);
		return processResponse;
	}

	@Override
	public ProcessWebResponse getAccountInformationListByTypesPaginationData(AccountCreation accountCreation,
			long pageno, long rwcount) {
		ProcessWebResponse processResponse =  accountMasterDao.getAccountInformationListByTypesPaginationData(accountCreation,pageno,rwcount);
		return processResponse;
	}
	
	@Override 
	public ProcessWebResponse getAccoutBalanceListPagination(AccountCreation accountCreation,String pageno, String rwCount) 
	{
		int offset = Utils.getOffsetValue(pageno,rwCount);
		ProcessWebResponse processResponse = accountMasterDao.getAccoutBalanceList(accountCreation,pageno,offset);
		double pageCount = processResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
		if(String.valueOf(pageCount).lastIndexOf(".") > 0)
		{
			String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
			if((Utils.stringToInt(pageCnt.substring(pageCnt.length()-1)) > 0))
			{
				pageCount = Double.parseDouble(pageCnt)+1;
			}
		}
		processResponse.setPageCount(pageCount);
		return processResponse;
	}
	
		@Override
	public int createSubAccountForMultiCurrency(AccountCreation accountCreation) {
		int result = 0;
		try 
		{
			String accountNumber = accountCreation.getStrAccountNumber();
			String strCreatedBy = accountCreation.getStrCreatedBy();
			
			List<MultiCurrencyWalletAccountTypeMaster> listDataAccountTypeWisePriorityWallet = getAccountTypeWisePriorityWallet(accountCreation) ;
			
			if (listDataAccountTypeWisePriorityWallet!=null && listDataAccountTypeWisePriorityWallet.size() > 0) 
			{
				List<MultiCurrencyWalletAccountMaster> listOfCurrecnyAccountMasters = new ArrayList<MultiCurrencyWalletAccountMaster>();
				
				for (MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallet : listDataAccountTypeWisePriorityWallet) 
				{
					MultiCurrencyWalletAccountMaster multiCurrencyWalletAccountMaster = new MultiCurrencyWalletAccountMaster();
					
					multiCurrencyWalletAccountMaster.setStrCreatedBy(strCreatedBy);
					multiCurrencyWalletAccountMaster.setStrCreatedDate(new Date());
		
					multiCurrencyWalletAccountMaster.setStrAccountType(accountWisePriorityWallet.getStrAccountType());
					multiCurrencyWalletAccountMaster.setStrAccountNumber(accountNumber);
					multiCurrencyWalletAccountMaster.setStrCurrencyCode(accountWisePriorityWallet.getStrCurrencyCode());					
					multiCurrencyWalletAccountMaster.setStrClosingBalance(accountCreation.getStrClosingBalance());
					multiCurrencyWalletAccountMaster.setStrPriority(accountWisePriorityWallet.getStrPriority());
					
					String currencyAccNo = multiCurrencyWalletAccountService.generateMultiCurrencyAccountNumber(multiCurrencyWalletAccountMaster);
					multiCurrencyWalletAccountMaster.setStrCurrencyWalletAccountNumber(currencyAccNo);
					
					listOfCurrecnyAccountMasters.add(multiCurrencyWalletAccountMaster);
				}
				
				if (listOfCurrecnyAccountMasters.size() > 0) 
				{
					result = multiCurrencyWalletAccountService.createWalletAccountBasedOnCurrencyWise(listOfCurrecnyAccountMasters);
					if (result > 0) 
					{
						return result;
					}
				}
			}
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return result;
	}
	
	
	private List<MultiCurrencyWalletAccountTypeMaster> getAccountTypeWisePriorityWallet(AccountCreation accountCreation) 
	{
		List<MultiCurrencyWalletAccountTypeMaster> listData = null;
		try 
		{
			MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallet = new MultiCurrencyWalletAccountTypeMaster();
			accountWisePriorityWallet.setStrAccountType(accountCreation.getStrAccountType());
			
			listData = multiCurrencyWalletAccountTypeService.getAccountTypeWiseMultiCurrencyWalletList(accountWisePriorityWallet);
			
			if (listData != null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return listData;
	}

	@Override
	public AccountCreation getAccountDetails(AccountCreation accountMaster) 
	{
		return accountMasterDao.getAccountDetails(accountMaster);
		
	}

	@Override
	public ProcessResponse createMultipeAccountMaster(CustomerIdCreation customerIdCreation,
			List<AccountTypeMaster> accountTypeObject, ProcessResponse processResponse,
			OnBoardingRequest onBoardingRequest) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int updatesPreCredAndAccountBalance(AccountCreation accountCreation) throws Exception 
	{
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	@Override
	public AccountCreation getAccountInformationForLinkage(AccountCreation accountCreation) 
	{
		return accountMasterDao.getAccountInformationForLinkage(accountCreation);
	}
	
	//added by ankit for Dashboard - [discarded]
	@Override
	public ProcessWebResponse getTotalAccountCount(AccountCreation accountCreation) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		String strStatus = accountCreation.getStrStatus();
		if( ( strStatus == null || strStatus.trim().isEmpty() ) && accountCreation.getFromDate().trim().isEmpty() && accountCreation.getToDate().trim().isEmpty() )
		{
			Integer totalAccountCount = accountMasterDao.getTotalAccountCount(accountCreation);
			List<Map<String,Object>> totalAccountCountList = accountMasterDao.getTotalAccountCountList(accountCreation);
			processWebResponse.setAllAccountsCount(totalAccountCountList);
			processWebResponse.setCount(totalAccountCount.toString());
			
			if(totalAccountCount > 0)
			{
				processWebResponse.setMessage("Total  Account Count");
				processWebResponse.setStatus("Success");
				processWebResponse.setCode("S0000");
			}
			else
			{
				processWebResponse.setMessage("Total  Account Count");
				processWebResponse.setStatus("Error");
				processWebResponse.setCode("E0000");
			}
		}
		else if( ( strStatus == null || strStatus.trim().isEmpty() ) && !accountCreation.getFromDate().trim().isEmpty() 
				&& !accountCreation.getToDate().trim().isEmpty())
		{
			Integer totalAccountCount = accountMasterDao.getTotalAccountCount(accountCreation);
			List<Map<String,Object>> totalAccountCountList = accountMasterDao.getTotalAccountCountListByDate(accountCreation);
			processWebResponse.setAllAccountsCount(totalAccountCountList);
			processWebResponse.setCount(totalAccountCount.toString());
			if(totalAccountCount > 0)
			{
				processWebResponse.setMessage("Total  Account Count");
				processWebResponse.setStatus("Success");
				processWebResponse.setCode("S0000");
			}
			else
			{
				processWebResponse.setMessage("Total  Account Count");
				processWebResponse.setStatus("Error");
				processWebResponse.setCode("E0000");
				
			}
		}
		else if(strStatus.trim().equalsIgnoreCase("Active"))
		{
			Integer totalActiveAccountCount = accountMasterDao.getTotalAccountCountByAccountStatus(accountCreation);
			processWebResponse.setCount(totalActiveAccountCount.toString());
			processWebResponse.setMessage("Total Active Accounts");
			processWebResponse.setStatus("Success");
			processWebResponse.setCode("S0000");
		}
		else if(strStatus.trim().equalsIgnoreCase("Dormant"))
		{
			Integer totalDormantAccountCount = accountMasterDao.getTotalAccountCountByAccountStatus(accountCreation);
			processWebResponse.setCount(totalDormantAccountCount.toString());
			processWebResponse.setMessage("Total Dormat Accounts");
			processWebResponse.setStatus("Success");
			processWebResponse.setCode("S0000");
		}
		
		else if(strStatus.trim().equalsIgnoreCase("PreClosure"))
		{
			Integer totalPreClosureAccountCount = accountMasterDao.getTotalAccountCountByAccountStatus(accountCreation);
			processWebResponse.setCount(totalPreClosureAccountCount.toString());
			processWebResponse.setMessage("Total PreClosed Accounts");
			processWebResponse.setStatus("Success");
			processWebResponse.setCode("S0000");
		}
		else if(strStatus.trim().equalsIgnoreCase("Closed"))
		{
			Integer totalClosedAccountCount = accountMasterDao.getTotalAccountCountByAccountStatus(accountCreation);
			processWebResponse.setCount(totalClosedAccountCount.toString());
			processWebResponse.setMessage("Total Closed Accounts");
			processWebResponse.setStatus("Success");
			processWebResponse.setCode("S0000");
		}
		else
		{
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setStatus("Error");
			processWebResponse.setCode("E0000");
		}
		return processWebResponse;
	}
	//added by ankit for Dashboard -
	
	
	//added new by ankit for dashboard
	@Override
	public ProcessWebResponse getTotalAccountCountNew(AccountCreation accountCreation) 
	{
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			List<Map<String,Object>> totalAccountCountList = accountMasterDao.getTotalAccountCountListNew(accountCreation);
			processWebResponse.setAllAccountsCount(totalAccountCountList);
			Long totalCount = (Long)totalAccountCountList.get(0).get("totalCount");
			if(totalCount > 0)
			{
				processWebResponse.setMessage("Total  Account Count");
				processWebResponse.setStatus("Success");
				processWebResponse.setCode("S0000");
				processWebResponse.setCount(totalCount.toString());
			}
			else
			{
				
				processWebResponse.setMessage("Total  Account Count");
				processWebResponse.setStatus("Error");
				processWebResponse.setCode("E0000");
				processWebResponse.setCount(totalCount.toString());
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setStatus("Error");
			processWebResponse.setCode("E0000");
		}
		return processWebResponse;
	}
	//added new by ankit for dashboard
	
	//added new by ankit for dashboard

		@Override
		public List<DashboardResponse> getTotalAccountCountNewForGraph(AccountCreation accountCreation) 
		{
			List<DashboardResponse> dashboardResponseList = new ArrayList<>();
			try
			{
				List<Map<String,Object>> totalAccountCountList = accountMasterDao.getTotalAccountCountListNewForGraph(accountCreation);
				
				Map<String, Object> map = totalAccountCountList.get(0);
				
				
				DashboardResponse dashboardResponseObj1 = new DashboardResponse();
				dashboardResponseObj1.setStatus("Active");
				dashboardResponseObj1.setCount(map.get("Active").toString());
				dashboardResponseList.add(dashboardResponseObj1);
				
				DashboardResponse dashboardResponseObj2 = new DashboardResponse();
				dashboardResponseObj2.setStatus("Dormant");
				dashboardResponseObj2.setCount(map.get("Dormant").toString());
				dashboardResponseList.add(dashboardResponseObj2);
				
				DashboardResponse dashboardResponseObj3 = new DashboardResponse();
				dashboardResponseObj3.setStatus("PreClosure");
				dashboardResponseObj3.setCount(map.get("PreClosure").toString());
				dashboardResponseList.add(dashboardResponseObj3);
				
				DashboardResponse dashboardResponseObj4 = new DashboardResponse();
				dashboardResponseObj4.setStatus("Closed");
				dashboardResponseObj4.setCount(map.get("Closed").toString());
				dashboardResponseList.add(dashboardResponseObj4);
				
			}
			catch(Exception e)
			{
				e.printStackTrace();
				
			}
			return dashboardResponseList;
		}
		//added new by ankit for dashboard

		@Override
		public ProcessWebResponse getacctBalanceSearchList(String keyword, String pageno, String rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try
			{
				int offset = Utils.getOffsetValue(pageno,rwcount);
				processWebResponse = accountMasterDao.getacctBalanceSearchList(keyword,pageno,offset);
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
		public ProcessWebResponse getInstantAcctSearchList(String keyword, String pageno, String rwcount)
		{
			ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try
			{
				int offset = Utils.getOffsetValue(pageno,rwcount);
				processWebResponse = accountMasterDao.getInstantAcctSearchList(keyword,pageno,offset);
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

