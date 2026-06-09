package ams.cms.dao;

import java.util.List;

import ams.cms.model.AccountTypeWiseWalletMaster;
import ams.cms.util.ProcessWebResponse;

public interface AccountTypeWiseWalletDao extends GenericDao<AccountTypeWiseWalletMaster>
{
	int[] batchEntryforAccountTypeWiseWallet(List<AccountTypeWiseWalletMaster> listOfAccountTypeWiseWalletMasters);
	
	List<AccountTypeWiseWalletMaster> getAccountTypeWiseWalletMasterList(AccountTypeWiseWalletMaster accountTypeWiseWalletMaster);

	ProcessWebResponse getAccountTypeWiseWalletMasterListPaginationData(AccountTypeWiseWalletMaster accountTypeWiseWalletMaster, long pageno, long rwcount);
}
