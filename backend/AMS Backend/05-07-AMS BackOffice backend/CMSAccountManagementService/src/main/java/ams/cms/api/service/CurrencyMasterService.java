package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.CurrencyMaster;
import ams.cms.util.ProcessWebResponse;

public interface CurrencyMasterService {

	CurrencyMaster addCurrency(CurrencyMaster currencyMaster ) throws Exception;
	
	Boolean alreadyExist(CurrencyMaster currencyMaster);
	
	Boolean updateCurrencyMaster(CurrencyMaster currencyMaster);
	
	Boolean isBaseCountryExists(CurrencyMaster currencyMaster);
	
	List<CurrencyMaster> getCurrencyList();

	boolean IsGLAccTypeAlreadyExist(CurrencyMaster currencyMaster);

	ProcessWebResponse getCurrencySearchList(String keyword, String pageno, String rwcount);
}
