package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.ApiEndPointLogConfig;
import ams.cms.api.model.ApiEndPointModule;
import ams.cms.api.model.ExternalServiceUrlMaster;
import ams.cms.dao.generic.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface ExternalServiceUrlDao extends GenericDao<ExternalServiceUrlMaster> 
{	
	public boolean isEndPointExist(ExternalServiceUrlMaster externalServiceUrlMaster);
	
	public ProcessWebResponse getExtServiceUrlDataWithPagination (ExternalServiceUrlMaster externalServiceUrlMaster ,String pageNo ,int offset);

	int updateExtServiceUrlData(ExternalServiceUrlMaster externalServiceUrlMaster);
	
	public ExternalServiceUrlMaster getExtServiceUrlDataByID(ExternalServiceUrlMaster externalServiceUrlMaster);

	public ProcessWebResponse getExtServiceUrlSearch(String keyword, String fromDate, String toDate, String pageno,
			int offset);
}
