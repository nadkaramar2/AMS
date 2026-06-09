package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.MultiCurrencyWalletAccountTypeDao;
import ams.cms.model.MultiCurrencyWalletAccountTypeMaster;
import ams.cms.services.MultiCurrencyWalletAccountTypeService;

@Service
public class MultiCurrencyWalletAccountTypeServiceImpl implements MultiCurrencyWalletAccountTypeService
{
	@Autowired
	MultiCurrencyWalletAccountTypeDao multiCurrencyWalletAccountTypeDao;
	
	@Override
	public MultiCurrencyWalletAccountTypeMaster insertEntryForAccountWisePriorityWallet(MultiCurrencyWalletAccountTypeMaster multiCurrencyWalletAccountTypeMaster) {
		
		  multiCurrencyWalletAccountTypeDao.save(multiCurrencyWalletAccountTypeMaster);
		  return multiCurrencyWalletAccountTypeMaster;
	}

	@Override
	public List<MultiCurrencyWalletAccountTypeMaster> getAccountTypeWiseMultiCurrencyWalletList(MultiCurrencyWalletAccountTypeMaster multiCurrencyWalletAccountTypeMaster) 
	{
		return multiCurrencyWalletAccountTypeDao.getAccountTypeWiseMultiCurrencyWalletList(multiCurrencyWalletAccountTypeMaster);
	}

}
