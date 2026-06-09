package ams.cms.api.service;

import java.util.List;

import ams.cms.api.model.ApiEndPointLogConfig;
import ams.cms.api.model.ApiEndPointModule;
import ams.cms.model.TransactionTypeModel;
import ams.cms.util.ProcessWebResponse;

public interface ApiEndPointLogConfigService 
{
	public int saveApiEndPointLogConfig(ApiEndPointLogConfig apiEndPointLogConfig);
	
	public List<ApiEndPointLogConfig> getApiEndPointLogConfigList(ApiEndPointLogConfig apiEndPointLogConfig);
	
	public boolean isEndPointExist(ApiEndPointLogConfig apiEndPointLogConfig);
	
	public ProcessWebResponse getApiEndPointsData(ApiEndPointLogConfig apiEndPointLogConfig ,String pageno, String rwcount);

	int updateApiEndPointsData (ApiEndPointLogConfig apiEndPointLogConfig);
	
	public List<ApiEndPointModule> getApiEndPointModulesData(ApiEndPointModule ApiEndPointModule);
	
	public ApiEndPointLogConfig getApiEndPointsDataByID(ApiEndPointLogConfig apiEndPointLogConfig);

	public ProcessWebResponse getApiEndPointsDataSearch(String keyword, String pageno, String rwcount);
}
