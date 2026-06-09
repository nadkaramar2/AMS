package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.TillManager;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

public interface TillManagerService {
	
	TillManager addTillManager(TillManager tillManager);
	
	TillManager getAccountInformation(TillManager tillManager) ;
	
	ProcessResponse createTillManagerData(TillManager tillManager);
	
	public List<TillManager> getTillManagerList(TillManager tillManager);

	ProcessWebResponse getTillManagersData(TillManager tillManager, String pageno, String rwcount);

	ProcessWebResponse getTillManagerSerch(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);
}
	