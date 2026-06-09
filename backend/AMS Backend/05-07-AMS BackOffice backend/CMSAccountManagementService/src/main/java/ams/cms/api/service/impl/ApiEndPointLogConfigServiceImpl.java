package ams.cms.api.service.impl;

import java.io.Serializable;
import java.util.List;


import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.ApiEndPointLogConfigDao;
import ams.cms.api.model.ApiEndPointLogConfig;
import ams.cms.api.model.ApiEndPointModule;
import ams.cms.api.service.ApiEndPointLogConfigService;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;


@Service
public class ApiEndPointLogConfigServiceImpl implements ApiEndPointLogConfigService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ApiEndPointLogConfigServiceImpl.class);
	
	@Autowired
	private ApiEndPointLogConfigDao apiEndPointLogConfigDao;

	@Override
	public int saveApiEndPointLogConfig(ApiEndPointLogConfig apiEndPointLogConfig) 
	{
		try 
		{
			apiEndPointLogConfig.setCreatedDate(Utils.getCurrentDate());
			apiEndPointLogConfig.setUpdatedDate(Utils.getCurrentDate());
			apiEndPointLogConfig.setLogEnabledCount(1);
			
			Serializable serializableKey = apiEndPointLogConfigDao.save(apiEndPointLogConfig);
			System.out.println(serializableKey);
			
			String keyString = serializableKey.toString();
			int integerKey = Integer.parseInt(keyString);
			return integerKey;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public List<ApiEndPointLogConfig> getApiEndPointLogConfigList(ApiEndPointLogConfig apiEndPointLogConfig) 
	{
		return apiEndPointLogConfigDao.getApiEndPointLogConfigList(apiEndPointLogConfig);
	}	
	
	@Override
	public boolean isEndPointExist(ApiEndPointLogConfig apiEndPointLogConfig)
	{
		return apiEndPointLogConfigDao.isEndPointExist(apiEndPointLogConfig);
		//return true;
	}

	@Override
	public ProcessWebResponse getApiEndPointsData(ApiEndPointLogConfig apiEndPointLogConfig, String rwcount,String pageno) 
	{
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try {
			int offset = Utils.getOffsetValue(rwcount,pageno);
			processWebResponse=apiEndPointLogConfigDao.getApiEndPointsDataWithPagination(apiEndPointLogConfig,rwcount,offset);
			
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(rwcount);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
			
		} 
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}

	@Override
	public int updateApiEndPointsData(ApiEndPointLogConfig apiEndPointLogConfig) 
	{
		return apiEndPointLogConfigDao.updateApiEndPointsData(apiEndPointLogConfig);
	}

	@Override
	public List<ApiEndPointModule> getApiEndPointModulesData(ApiEndPointModule ApiEndPointModule) 
	{
		return apiEndPointLogConfigDao.getApiEndPointModulesData(ApiEndPointModule);
	}

	@Override
	public ApiEndPointLogConfig getApiEndPointsDataByID(ApiEndPointLogConfig apiEndPointLogConfig)
	{
		return apiEndPointLogConfigDao.getApiEndPointsDataByID(apiEndPointLogConfig);
	}

	@Override
	public ProcessWebResponse getApiEndPointsDataSearch(String keyword, String pageno, String rwcount) 
	{
			ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
			try
			{
				int offset = Utils.getOffsetValue(pageno,rwcount);
				processWebResponse = apiEndPointLogConfigDao.getApiEndPointsDataSearch(keyword,pageno,offset);
				double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
				if(String.valueOf(pageCount).lastIndexOf(".") > 0)
				{
					String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
					pageCount = Double.parseDouble(pageCnt)+1;
				}
		        processWebResponse.setPageCount(pageCount);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return processWebResponse;
	}
}
