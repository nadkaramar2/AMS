package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.ApiEndPointLogConfig;
import ams.cms.api.model.ApiEndPointModule;
import ams.cms.dao.generic.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface ApiEndPointLogConfigDao extends GenericDao<ApiEndPointLogConfig> 
{
	public List<ApiEndPointLogConfig> getApiEndPointLogConfigList(ApiEndPointLogConfig apiEndPointLogConfig);
	
	public boolean isEndPointExist(ApiEndPointLogConfig apiEndPointLogConfig);
	
	public ProcessWebResponse getApiEndPointsDataWithPagination (ApiEndPointLogConfig apiEndPointLogConfig ,String pageNo ,int offset);

	int updateApiEndPointsData(ApiEndPointLogConfig apiEndPointLogConfig);
	
	public List<ApiEndPointModule> getApiEndPointModulesData(ApiEndPointModule ApiEndPointModule);
	
	public ApiEndPointLogConfig getApiEndPointsDataByID(ApiEndPointLogConfig apiEndPointLogConfig);

	public ProcessWebResponse getApiEndPointsDataSearch(String keyword, String rwcount, int offset);
}
