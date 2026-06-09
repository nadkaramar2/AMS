package ams.cms.services;


import ams.cms.model.CurrencyConversionTable;

public interface CurrencyConversionService {

//	boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable);

	CurrencyConversionTable addCurrencyConversionData(CurrencyConversionTable currencyConversionTable);

	boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable);

}
