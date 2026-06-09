package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.MultiCurrencyWalletAccountDao;
import ams.cms.model.MultiCurrencyWalletAccountMaster;
import ams.cms.services.MultiCurrencyWalletAccountService;

@Service
public class MultiCurrencyWalletAccountServiceImpl implements MultiCurrencyWalletAccountService 
{
	@Autowired
	MultiCurrencyWalletAccountDao multiCurrencyWalletAccountDao;
	
	@Override
	public String generateMultiCurrencyAccountNumber(MultiCurrencyWalletAccountMaster multiCurrencyWalletAccountMaster) 
	{
		String multiCurrencyAccountNumber = null;
		try 
		{
			multiCurrencyAccountNumber = multiCurrencyWalletAccountMaster.getStrAccountNumber() + multiCurrencyWalletAccountMaster.getStrCurrencyCode();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("MultiCurrencyWalletAccountServiceImpl.generateMultiCurrencyAccountNumber()"+e);
		}
		return multiCurrencyAccountNumber;
	}

	@Override
	public int createWalletAccountBasedOnCurrencyWise(List<MultiCurrencyWalletAccountMaster> listOfCurrecnyAccountMasters) 
	{
		int response = 0;
		try 
		{
			int[] responseArr = multiCurrencyWalletAccountDao.batchEntryOfMultiCurrecnyWalletAccountMaster(listOfCurrecnyAccountMasters);
			if (responseArr != null && responseArr.length > 0)
			{
				response = responseArr.length;
				return response;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return response;
	}


}
