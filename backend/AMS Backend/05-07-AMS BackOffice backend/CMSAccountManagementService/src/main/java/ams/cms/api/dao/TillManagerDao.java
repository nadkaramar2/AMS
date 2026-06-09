package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.TillManager;
import ams.cms.dao.generic.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface TillManagerDao extends GenericDao<TillManager>
{
	public TillManager getAccountInformation(TillManager tillManager) ;
	
	public List<TillManager> getTillManagerList(TillManager tillManager);

	public ProcessWebResponse getTillManagersData(TillManager tillManager, String pageNo, int offset);

	public ProcessWebResponse getTillManagerSerch(String keyword, String fromDate, String toDate, String pageno,
			int offset);
}
