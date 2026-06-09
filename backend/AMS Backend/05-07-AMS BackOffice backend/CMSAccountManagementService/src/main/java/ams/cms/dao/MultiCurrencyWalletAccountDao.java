package ams.cms.dao;

import java.util.List;

import ams.cms.model.MultiCurrencyWalletAccountMaster;

public interface MultiCurrencyWalletAccountDao 
{
	int[] batchEntryOfMultiCurrecnyWalletAccountMaster(List<MultiCurrencyWalletAccountMaster> listOfCurrecnyAccountMasters);

}
