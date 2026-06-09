package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.AccountsInfoMaster;
import ams.cms.dao.generic.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface AccountsInfoMasterDao extends GenericDao<AccountsInfoMaster> 
{
	AccountsInfoMaster getAccountsInfoMasterInstanceBasedOnAccountNumber(AccountsInfoMaster accountsInfoMaster);
	
	int updateAccountsInfoMaster(AccountsInfoMaster accountsInfoMaster);
	
	//added 
	List<AccountsInfoMaster> getMerchantAccountsInfoForSettlementByAccountNumber(AccountsInfoMaster accountsInfoMaster);
	//added 

	//added 
	int updateSettledDataByAccountNumber(AccountsInfoMaster accountsInfoMaster);
	//added 
		
	ProcessWebResponse getAccountsInfoData(AccountsInfoMaster accountsInfoMaster ,String pageNo ,int rowCount);
	
	int updateCollectedBalanceByAccountNumber(AccountsInfoMaster accountsInfoMaster); // Added by Pramod S [To update total collected balance for merchant txns] on 02-02-2024

	AccountsInfoMaster getAccountsInfoDataByAccNumber(AccountsInfoMaster accountsInfoMaster) throws Exception; // Added by Pramod S [To get account Infoo ] on 08-02-2024

	ProcessWebResponse getAccountInfoStatementSearch(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
}



