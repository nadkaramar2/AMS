package ams.cms.api.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.ApiEndPointLogConfigDao;
import ams.cms.api.model.ApiEndPointLogConfig;
import ams.cms.api.model.ApiEndPointModule;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;


@Repository
public class ApiEndPointLogConfigDaoImpl extends AbstractGenericDao<ApiEndPointLogConfig> implements ApiEndPointLogConfigDao 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ApiEndPointLogConfigDaoImpl.class);
	
	@Autowired
	private	JdbcTemplate jdbcTemplate;

	@SuppressWarnings("unchecked")
	@Override
	public List<ApiEndPointLogConfig> getApiEndPointLogConfigList(ApiEndPointLogConfig apiEndPointLogConfig) 
	{
		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if(apiEndPointLogConfig.getParticipantId() != null && apiEndPointLogConfig.getParticipantId().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("participantId",apiEndPointLogConfig.getParticipantId().trim()));
			   isCriteriaExist = true;
			}
			
			if (isCriteriaExist) 
			{
				List<ApiEndPointLogConfig> apiEndPointLogConfigs = (List<ApiEndPointLogConfig>) criteria.list();
				if (apiEndPointLogConfigs !=null && apiEndPointLogConfigs.size() > 0) 
				{
					return apiEndPointLogConfigs;
				}
			}
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean isEndPointExist(ApiEndPointLogConfig apiEndPointLogConfig) {
		
		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if(apiEndPointLogConfig.getApiEndpoint() != null && apiEndPointLogConfig.getApiEndpoint().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("apiEndpoint",apiEndPointLogConfig.getApiEndpoint().trim()));
			   isCriteriaExist = true;
			}
			
			if (isCriteriaExist) 
			{
				List<ApiEndPointLogConfig> apiEndPointLogConfigs = (List<ApiEndPointLogConfig>) criteria.list();
				if (apiEndPointLogConfigs !=null && apiEndPointLogConfigs.size() > 0) 
				{
					return true;
				}
			}
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return false;
	}

	@Override
	public ProcessWebResponse getApiEndPointsDataWithPagination(ApiEndPointLogConfig apiEndPointLogConfig,
			String rowCount, int offSet) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try {
			StringBuilder sqlQuery=new StringBuilder(" SELECT (SELECT COUNT(*) from api_end_point_log_config ) AS strTotalCount,");
			sqlQuery.append("api.id AS id , api.api_endpoint AS apiEndpoint ,api.api_endpoint_module AS apiEndpointModule , ");
			sqlQuery.append("api.api_name AS apiName ,api.api_description AS apiDescription ,api.log_enabled AS logEnabled , ");
			sqlQuery.append("api.log_enabled_count AS logEnabledCount ,api.created_date AS createdDate ,api.updated_date AS updatedDate ");
			sqlQuery.append("FROM api_end_point_log_config api ");
			sqlQuery.append("order by api.id desc LIMIT "+rowCount+" OFFSET "+offSet+" ");
			
			System.out.println(sqlQuery);
			
			List<ApiEndPointLogConfig> apiEndPointLogConfigs = this.jdbcTemplate.query(sqlQuery.toString(),
			(RowMapper) new BeanPropertyRowMapper(ApiEndPointLogConfig.class),
					new Object[] { });
			
			if (apiEndPointLogConfigs.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setStatus("Failed");
				processResponse.setCode("E0000");
				processResponse.setTotalElementsSize(0.0);
				
			}
		  else {
			    processResponse.setCode("S0000");
			    processResponse.setApiEndPointLogConfigs(apiEndPointLogConfigs);				
			    processResponse.setTotalElementsSize(apiEndPointLogConfigs.get(0).getStrTotalCount());
				return processResponse;
			}
		 
		} catch (Exception e) {
			e.printStackTrace();
			processResponse.setMessage("Data Not Found");
			processResponse.setStatus("Failed");
			processResponse.setCode("E0000");
			processResponse.setTotalElementsSize(0.0);
		}
		return null;
	}

	@Override
	public int updateApiEndPointsData(ApiEndPointLogConfig apiEndPointLogConfig) {
		
		int count = 0;
		try
		{
			List<Object> objectList = new ArrayList<Object>();
			StringBuilder queryBuilder = new StringBuilder("UPDATE api_end_point_log_config SET ");
			
			if(apiEndPointLogConfig.getLogEnabled() !=null && apiEndPointLogConfig.getLogEnabled().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("log_enabled = ").append("?");
				objectList.add(apiEndPointLogConfig.getLogEnabled());
			}
			if(apiEndPointLogConfig.getLogEnabledCount() > 0 )
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("log_enabled_count = ").append("?");
				int logEnabledCount = apiEndPointLogConfig.getLogEnabledCount() + 1;
				objectList.add(logEnabledCount);
			}
			if (apiEndPointLogConfig.getUpdatedDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("updated_date = ").append("?");
				apiEndPointLogConfig.setUpdatedDate(Utils.getCurrentDate());
				objectList.add(apiEndPointLogConfig.getUpdatedDate());
			}
			
			queryBuilder.append(" WHERE api_endpoint = ").append("?");
			
			objectList.add(apiEndPointLogConfig.getApiEndpoint());
						
			Object[] object = objectList.toArray();
			
			System.out.println(queryBuilder.toString());
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			
			return count;
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(ex));
		}
		return count;
	}

	@Override
	public List<ApiEndPointModule> getApiEndPointModulesData(ApiEndPointModule ApiEndPointModule) 
	{
		try 
		{
			StringBuilder sqlQuery=new StringBuilder(" SELECT * FROM api_end_point_module ");
			sqlQuery.append("where participant_id = '"+ApiEndPointModule.getParticipantId().trim()+"' ");
						
			List<ApiEndPointModule> ApiEndPointModuleList = this.jdbcTemplate.query(sqlQuery.toString(),(RowMapper) new BeanPropertyRowMapper(ApiEndPointModule.class),new Object[] { });
			
			return ApiEndPointModuleList;
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public ApiEndPointLogConfig getApiEndPointsDataByID(ApiEndPointLogConfig apiEndPointLogConfig) 
	{

		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if(apiEndPointLogConfig.getId() != null && apiEndPointLogConfig.getId() > 0) 
			{
			   criteria.add(Restrictions.eq("id",apiEndPointLogConfig.getId()));
			   isCriteriaExist = true;
			}
			
			if (isCriteriaExist) 
			{
				List<ApiEndPointLogConfig> apiEndPointLogConfigs = (List<ApiEndPointLogConfig>) criteria.list();
				if (apiEndPointLogConfigs !=null && apiEndPointLogConfigs.size() > 0) 
				{
					return apiEndPointLogConfigs.get(0);
				}
			}
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public ProcessWebResponse getApiEndPointsDataSearch(String keyword, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sb = new StringBuilder();
			sb.append("SELECT ");
			sb.append("(SELECT COUNT(*) FROM api_end_point_log_config api ");
			sb.append("WHERE api.api_endpoint LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.api_endpoint_module LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.api_name LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.api_description LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.log_enabled LIKE '%");
			sb.append(keyword);
			sb.append("%' ) AS strTotalCount,");
			sb.append("api.api_endpoint AS apiEndpoint,");
			sb.append("api.api_endpoint_module AS apiEndpointModule,");
			sb.append("api.api_name AS apiName,");
			sb.append("api.api_description AS apiDescription,");
			sb.append("api.log_enabled AS logEnabled ");
			sb.append("FROM api_end_point_log_config api ");
			sb.append("WHERE api.api_endpoint LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.api_endpoint_module LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.api_name LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.api_description LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR api.log_enabled LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("order by api.api_name desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sb.toString());
 		    List<ApiEndPointLogConfig> apiEndPointLogConfigSearch = this.jdbcTemplate.query(sb.toString(),
		    new BeanPropertyRowMapper<ApiEndPointLogConfig>(ApiEndPointLogConfig.class),
			new Object[] {});
		    if (apiEndPointLogConfigSearch.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setApiEndPointLogConfigSearch(apiEndPointLogConfigSearch);
					processResponse.setTotalElementsSize(apiEndPointLogConfigSearch.get(0).getStrTotalCount());
					return processResponse;
				}
			}
			catch (Exception e)
			{
				processResponse.setMessage("Internal Server Error");
				e.printStackTrace();
			}
		return processResponse;
	}

}
