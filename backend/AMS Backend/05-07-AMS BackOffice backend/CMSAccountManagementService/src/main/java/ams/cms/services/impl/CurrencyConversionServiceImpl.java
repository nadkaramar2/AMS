package ams.cms.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import ams.cms.dao.CurrencyConversionDao;
import ams.cms.model.CurrencyConversionTable;
import ams.cms.services.CurrencyConversionService;

@Service
public class CurrencyConversionServiceImpl implements CurrencyConversionService 
{
	@Autowired
	private CurrencyConversionDao currencyConversionDao;
	
	/*@Override
	public boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable) {
	
		return currencyConversionDao.isCurrencyConversionAlreadyExit(currencyConversionTable);
	}*/
	
	
	@Override
	public CurrencyConversionTable addCurrencyConversionData(CurrencyConversionTable currencyConversionTable)
	{	
		currencyConversionDao.save(currencyConversionTable);
		return currencyConversionTable;
	
	}

	@Override
	public boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable) {
		
		return currencyConversionDao.isCurrencyConversionAlreadyExit(currencyConversionTable);
	}


}
