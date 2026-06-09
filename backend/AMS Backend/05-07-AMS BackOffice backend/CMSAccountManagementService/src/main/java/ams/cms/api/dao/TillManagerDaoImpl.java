package ams.cms.api.dao;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.TillManagerDao;
import ams.cms.api.model.TillManager;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.dao.impl.AccountMasterDaoImpl;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;

@Repository
public class TillManagerDaoImpl extends AbstractGenericDao<TillManager> implements TillManagerDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountMasterDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public TillManager getAccountInformation(TillManager tillManager) 
	{
		
		try 
		{
			boolean isCriteriaExist = false;
			Criteria criteria = createEntityCriteria();
			if (tillManager.getParticipantId() != null && tillManager.getParticipantId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("participantId", tillManager.getParticipantId().trim()));
				isCriteriaExist = true;
			}
			if (tillManager.getCustId()!=null && tillManager.getCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("custId", tillManager.getCustId().trim()));
				isCriteriaExist = true;
			}
			if (tillManager.getTillMangerAccountType()!=null && tillManager.getTillMangerAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("tillMangerAccountType", tillManager.getTillMangerAccountType().trim()));
				isCriteriaExist = true;
			}
			if (tillManager.getTillMangerAccountNo()!=null && tillManager.getTillMangerAccountNo().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("tillMangerAccountNo", tillManager.getTillMangerAccountNo().trim()));
				isCriteriaExist = true;
			}
			if (tillManager.getStrMobileNo()!=null && tillManager.getStrMobileNo().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strMobileNo", tillManager.getStrMobileNo().trim()));
				isCriteriaExist = true;
			}
			if (tillManager.getCid() != null && tillManager.getCid().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("cid", tillManager.getCid().trim()));
				isCriteriaExist = true;
			}
			
			if (isCriteriaExist) 
			{
				TillManager accountIns = (TillManager) criteria.uniqueResult();
				if (accountIns != null && accountIns.getId() != null && accountIns.getId().trim().length() > 0) 
				{
					return accountIns;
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
	public List<TillManager> getTillManagerList(TillManager tillManager) 
	{
	try 
	{
		StringBuilder queryBuilder = new StringBuilder("SELECT tmam.participant_id AS participantId, tmam.cust_id AS custId, tmam.cid AS cid, tmam.bid AS bid, ");
		queryBuilder.append("tmam.mcc_code AS mccCode, tmam.parent_account_type AS parentAccountType,");
		queryBuilder.append("tmam.parent_account_number AS parentAccountNumber,");
		queryBuilder.append("tmam.till_manager_account_type AS tillMangerAccountType, tmam.till_manager_account_number AS tillMangerAccountNo,");
		queryBuilder.append("tmam.closing_balance AS closingBalance, CONCAT_WS(' ', tmam.first_name, tmam.middle_name, tmam.last_name) AS strAccountHolderName,");
		queryBuilder.append("tmam.gender AS strGender, tmam.dob AS strDob, tmam.email AS strEmail, tmam.mobile_no AS strMobileNo, tmam.address1 AS strAddress1,");
		queryBuilder.append("tmam.address2 AS strAddress2, tmam.address3 AS strAddress3, ");
		queryBuilder.append("tmam.pincode AS strPincode, tmam.city AS strCity, tmam.state AS strState, tmam.country AS strCountry, tmam.phone_no AS strPhoneNo, ");
		queryBuilder.append("tmam.till_manager_account_status AS strTillMangerAccStatus, ");
		queryBuilder.append("tmam.date_of_account_closure AS strDateAccClosure, tmam.dormant_marked_date AS strDormantMarkedDate, tmam.dormant_released_date AS strDormantReleasedDate, ");
		queryBuilder.append("tmam.created_by AS strCreatedBy, tmam.till_manager_account_creation_date AS strTillMangrAccCreationDate, tmam.created_date AS strCreatedDate, ");
		queryBuilder.append("tmam.updated_date AS strUpdateDate ");
		queryBuilder.append("FROM till_manager_account_master tmam;");
		
		List<TillManager> tillManagerList  = jdbcTemplate.query(queryBuilder.toString(),
		new BeanPropertyRowMapper<TillManager>(TillManager.class), new Object[]  
		{ 
		});
		amsLogger.writeInfoLog(queryBuilder.toString());
		if(tillManagerList.size() > 0)
		{
			return tillManagerList;
		}
		return null;
	} 

	catch (Exception e) {
		amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
	}
	return null;
}

	@Override
	public ProcessWebResponse getTillManagersData(TillManager tillManager, String pageNo, int offset) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder statementQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) FROM till_manager_account_master ");
						
			statementQuerySb.append(") AS strTotalCount , ");
						
			statementQuerySb.append("tmam.participant_id  , tmam.cust_id , tmam.cid as cid , ");
			
			statementQuerySb.append("tmam.bid as bid , tmam.mcc_code , tmam.parent_account_type , ");
			statementQuerySb.append("tmam.parent_account_number , tmam.till_manager_account_type , tmam.till_manager_account_number as tillMangerAccountNo ,");
			statementQuerySb.append("tmam.closing_balance , tmam.title as strTitle , tmam.first_name as strAccountHolderName  ,");
			
			statementQuerySb.append("tmam.dob as strDob , tmam.gender as strGender , tmam.email as strEmail ,");
			statementQuerySb.append("tmam.mobile_no as strMobileNo , tmam.address1 as strAddress1 , tmam.address2 as strAddress2 ,");
			
			statementQuerySb.append("tmam.address3 as strAddress3 ,tmam.pincode as strPincode  ,tmam.city as strCity ,");
			statementQuerySb.append("tmam.state as strState , tmam.country as strCountry  , tmam.phone_no as strPhoneNo , ");
			statementQuerySb.append("tmam.till_manager_account_status as strTillMangerAccStatus , tmam.created_by as strCreatedBy , tmam.date_of_account_closure as strDateAccClosure , ");
			statementQuerySb.append("tmam.dormant_marked_date as strDormantMarkedDate , tmam.dormant_released_date as strDormantReleasedDate , tmam.till_manager_account_creation_date as strTillMangrAccCreationDate , ");
			
			statementQuerySb.append("tmam.created_date as strCreatedDate ,tmam.updated_date as strUpdateDate ");
			
			statementQuerySb.append(" FROM till_manager_account_master tmam ");
			
			statementQuerySb.append("ORDER BY tmam.till_manager_account_creation_date DESC LIMIT "+pageNo+" OFFSET "+offset+" ");
			
			List<TillManager> tillManagerList = jdbcTemplate.query(statementQuerySb.toString(),
					new BeanPropertyRowMapper<TillManager>(TillManager.class), new Object[] {});
			
			if (tillManagerList.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
			}
			else {
				processResponse.setCode("S0000");
				processResponse.setTillManagerMasterList(tillManagerList);
				processResponse.setTotalElementsSize(tillManagerList.get(0).getStrTotalCount());
				
				return processResponse;
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("TillManagerDaoImpl.getTillManagersData()"+e);
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}

	
	@Override
	public ProcessWebResponse getTillManagerSerch(String keyword, String fromDate, String toDate, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM till_manager_account_master atm WHERE ");
			sqlQuery.append("atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mcc_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.parent_account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.parent_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.till_manager_account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.till_manager_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.closing_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.middle_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.email LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mobile_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.pincode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.city LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.state LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.country LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.phone_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.till_manager_account_status LIKE '%").append(keyword).append("%' AND atm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append(" atm.id AS id , atm.participant_id AS participantId , atm.cust_id AS custId ,atm.cid AS cid , atm.bid AS bid , atm.mcc_code AS mccCode ,  ");
			sqlQuery.append("atm.parent_account_type AS parentAccountType ,atm.parent_account_number AS parentAccountNumber , atm.till_manager_account_type AS tillMangerAccountType , atm.till_manager_account_number AS tillMangerAccountNo , ");
			sqlQuery.append("atm.closing_balance AS closing_balance,atm.title AS title, ");
			sqlQuery.append("atm.first_name AS firstName , atm.middle_name as middleName , atm.dob AS strDob , atm.gender as strGender , atm.email as strEmail , atm.mobile_no as strMobileNo , atm.address1 as strAddress1 , atm.address2 as strAddress2 ,atm.address3 as strAddress3  ,   ");
			sqlQuery.append("atm.pincode AS pincode ,atm.city AS city , atm.state as state , atm.created_by as strCreatedBy ,    ");
			sqlQuery.append("atm.country AS country ,atm.phone_no AS phoneNo , atm.till_manager_account_status as strTillMangerAccStatus ,   ");
			sqlQuery.append("atm.updated_date AS strUpdateDate ,atm.created_date AS strCreatedDate , atm.till_manager_account_creation_date as strTillMangrAccCreationDate   , ");
			sqlQuery.append("atm.dormant_released_date AS strDormantReleasedDate ,atm.dormant_marked_date AS strDormantMarkedDate , atm.date_of_account_closure as strDateAccClosure    ");
			sqlQuery.append("FROM till_manager_account_master atm WHERE ");
			sqlQuery.append("atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mcc_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.parent_account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.parent_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.till_manager_account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.till_manager_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.closing_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.middle_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.email LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mobile_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.pincode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.city LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.state LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.country LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.phone_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.till_manager_account_status LIKE '%").append(keyword).append("%' AND atm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by atm.cust_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			System.out.println(sqlQuery.toString());
		   
		    List<TillManager> tillManagerList = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<TillManager>(TillManager.class),
			new Object[] {});
		    if (tillManagerList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setTillManagerList(tillManagerList);
					processResponse.setTotalElementsSize(tillManagerList.get(0).getStrTotalCount());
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
	