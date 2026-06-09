package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.CurrencyMaster;
import ams.cms.dao.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface CurrencyMasterDao extends GenericDao<CurrencyMaster> {
	
	Boolean alreadyExist(CurrencyMaster currencyMaster);
	
	Boolean updateCurrencyMaster(CurrencyMaster currencyMaster);
	
	Boolean isBaseCountryExists(CurrencyMaster currencyMaster);
	
	List<CurrencyMaster> getCurrencyList();

	boolean IsGLAccTypeAlreadyExist(CurrencyMaster currencyMaster);

	ProcessWebResponse getCurrencySearchList(String keyword, String pageno, int offset);
}
