package ams.cms.services;

import java.util.List;

import ams.cms.model.AccountTypeWiseWalletMaster;
import ams.cms.util.ProcessWebResponse;

public interface AccountTypeWiseWalletService 
{
	AccountTypeWiseWalletMaster addAccountTypeWiseWallet(AccountTypeWiseWalletMaster accountTypeWiseWalletMaster) throws Exception;
	List<AccountTypeWiseWalletMaster> getAccountTypeWiseWalletMasterList(AccountTypeWiseWalletMaster accountTypeWiseWalletMaster) throws Exception;
	ProcessWebResponse getAccountTypeWiseWalletMasterListPaginationData(AccountTypeWiseWalletMaster accountTypeWiseWalletMaster, long pageno, long rwcount);
}
