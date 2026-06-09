package ams.cms.api.service;

import ams.cms.api.model.AccountsInfoMaster;
import ams.cms.model.TransactionTypeModel;
import ams.cms.util.ProcessWebResponse;

import java.util.Date;
import java.util.List;

public interface AccountsInfoMasterService 
{
    AccountsInfoMaster addAccountsInfoMaster(AccountsInfoMaster accountsInfoMaster);
	
	int updateAccountsInfoMaster(String accountNum, String transactionAmount, String transactionMode, String transactionType, Date txnDate);

	//added by ankit [start]
	List<AccountsInfoMaster> getMerchantAccountsInfoMasterForSettlement(AccountsInfoMaster accountsInfoMaster);
	
	int updateSettledDataByAccountNumber(AccountsInfoMaster accountsInfoMaster);
	//added by ankit [end]
	
	void createTableEntryForMonth();
	
	int updateCollectedBalanceByAccountNumber(AccountsInfoMaster accountsInfoMaster , double txnAmount); // Added by Pramod S [To update total collected balance for merchant txns] on 02-02-2024.

	ProcessWebResponse getAccountsInfoData(AccountsInfoMaster accountsInfoMaster, String pageNo, String rowCount);
	
	AccountsInfoMaster getAccountsInfoDataByAccNumber(AccountsInfoMaster accountsInfoMaster) throws Exception;

	ProcessWebResponse getAccountInfoStatementSearch(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
}
