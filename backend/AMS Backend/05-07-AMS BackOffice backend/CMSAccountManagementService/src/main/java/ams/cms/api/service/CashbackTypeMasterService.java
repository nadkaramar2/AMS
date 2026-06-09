package ams.cms.api.service;

import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;


public interface CashbackTypeMasterService 
{

	ProcessResponse createCashbackTypeCreation(CashbackTypeMaster cashbackTypeMaster);

	ProcessResponse viewCashbackTypeCreation();

	ProcessResponse updateTypeCreation(CashbackTypeMaster cashbackTypeMaster);

	ProcessWebResponse getCashBackTypeSearchList(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
	
	
	

}
