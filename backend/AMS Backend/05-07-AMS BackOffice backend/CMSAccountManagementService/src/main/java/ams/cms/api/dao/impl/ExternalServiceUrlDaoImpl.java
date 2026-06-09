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

import ams.cms.api.dao.ExternalServiceUrlDao;
import ams.cms.api.model.ExternalServiceUrlMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;


@Repository
public class ExternalServiceUrlDaoImpl extends AbstractGenericDao<ExternalServiceUrlMaster> implements ExternalServiceUrlDao 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ExternalServiceUrlDaoImpl.class);
	
	@Autowired
	private	JdbcTemplate jdbcTemplate;


	@SuppressWarnings("unchecked")
	@Override
	public boolean isEndPointExist(ExternalServiceUrlMaster externalServiceUriMaster) 
	{
		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if(externalServiceUriMaster.getServiceName() != null && externalServiceUriMaster.getServiceName().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("serviceName",externalServiceUriMaster.getServiceName().trim()));
			   isCriteriaExist = true;
			}
			
			if (isCriteriaExist) 
			{
				List<ExternalServiceUrlMaster> externalServiceMaster = (List<ExternalServiceUrlMaster>) criteria.list();
				if (externalServiceMaster !=null && externalServiceMaster.size() > 0) 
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
	public ProcessWebResponse getExtServiceUrlDataWithPagination(ExternalServiceUrlMaster externalServiceUriMaster, String rowCount, int offSet) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder sqlQuery=new StringBuilder(" SELECT (SELECT COUNT(*) from external_service_uri_master ) AS strTotalCount,");
			sqlQuery.append("esm.id AS id , esm.service_name AS serviceName ,esm.service_url AS serviceUrl , ");
			sqlQuery.append("esm.service_descr AS serviceDescr , esm.created_date AS createdDate ,esm.updated_date AS updatedDate ");
			sqlQuery.append("FROM external_service_uri_master esm ");
			sqlQuery.append("order by esm.id desc LIMIT "+rowCount+" OFFSET "+offSet+" ");
			
			System.out.println(sqlQuery);
			
			List<ExternalServiceUrlMaster> extUrlMaster = this.jdbcTemplate.query(sqlQuery.toString(),
					(RowMapper) new BeanPropertyRowMapper(ExternalServiceUrlMaster.class),
					new Object[] { });
			
			if (extUrlMaster.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setStatus("Failed");
				processResponse.setCode("E0000");
				processResponse.setTotalElementsSize(0.0);
				
			}
		  else {
			    processResponse.setCode("S0000");
			    processResponse.setExternalServiceUrl(extUrlMaster);				
			    processResponse.setTotalElementsSize(extUrlMaster.get(0).getStrTotalCount());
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
	public int updateExtServiceUrlData(ExternalServiceUrlMaster externalServiceUriMaster)
	{
		// TODO Auto-generated method stub
		int count = 0;
		try
		{
			List<Object> objectList = new ArrayList<Object>();
			StringBuilder queryBuilder = new StringBuilder("UPDATE external_service_uri_master SET ");
			
			if(externalServiceUriMaster.getServiceUrl() !=null && externalServiceUriMaster.getServiceUrl().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("service_url = ").append("?");
				objectList.add(externalServiceUriMaster.getServiceUrl());
			}
			
			if(externalServiceUriMaster.getServiceDescr() !=null && externalServiceUriMaster.getServiceDescr().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("service_descr = ").append("?");
				objectList.add(externalServiceUriMaster.getServiceDescr());
			}
			
			if (externalServiceUriMaster.getUpdatedDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("updated_date = ").append("?");
				externalServiceUriMaster.setUpdatedDate(Utils.getCurrentDate());
				objectList.add(externalServiceUriMaster.getUpdatedDate());
			}
			
			queryBuilder.append(" WHERE service_name = ").append("?");
			
			objectList.add(externalServiceUriMaster.getServiceName());
						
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
	public ExternalServiceUrlMaster getExtServiceUrlDataByID(ExternalServiceUrlMaster externalServiceUriMaster) 
	{	
		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if(externalServiceUriMaster.getId() != null && externalServiceUriMaster.getId() > 0) 
			{
			   criteria.add(Restrictions.eq("id",externalServiceUriMaster.getId()));
			   isCriteriaExist = true;
			}
			
			if (isCriteriaExist) 
			{
				List<ExternalServiceUrlMaster> externalUriMaster = (List<ExternalServiceUrlMaster>) criteria.list();
				if (externalUriMaster !=null && externalUriMaster.size() > 0) 
				{
					return externalUriMaster.get(0);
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
	public ProcessWebResponse getExtServiceUrlSearch(String keyword, String fromDate, String toDate, String pageno,int offset) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM external_service_uri_master atm WHERE ");
			sqlQuery.append("atm.service_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.service_url LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.service_descr LIKE '%").append(keyword).append("%' AND atm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append(" atm.id AS id , atm.participant_id AS particiapntId , atm.service_name AS serviceName ,atm.service_url AS serviceUrl,atm.service_descr AS serviceDescr,atm.created_date AS createdDate,  ");
			sqlQuery.append("atm.updated_date AS updatedDate ");
			sqlQuery.append("FROM external_service_uri_master atm WHERE ");
			sqlQuery.append("atm.service_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.service_url LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.service_descr LIKE '%").append(keyword).append("%' AND atm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ");	
			sqlQuery.append("order by atm.created_date desc LIMIT "+pageno+" OFFSET "+offset+" ");
		    System.out.println(sqlQuery.toString());
		    List<ExternalServiceUrlMaster> externalServiceUrl = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<ExternalServiceUrlMaster>(ExternalServiceUrlMaster.class),
			new Object[] {});
		    if (externalServiceUrl.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setExternalServiceUrl(externalServiceUrl);
					processResponse.setTotalElementsSize(externalServiceUrl.get(0).getStrTotalCount());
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
