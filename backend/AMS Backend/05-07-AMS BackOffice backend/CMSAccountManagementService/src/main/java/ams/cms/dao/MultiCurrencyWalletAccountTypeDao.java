package ams.cms.dao;

import java.util.List;

import ams.cms.model.MultiCurrencyWalletAccountTypeMaster;

public interface MultiCurrencyWalletAccountTypeDao extends GenericDao<MultiCurrencyWalletAccountTypeMaster>
{
	List<MultiCurrencyWalletAccountTypeMaster> getAccountTypeWiseMultiCurrencyWalletList(MultiCurrencyWalletAccountTypeMaster accountWisePriorityWallet);
}
