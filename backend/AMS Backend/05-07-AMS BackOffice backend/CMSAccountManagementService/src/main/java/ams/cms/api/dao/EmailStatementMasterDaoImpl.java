package ams.cms.api.dao;


import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.model.EmailStatementMaster;
import ams.cms.api.utitlity.Utils;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;

@Repository
public class EmailStatementMasterDaoImpl extends AbstractGenericDao<EmailStatementMaster> implements EmailStatementMasterDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(EmailStatementMasterDaoImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;
	 
	@Override
	public boolean isRequestExistsForToday(EmailStatementMaster emailStatementMaster) 
	{
		try 
		{
		//	String sql = "SELECT count(*) FROM email_statement_request_response_master "
		//			+ " WHERE account_number = '"+emailStatementMaster.getStrAccountNumber()+"' AND email_id = '"+emailStatementMaster.getStrEmailID()+"' ";
			String sql = "SELECT count(*) FROM email_statement_request_response_master "
				    + " WHERE email_id = '"+emailStatementMaster.getEmailId()+"'";
		  
		   Integer queryForObject = jdbcTemplate.queryForObject(sql, Integer.class);
		   System.out.println("Check Entry Data::"+sql);
           if (queryForObject >0) 
           {
			return true;
		   } 
           else 
           {
            return false;
		   }
		}    
		catch(Exception e)
		{
		   e.printStackTrace();
	    }
	  return false;
     }

	// Added by Pramod for email Statement changes :Start
	@Override
	public int updateEmailStatementMaster(EmailStatementMaster emailStatement)
	{
		
		try 
		{
			if(emailStatement != null && emailStatement.getStatementRequestId() != null )
			{
				StringBuilder updateSb = new StringBuilder("UPDATE email_statement_request_response_master AS esrrm SET ");
				updateSb.append(" esrrm.statement_emailed_date = '"+Utils.getCurrentDbDateStr()+"' , ");
				updateSb.append(" esrrm.statement_email_status = '"+emailStatement.getStatementEmailStatus()+"' , ");
				updateSb.append(" esrrm.file_name = '"+emailStatement.getFileName()+"' , ");
				updateSb.append(" esrrm.failed_reason = '"+emailStatement.getFailedReason()+"' ");
				
				updateSb.append("WHERE esrrm.statement_request_id = '"+emailStatement.getStatementRequestId().trim()+"' ");
								
				int count = this.jdbcTemplate.update(updateSb.toString(), new Object[] {} );
				//System.out.println(emailStatement.getStrStatementRequestId().trim()+" update count =>"+count);
				
				amsLogger.writeInfoLog("update count=["+count+"]");
				
				return count;
			}	
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	
	@Override
	public List<EmailStatementMaster> getAllPendingStatements() {
		try 
		{
			String status = "pending";
			StringBuilder query = new StringBuilder("select account_number as accountNumber , account_type as accountType , email_id as emailId , ");
			query.append(" participant_id as strParticipantId , from_date as fromDate , to_date as toDate , statement_request_id as strStatementRequestId ");
			query.append(" from email_statement_request_response_master where statement_email_status = '"+status+"' ");
			
			List<EmailStatementMaster> emailPedningStatementList = jdbcTemplate.query(query.toString(), new BeanPropertyRowMapper<EmailStatementMaster>(EmailStatementMaster.class) , new Object[] {} );
			return emailPedningStatementList;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return null;
	}
	// Added by Pramod for email Statement changes :End

	@Override
	public List<EmailStatementMaster> getStrIDByAccountNumber(EmailStatementMaster emailSatementmaster) {
		// TODO Auto-generated method stub
		try 
		{
			if(emailSatementmaster != null && emailSatementmaster.getAccountNumber().trim().length() > 0 )
			{
				StringBuilder query = new StringBuilder("select statement_request_id as statementRequestId ");
				query.append(" from email_statement_request_response_master ");
				
				if( emailSatementmaster.getAccountType() != null  && emailSatementmaster.getAccountType().trim().length() > 0)
				{
					query.append("WHERE ");
					query.append("account_type = '").append(emailSatementmaster.getAccountType().trim()).append("' ");
					
					if( emailSatementmaster.getAccountNumber() != null && emailSatementmaster.getAccountNumber().trim().length() > 0)
					{
						query.append(" AND account_number = '").append(emailSatementmaster.getAccountNumber().trim()).append("' ");
					}
				}	
				
				List<EmailStatementMaster> emailStatementStrIDList = jdbcTemplate.query(query.toString(), new BeanPropertyRowMapper<EmailStatementMaster>(EmailStatementMaster.class) , new Object[] {} );
				return emailStatementStrIDList;
			}
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return null;
	}
	
	@Override
	public EmailStatementMaster getEmailStatmentByStrId(EmailStatementMaster emailSatementmaster) {
		// TODO Auto-generated method stub
		try 
		{
			if( emailSatementmaster != null && emailSatementmaster.getStatementRequestId() != null && emailSatementmaster.getStatementRequestId().trim().length() > 0 )
			{
				StringBuilder query = new StringBuilder("select * ");
				query.append(" from email_statement_request_response_master ");
				query.append(" WHERE ");
				query.append(" statement_request_id = '").append(emailSatementmaster.getStatementRequestId().trim()).append("' ");
				
				List<EmailStatementMaster> emailStatementStrIDList = jdbcTemplate.query(query.toString(), new BeanPropertyRowMapper<EmailStatementMaster>(EmailStatementMaster.class) , new Object[] {} );
				
				if(!emailStatementStrIDList.isEmpty())
				{
					return emailStatementStrIDList.get(0);
				}
			}			
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return null;
	}

	@Override
	public List<EmailStatementMaster> getAllEmailStatments(EmailStatementMaster emailSatementmaster ,String pageNo , int offSet) {
		// TODO Auto-generated method stub
		try 
		{
			if( emailSatementmaster != null )
			{
				StringBuilder statementQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) FROM email_statement_request_response_master  ");
				statementQuerySb.append(" WHERE ");
				statementQuerySb.append(" statement_request_date BETWEEN '").append(emailSatementmaster.getFrDate()).append(" ").append(emailSatementmaster.getFrTime()).append("' ");
				statementQuerySb.append(" AND '").append(emailSatementmaster.gettDate()).append(" ").append(emailSatementmaster.getToTime()).append("' ");
				if(!emailSatementmaster.getStatementEmailStatus().equalsIgnoreCase("ALL"))
				{
					statementQuerySb.append(" AND statement_email_status = '").append(emailSatementmaster.getStatementEmailStatus()).append("' ");
				}
				statementQuerySb.append(" )  as strCount , ");
						
				statementQuerySb.append("es.id as strId , es.participant_id as strParticipantId , es.statement_request_id as StatementRequestId , ");
				statementQuerySb.append("es.cid as cid , es.bid as bid , es.cust_id as custId , ");
				statementQuerySb.append("es.account_type as accountType , es.account_number as accountNumber , es.from_date as fromDate ,");	
				statementQuerySb.append("es.to_date as toDate , es.file_name as fileName , es.failed_reason as failedReason ,");
				statementQuerySb.append("es.email_id as email_id , es.statement_email_status as statementEmailStatus , es.statement_emailed_date as statementEmailedDate ,");
				statementQuerySb.append("es.statement_request_date as statementRequestDate , es.created_date as createdDate , es.updated_date as updatedDate ");
				
				statementQuerySb.append(" FROM email_statement_request_response_master es ");
				statementQuerySb.append(" WHERE ");
				statementQuerySb.append(" statement_request_date BETWEEN '").append(emailSatementmaster.getFrDate()).append(" ").append(emailSatementmaster.getFrTime()).append("' ");
				statementQuerySb.append(" AND '").append(emailSatementmaster.gettDate()).append(" ").append(emailSatementmaster.getToTime()).append("' ");
				if(!emailSatementmaster.getStatementEmailStatus().equalsIgnoreCase("ALL"))
				{
					statementQuerySb.append(" AND statement_email_status = '").append(emailSatementmaster.getStatementEmailStatus()).append("' ");
				}
				statementQuerySb.append("ORDER BY es.statement_emailed_date DESC LIMIT "+pageNo+" OFFSET "+offSet+" ");
				
				List<EmailStatementMaster> emailStatementsList = jdbcTemplate.query(statementQuerySb.toString(), new BeanPropertyRowMapper<EmailStatementMaster>(EmailStatementMaster.class) , new Object[] {} );
				
				return emailStatementsList;
			}			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return null;
	}

	@Override
	public ProcessWebResponse getAllEmailStatmentss(EmailStatementMaster emailSatementmaster, String pageNo,
			int offset) {
		// TODO Auto-generated method stub
		try 
		{
			ProcessWebResponse processResponse = new ProcessWebResponse();
			if( emailSatementmaster != null )
			{
				StringBuilder statementQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) FROM email_statement_request_response_master )  as strCount , ");
				
				statementQuerySb.append("es.id as strId , es.participant_id as strParticipantId , es.statement_request_id as StatementRequestId , ");
				statementQuerySb.append("es.cid as cid , es.bid as bid , es.cust_id as custId , ");
				statementQuerySb.append("es.account_type as accountType , es.account_number as accountNumber , es.from_date as fromDate ,");	
				statementQuerySb.append("es.to_date as toDate , es.file_name as fileName , es.failed_reason as failedReason ,");
				statementQuerySb.append("es.email_id as email_id , es.statement_email_status as statementEmailStatus , es.statement_emailed_date as statementEmailedDate ,");
				statementQuerySb.append("es.statement_request_date as statementRequestDate , es.created_date as createdDate , es.updated_date as updatedDate ");
				
				statementQuerySb.append(" FROM email_statement_request_response_master es ");
				statementQuerySb.append(" WHERE ");
				statementQuerySb.append(" statement_request_date BETWEEN '").append(emailSatementmaster.getFrDate()).append(" ").append(emailSatementmaster.getFrTime()).append("' ");
				statementQuerySb.append(" AND '").append(emailSatementmaster.gettDate()).append(" ").append(emailSatementmaster.getToTime()).append("' ");
				statementQuerySb.append(" AND statement_email_status = '").append(emailSatementmaster.getStatementEmailStatus()).append("' ");
				statementQuerySb.append("ORDER BY es.statement_emailed_date DESC LIMIT "+pageNo+" OFFSET "+offset+" ");
				
				List<EmailStatementMaster> emailStatementsList = jdbcTemplate.query(statementQuerySb.toString(), new BeanPropertyRowMapper<EmailStatementMaster>(EmailStatementMaster.class) , new Object[] {} );
				System.out.println("emailStatementsList -->>"+emailStatementsList);
				
				if (emailStatementsList.isEmpty()) {
					processResponse.setMessage("Data Not Found");
					processResponse.setCode("E0000");
				}
				else {
					processResponse.setCode("S0000");
					//processResponse.setAccountInfoMasterList(accountsInfoMastersList);
					processResponse.setTotalElementsSize(emailStatementsList.get(0).getStrCount());
					
					return processResponse;
				}
			}			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return null;
	}

	

	@Override
	public ProcessWebResponse getAllEmailStatmentsSearch(String keyword, String pageno, int offset) 
	{
	
	    ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM email_statement_request_response_master atm WHERE ");
			sqlQuery.append("atm.statement_request_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.file_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.failed_reason LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.email_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.statement_email_status LIKE '%").append(keyword).append("%') AS strCount, ");
			
			sqlQuery.append(" atm.id AS strID , atm.participant_id AS participantId , atm.cust_id AS custId ,atm.cid AS cid , atm.bid AS bid , atm.statement_request_id AS StatementRequestId ,  ");
			sqlQuery.append("atm.account_type AS accountType ,atm.account_number AS accountNumber , atm.from_date AS fromDate , atm.to_date AS toDate , ");
			sqlQuery.append("atm.file_name AS fileName,atm.failed_reason AS failedReason, ");
			sqlQuery.append("atm.email_id AS emailId , atm.statement_email_status as statementEmailStatus , atm.statement_emailed_date AS statementEmailedDate , atm.statement_request_date as statementRequestDate , atm.created_date as createdDate , atm.updated_date as updatedDate  ");
			
			sqlQuery.append("FROM email_statement_request_response_master atm WHERE ");
			sqlQuery.append("atm.statement_request_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.file_name LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.failed_reason LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.email_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.statement_email_status LIKE '%").append(keyword).append("%' ");
			
			sqlQuery.append("order by atm.created_date desc LIMIT "+pageno+" OFFSET "+offset+" ");
		    System.out.println(sqlQuery.toString());
		    List<EmailStatementMaster> emailStatementMasterList = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<EmailStatementMaster>(EmailStatementMaster.class),
			new Object[] {});
		    if (emailStatementMasterList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setEmailStatementMasterList(emailStatementMasterList);
					processResponse.setTotalElementsSize(emailStatementMasterList.get(0).getStrCount());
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
