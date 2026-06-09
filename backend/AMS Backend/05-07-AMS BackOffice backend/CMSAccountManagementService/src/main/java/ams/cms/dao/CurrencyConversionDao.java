package ams.cms.dao;


import ams.cms.model.CurrencyConversionTable;

public interface CurrencyConversionDao  extends GenericDao<CurrencyConversionTable>
{

	boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable); 



//boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable);


}