package ams.cms.dao.impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.dao.AccountTranMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Repository
public class AccountTranMasterDaoImpl extends AbstractGenericDao<AccountTranMaster> implements AccountTranMasterDao 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountTranMasterDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<AccountTranMaster> getAccountTransactionlist(AccountTranMaster accountTranMaster) 
	{
		try 
		{
			 String statementQuery = "SELECT atm.txn_id AS strTxn_id,atm.sys_id AS strSys_id, " 
				   		+"atm.tran_type AS strTran_type,ast.account_type AS strAccountType, " 
				   		+"atm.from_account_number AS strFrom_account_number, " 
				   		+"atm.to_account_number AS strTo_account_number, "  
				   		+"atm.transaction_amount AS strTransaction_amount, " 
				   		+"atm.local_tran_time AS strLocal_tran_time, "  
				   		+"atm.local_tran_date AS strLocal_tran_date, "
				   		+ "atm.switch_txn_date AS strSwitch_txn_date,"  
				   		+"ast.closing_balance AS strClosingBalance " 
				   		+"FROM account_tran_master AS atm INNER JOIN account_statement AS ast "  
				   		+"ON atm.sys_id=ast.transaction_id " 
				   		+"where ast.account_type = '"+accountTranMaster.getStrAccountType()+"' "
				   		+"AND atm.to_account_number = '"+accountTranMaster.getStrTo_account_number()+"' " 
				   		+"ORDER BY switch_txn_date DESC LIMIT 5";
			
					List<AccountTranMaster> accountTransactionSortlist  = jdbcTemplate.query(statementQuery,
							new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class),
					new Object[] 
					{ 
						   // accountTranMaster.getStrTo_account_number(),   
						   // accountTranMaster.getStrTran_type()
					});
					
			return accountTransactionSortlist;
		}
		catch (Exception e) 
		{
			System.out.println("Exception in updateAccountStatementlist::"+e);
			e.printStackTrace();
		}
		return null;
	}


	@Override
	public List<AccountTranMaster> getAcctTransactionlist(AccountTranMaster accountTranMaster) 
	{
		try
		{
		  String statementQuery = "SELECT atm.txn_id AS strTxn_id,sys_id AS strSys_id, " 
			   		+"atm.tran_type AS strTran_type,ast.account_type AS strAccountType, " 
			   		+"atm.from_account_number AS strFrom_account_number, " 
			   		+"atm.to_account_number AS strTo_account_number, "  
			   		+"atm.transaction_amount AS strTransaction_amount, " 
			   		+"atm.local_tran_time AS strLocal_tran_time, "  
			   		+"atm.local_tran_date AS strLocal_tran_date, "
			   		+"atm.switch_txn_date AS strSwitch_txn_date, "
			   		+"ast.closing_balance AS strClosingBalance " 
			   		+"FROM account_tran_master AS atm INNER JOIN account_statement AS ast "  
			   		+"ON atm.sys_id=ast.transaction_id " 
			   		+"where ast.account_type = '"+accountTranMaster.getStrAccountType()+"' "
			   		+ "AND atm.to_account_number = '"+accountTranMaster.getStrTo_account_number()+"' "
			   		+"and atm.switch_txn_date BETWEEN '"+accountTranMaster.getFromDate()+"' "
			   		+ "AND '"+accountTranMaster.getToDate()+"' "
			   		+ "ORDER BY atm.switch_txn_date ASC LIMIT 3";
			   
				List<AccountTranMaster> accountTransactionlist  = jdbcTemplate.query(statementQuery,
						new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class),
				new Object[] 
				{ 
					//accountTranMaster.getStrTo_account_number(),
					//accountTranMaster.getStrTran_type()
					//accountTranMaster.getFromDate(),
					//accountTranMaster.getToDate()
					
				});
				
				return accountTransactionlist;
			  }
		      catch (Exception e) 
		     {
			   System.out.println("Exception in AccountTransactionlist::"+e);
			   e.printStackTrace();
		     }
		      return null;
	}
	
	@Override
	public AccountTranMaster getAccountInfo(AccountTranMaster accountTranMaster) 
	{
		try 
	    {
			StringBuilder selectQuery = new StringBuilder("SELECT am.closing_balance AS strClosingBalance, atm.account_type_category AS strAccountCategory, ");
			selectQuery.append("am.available_credit_limit AS strAvailableCreditLimit ");
			selectQuery.append("FROM account_master AS am INNER JOIN account_type_master atm ON am.account_type = atm.account_type ");
			selectQuery.append("WHERE am.account_number = ?");
			
			List<AccountTranMaster> accountTranMasters  = jdbcTemplate.query(selectQuery.toString(),
			new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class),
			new Object[]  
			{ 
				accountTranMaster.getSenderAccountNo()
			});
			if (accountTranMasters != null && accountTranMasters.size() > 0) 
			{
				return accountTranMasters.get(0);
			}	
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}	
		return null;
	}
	
	//created by ankit on 16-04-2023
	//cannot find the narration
	@Override
	public List<AccountTranMaster> getTransactionIfExist(AccountTranMaster accountTranMaster)
	{
		try {
			
			String sql = "SELECT local_tran_date as strLocal_tran_date, local_tran_time as strLocal_tran_time,"
					+ " tran_type as strTran_type, from_account_number as strFrom_account_number,"
					+ " txn_id as strTxn_id,"
					+ " to_account_number as strTo_account_number, transaction_amount as strTransaction_amount" 
					+ " FROM account_tran_master" 
					+ " WHERE txn_id = ?";
			
			List<AccountTranMaster> accouontTranMaster = this.jdbcTemplate.query(sql,
					(RowMapper<AccountTranMaster>) new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class), 
					new Object[] {accountTranMaster.getStrTxn_id()});
			return accouontTranMaster;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	//created by ankit on 16-04-2023
	
	
	@Override
	public List<AccountTranMaster> getTxnAccountTypelist(AccountTranMaster accountTranMaster) 
	{
		try {
			 StringBuilder statementQuery = new StringBuilder("SELECT DATE(atm.switch_txn_date) AS txn_date,TIME(atm.switch_txn_date) AS txn_Time,atm.txn_id AS strTxn_id,atm.tran_type AS strTran_type, ");
			 statementQuery.append("atm.transaction_amount AS strTransaction_amount,atm.response_code AS strResponseCode, ");
			 statementQuery.append("atm.account_no AS strAccountNumber ,atm.from_account_number AS strFrom_account_number, ");
			 statementQuery.append("atm.to_account_number AS strTo_account_number from account_tran_master AS atm WHERE ");
			 statementQuery.append("atm.switch_txn_date BETWEEN '"+accountTranMaster.getFromDate()+" 00:00:00' AND '"+accountTranMaster.getToDate()+" 23:59:59' ");

		     if (accountTranMaster.getStrTxnTypeKeyWord()!=null && accountTranMaster.getStrTxnTypeKeyWord().trim().length() > 0)
			 {
				 statementQuery.append("AND atm.tran_type='"+accountTranMaster.getStrTxnTypeKeyWord()+"' ");
			 } 
			 List<AccountTranMaster> accountTxnlist = jdbcTemplate.query(statementQuery.toString(),
			 new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class), new Object[]
			  {});
			 return accountTxnlist;
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		 return null;
	}


	@Override
	public int updateAccountTranMasterColumns(AccountTranMaster accountTranMaster) 
	{
		int count = 0;
		try
		{
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE account_tran_master SET ");
			
			if (accountTranMaster.getStrResponseCode() != null && accountTranMaster.getStrResponseCode().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("response_code = ").append("?");
				objectList.add(accountTranMaster.getStrResponseCode());
			}
			if (accountTranMaster.getStrAuthCode()!=null && accountTranMaster.getStrAuthCode().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("auth_code = ").append("?");
				objectList.add(accountTranMaster.getStrAuthCode());
			}			
			
			queryBuilder.append(" WHERE txn_id = ").append("?");
			objectList.add(accountTranMaster.getStrTxn_id());
			
			Object[] object = objectList.toArray();
			
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}
	
	// for search transaction by id--prashant Tayde Start
	@Override
	public List<AccountTranMaster> getTransactionByTxnId(AccountTranMaster accountTranMaster) 
	{
		try {
			String searchTransactionQuery = "SELECT atm.txn_id AS strTxn_id, DATE(atm.switch_txn_date) AS txn_Date, TIME(atm.switch_txn_date) AS txn_Time,"
					+ "tran_type AS strTran_type, transaction_amount AS strTransaction_amount,"
					+ " IFNULL(atm.account_no, '-' ) AS strAccountNumber, "
					+ " IFNULL(atm.from_account_number,'-') AS strFrom_account_number, "
					+ " IFNULL(atm.to_account_number,'-') AS strTo_account_number, "
					+ " IFNULL(jt.maker_Id, '-') AS strMakerId, IFNULL(jt.checker_Id,'-') AS strCheckerId, IFNULL(jt.txn_status,'-') AS strTxnStatus,"
					+ " IFNULL((SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) from account_master am WHERE am.account_number = atm.account_no),'-') AS strAccountName,"
					+ " IFNULL((SELECT am.account_type from account_master am WHERE am.account_number = atm.account_no),'-') AS strAccountType,"
					+ " IFNULL((SELECT am.account_type from account_master am WHERE am.account_number = atm.from_account_number),'-') AS strFromAccountType,"
					+ " IFNULL((SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) from account_master am WHERE am.account_number = atm.from_account_number),'-') AS strFromAccountName,"
					+ " IFNULL((SELECT am.account_type from account_master am WHERE am.account_number = atm.to_account_number),'-') AS strToAccountType,"
					+ " IFNULL((SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) from account_master am WHERE am.account_number = atm.to_account_number),'-') AS strToAccountName,"
					+ " IFNULL(atm.auth_code,'-') AS strAuthCode, IFNULL(atm.response_code, '-' ) AS strResponseCode from account_tran_master atm LEFT JOIN journal_transfer jt ON jt.txn_id = atm.txn_id "
					+ " WHERE atm.txn_id = '" + accountTranMaster.getStrTxn_id() + "' ";

			System.out.println("searchTransactionQuery::" + searchTransactionQuery);
			List<AccountTranMaster> getSearchTransaction = jdbcTemplate.query(searchTransactionQuery,
					new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class), new Object[] {});
			System.out.println("getSearchTransaction:::" + getSearchTransaction.size());
			return getSearchTransaction;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	// for search transaction by id--prashant Tayde End


	@Override
	public int[] batchEntryOfAccountTranMaster(List<AccountTranMaster> accountTranMasters) 
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder batchInsertQuerySb = new StringBuilder("INSERT INTO account_tran_master");
			batchInsertQuerySb.append("(txn_id, participant_id, local_tran_date, local_tran_time, tran_type, transaction_amount,");
			batchInsertQuerySb.append("response_code, from_account_number, to_account_number, switch_txn_date) ");
			batchInsertQuerySb.append("values(?,?,?,?,?,?,?,?,?,?)");
			
			return this.jdbcTemplate.batchUpdate(batchInsertQuerySb.toString(), new BatchPreparedStatementSetter() 
					{
						@Override
						public void setValues(PreparedStatement psmt, int i) throws SQLException 
						{
							psmt.setString(1, accountTranMasters.get(i).getStrTxn_id());
							psmt.setString(2, accountTranMasters.get(i).getStrParticipantId());
							psmt.setDate(3, Utils.getCurrentSqlDate());
							//psmt.setTime(4, Utils.getCurrentSqlTime());
							psmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
							psmt.setString(5, accountTranMasters.get(i).getStrTran_type());
							psmt.setBigDecimal(6, accountTranMasters.get(i).getStrTransaction_amount());
							psmt.setString(7, accountTranMasters.get(i).getStrResponseCode());
							psmt.setString(8, accountTranMasters.get(i).getStrFrom_account_number());
							psmt.setString(9, accountTranMasters.get(i).getStrTo_account_number());
							//psmt.setDate(10, Utils.getCurrentSqlDate());
							psmt.setTimestamp(10, new Timestamp(System.currentTimeMillis()));
						}
						
						@Override
						public int getBatchSize() {
							return accountTranMasters.size();
						}
					});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}
	
	@Override
	public int updateAccountTranMasterForSendMoney(AccountTranMaster accountTranMaster) {
		try {
			int count = this.jdbcTemplate.update("UPDATE account_tran_master  as atm SET atm.reserve_field1 =?,atm.response_code=? WHERE atm.txn_id=?",
					new Object[] {
							accountTranMaster.getStrReservefield1(),
							accountTranMaster.getStrResponseCode(),
							accountTranMaster.getStrTxn_id() });
			
			return count;
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public ProcessWebResponse getTransationByTxnIdpaginationData(AccountTranMaster accountTranMaster, long pageno,
			long rwcount)
	{
		
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			StringBuilder searchTransactionQuery = new StringBuilder("SELECT atm.txn_id AS strTxn_id, DATE(atm.switch_txn_date) AS txn_Date, TIME(atm.switch_txn_date) AS txn_Time,");
			searchTransactionQuery.append("tran_type AS strTran_type, transaction_amount AS strTransaction_amount,");
			searchTransactionQuery.append(" IFNULL(atm.account_no, '-' ) AS strAccountNumber, ");
			searchTransactionQuery.append(" IFNULL(atm.from_account_number,'-') AS strFrom_account_number, ");
			searchTransactionQuery.append(" IFNULL(atm.to_account_number,'-') AS strTo_account_number, ");
			searchTransactionQuery.append(" IFNULL(jt.maker_Id, '-') AS strMakerId, IFNULL(jt.checker_Id,'-') AS strCheckerId, IFNULL(jt.txn_status,'-') AS strTxnStatus,");
			searchTransactionQuery.append(" IFNULL((SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) from account_master am WHERE am.account_number = atm.account_no),'-') AS strAccountName,");
			searchTransactionQuery.append(" IFNULL((SELECT am.account_type from account_master am WHERE am.account_number = atm.account_no),'-') AS strAccountType,");
			searchTransactionQuery.append(" IFNULL((SELECT am.account_type from account_master am WHERE am.account_number = atm.from_account_number),'-') AS strFromAccountType,");
			searchTransactionQuery.append(" IFNULL((SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) from account_master am WHERE am.account_number = atm.from_account_number),'-') AS strFromAccountName,");
			searchTransactionQuery.append(" IFNULL((SELECT am.account_type from account_master am WHERE am.account_number = atm.to_account_number),'-') AS strToAccountType,");
			searchTransactionQuery.append(" IFNULL((SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) from account_master am WHERE am.account_number = atm.to_account_number),'-') AS strToAccountName,");
			searchTransactionQuery.append(" IFNULL(atm.auth_code,'-') AS strAuthCode, IFNULL(atm.response_code, '-' ) AS strResponseCode from account_tran_master atm LEFT JOIN journal_transfer jt ON jt.txn_id = atm.txn_id ");
			searchTransactionQuery.append(" WHERE atm.txn_id = '" + accountTranMaster.getStrTxn_id() +"' order by atm.id desc LIMIT "+pageno+" OFFSET "+rwcount+"");
			
			System.out.println("Qery"+searchTransactionQuery);
			List<AccountTranMaster> AccountTranMasterData = this.jdbcTemplate.query(searchTransactionQuery.toString(), 
				(RowMapper<AccountTranMaster>) new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class), 
					new Object[] {}
			);
			if (AccountTranMasterData.isEmpty()) {
				processResponse.setMessage("Data Not Found");
			//	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(processResponse);
			}
			else {
				processResponse.setAccountTranMaster(AccountTranMasterData);
				processResponse.setTotalElementsSize(Double.valueOf(AccountTranMasterData.size()));
				return processResponse;
				// return ResponseEntity.status(HttpStatus.OK).body(AccountTranMasterData);
			}
		}
		catch (Exception e) 
		{
			processResponse.setMessage("Internal Server Error");
			e.printStackTrace();
		//	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(processResponse);
		}
		return processResponse;
	}
	
	@Override
	public ProcessWebResponse getTxnAccountTypePaginationlist(AccountTranMaster accountTranMaster, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
			{
				 StringBuilder statementQuery = new StringBuilder("SELECT");
				 statementQuery.append(" (SELECT COUNT(*) from account_tran_master ");
				 if (accountTranMaster.getStrTxnTypeKeyWord()!=null && accountTranMaster.getStrTxnTypeKeyWord().trim().length() > 0 && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()))
				 {
					 statementQuery.append("where tran_type='"+accountTranMaster.getStrTxnTypeKeyWord()+"' ");
					 statementQuery.append(" and local_tran_date BETWEEN '"+accountTranMaster.getFromDate()+" 00:00:00' AND '"+accountTranMaster.getToDate()+" 23:59:59' ");
				 }
				 else
				 {
					 statementQuery.append(" where local_tran_date BETWEEN '"+accountTranMaster.getFromDate()+" 00:00:00' AND '"+accountTranMaster.getToDate()+" 23:59:59' ");
				 }
				 statementQuery.append( ") AS strTotalCount,(select SUM(atm.transaction_amount) from account_tran_master AS atm) AS strTotalSum,");
				 statementQuery.append(" DATE(atm.local_tran_date) AS txn_date,TIME(atm.local_tran_time) AS txn_Time,atm.txn_id AS strTxn_id,atm.tran_type AS strTran_type, ");
				 statementQuery.append("atm.transaction_amount AS strTransaction_amount,atm.response_code AS strResponseCode, ");
				 statementQuery.append("atm.account_no AS strAccountNumber ,atm.from_account_number AS strFrom_account_number, ");
				 statementQuery.append("atm.to_account_number AS strTo_account_number from account_tran_master AS atm WHERE ");
				 statementQuery.append("atm.local_tran_date BETWEEN '"+accountTranMaster.getFromDate()+" 00:00:00' AND '"+accountTranMaster.getToDate()+" 23:59:59' ");
				
				 System.out.println(statementQuery);
			     if (accountTranMaster.getStrTxnTypeKeyWord()!=null && accountTranMaster.getStrTxnTypeKeyWord().trim().length() > 0 && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()))
				 {
					 statementQuery.append("AND atm.tran_type='"+accountTranMaster.getStrTxnTypeKeyWord()+"' ");
				 }
			     
			     statementQuery.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			     System.out.println("sql::"+statementQuery.toString());
			     List<AccountTranMaster>  accountTxnlist = jdbcTemplate.query(statementQuery.toString(),
				 new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class), new Object[]
				  {});
				 
				 if (accountTxnlist.isEmpty()) {
						processResponse.setMessage("Data Not Found");
						processResponse.setStatus("Failed");
						processResponse.setCode("E0000");
					//	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(processResponse);
					}
					else {
						processResponse.setCode("S0000");
						processResponse.setAccountTranMaster(accountTxnlist);
						processResponse.setTotalElementsSize(accountTxnlist.get(0).getStrTotalCount());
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


	@Override
	public ProcessWebResponse getTxnResponsePaginationlist(AccountTranMaster accountTranMaster, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
				
				boolean responseCode = accountTranMaster.getStrResponseCode().indexOf("-") != -1;
				System.out.println("Response Code ::::"+responseCode);
				String rescode[] = accountTranMaster.getStrResponseCode().split("-");
				accountTranMaster.setStrResponseCode(rescode[0]);
				try
					{
					StringBuilder statementQuery = new StringBuilder("SELECT");
					statementQuery.append(" (SELECT COUNT(*) from account_tran_master atm ");
					if ("ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						statementQuery.append(" WHERE local_tran_date BETWEEN '" + accountTranMaster.getFromDate() + " 00:00:00' AND '" + accountTranMaster.getToDate() + " 23:59:59' ");
					}
					if ("ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						statementQuery.append("WHERE atm.response_code != '00' ");
						statementQuery.append("AND local_tran_date BETWEEN '" + accountTranMaster.getFromDate() + " 00:00:00' AND '" + accountTranMaster.getToDate() + " 23:59:59' ");
					}
					if ("ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && accountTranMaster.getStrResponseCode() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode())
							&& !"Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						statementQuery.append("WHERE atm.response_code = '"+accountTranMaster.getStrResponseCode()+"' ");
						statementQuery.append("AND local_tran_date BETWEEN '" + accountTranMaster.getFromDate() + " 00:00:00' AND '" + accountTranMaster.getToDate() + " 23:59:59' ");
					}
					if (accountTranMaster.getStrTxnTypeKeyWord() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						
						statementQuery.append("WHERE tran_type= '"+accountTranMaster.getStrTxnTypeKeyWord()+"' ");
						statementQuery.append("AND local_tran_date BETWEEN '" + accountTranMaster.getFromDate() + " 00:00:00' AND '" + accountTranMaster.getToDate() + " 23:59:59' ");
					}
					if (accountTranMaster.getStrTxnTypeKeyWord() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						
						statementQuery.append("WHERE tran_type= '"+accountTranMaster.getStrTxnTypeKeyWord()+"' AND atm.response_code != '00' ");
						statementQuery.append("AND local_tran_date BETWEEN '" + accountTranMaster.getFromDate() + " 00:00:00' AND '" + accountTranMaster.getToDate() + " 23:59:59' ");
					}
					if (accountTranMaster.getStrTxnTypeKeyWord() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && !"ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode()) && !"Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()) && accountTranMaster.getStrResponseCode() != null)
					{
						
						statementQuery.append("WHERE tran_type= '"+accountTranMaster.getStrTxnTypeKeyWord()+"' AND atm.response_code = '"+accountTranMaster.getStrResponseCode()+"' ");
						statementQuery.append("AND local_tran_date BETWEEN '" + accountTranMaster.getFromDate() + " 00:00:00' AND '" + accountTranMaster.getToDate() + " 23:59:59' ");
					}
					   //--Added Four filed for stage by sagar [28-12-2023]
								statementQuery.append(") AS strTotalCount,(select SUM(atm.transaction_amount) from account_tran_master AS atm) AS strTotalSum,");
								statementQuery.append(" DATE(atm.local_tran_date) AS txn_date,TIME(atm.local_tran_time) AS txn_Time,atm.txn_id AS strTxn_id,atm.tran_type AS strTran_type, ");
								statementQuery.append("atm.transaction_amount AS strTransaction_amount,atm.response_code AS strResponseCode,txn_stage as txnStage,txn_batch_id as txnBatchId, ");
								statementQuery.append("atm.account_no AS strAccountNumber,atm.from_account_number AS strFrom_account_number,processor_id as processorId,processor_batch_id as processorBatchId, ");
								statementQuery.append("atm.tran_start_date_time AS tranStartDateTime ,atm.tran_end_date_time AS tranEndDateTime, ");
								statementQuery.append("atm.to_account_number AS strTo_account_number from account_tran_master AS atm WHERE ");
								statementQuery.append("atm.local_tran_date BETWEEN '" + accountTranMaster.getFromDate() + " 00:00:00' AND '" + accountTranMaster.getToDate() + " 23:59:59' ");
					
					if ("ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						//For All records
					}
					if ("ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						
						//Txn Type All / Decline Cases
						statementQuery.append("AND atm.response_code != '00' ");
					}
					if ("ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && accountTranMaster.getStrResponseCode() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode())
							&& !"Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						//All txnType -- Respose code wise
						statementQuery.append("AND atm.response_code = '"+accountTranMaster.getStrResponseCode()+"' ");
					}
					if (accountTranMaster.getStrTxnTypeKeyWord() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						//txn type -- Response code all
						statementQuery.append("AND tran_type= '"+accountTranMaster.getStrTxnTypeKeyWord()+"' ");
					}
					if (accountTranMaster.getStrTxnTypeKeyWord() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && "Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()))
					{
						//txn type -- Decline
						statementQuery.append("AND tran_type= '"+accountTranMaster.getStrTxnTypeKeyWord()+"' AND atm.response_code != '00' ");
					}
					if (accountTranMaster.getStrTxnTypeKeyWord() != null && !"ALL".equalsIgnoreCase(accountTranMaster.getStrTxnTypeKeyWord()) && !"ALL".equalsIgnoreCase(accountTranMaster.getStrResponseCode()) && !"Decline".equalsIgnoreCase(accountTranMaster.getStrResponseCode()) && accountTranMaster.getStrResponseCode() != null)
					{
						//txn type -single response code
						statementQuery.append("AND tran_type= '"+accountTranMaster.getStrTxnTypeKeyWord()+"' AND atm.response_code = '"+accountTranMaster.getStrResponseCode()+"' ");
					}
					statementQuery.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
				     System.out.println("sql::"+statementQuery.toString());
				     List<AccountTranMaster>  accountTxnlist = jdbcTemplate.query(statementQuery.toString(),
					 new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class), new Object[]
					  {});
					
					 if (accountTxnlist.isEmpty())
					 {
							processResponse.setMessage("Data Not Found");
							processResponse.setStatus("Failed");
							processResponse.setCode("E0000");
						//	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(processResponse);
					 }
					 else
					 {
							processResponse.setCode("S0000");
							processResponse.setAccountTranMaster(accountTxnlist);
							processResponse.setTotalElementsSize(accountTxnlist.get(0).getStrTotalCount());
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
	
	      //added by for dashboard
			@Override
			public List<Map<String,Object>> getDeclinedTransactionsByResponseCode(DashboardRequest dashboardRequest)
			{
				String responseCodeNotIncluded = "00";
				try
				{
					
					StringBuilder declinedStatusCodeQuery = new StringBuilder("SELECT ");
					declinedStatusCodeQuery.append("COUNT(atm.txn_id) As txnCount, ");
					declinedStatusCodeQuery.append("CAST(COALESCE(SUM(transaction_amount),0) AS DECIMAL(20, 2)) AS declinedTxnAmount, ");
					declinedStatusCodeQuery.append("atm.response_code AS responseCode ");
					declinedStatusCodeQuery.append("FROM account_tran_master  atm ");
					declinedStatusCodeQuery.append("WHERE atm.response_code <> '"+responseCodeNotIncluded+"' ");
					if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
							&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
					{
						declinedStatusCodeQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
						declinedStatusCodeQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
					}
					declinedStatusCodeQuery.append("GROUP BY atm.response_code;");
					List<Map<String,Object>> queryForList = jdbcTemplate.queryForList(declinedStatusCodeQuery.toString());
					return queryForList;
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
				return null;
			}
			//added by for dashboard
	
			//added for dashboard new-
			@Override
			public DashboardInternalDTO getSuccessAndDeclinedTransactionCountByDate(DashboardRequest dashboardRequest)
			{
				StringBuilder totalTransactionsQuery = new StringBuilder("SELECT ");
				totalTransactionsQuery.append("COUNT(*) AS totalTxnCount,");
				totalTransactionsQuery.append("COALESCE(SUM(CASE WHEN atm.response_code = '00' THEN 1 ELSE 0 END), 0) AS totalSuccessTxnCount,");
				totalTransactionsQuery.append("COALESCE(SUM(CASE WHEN atm.response_code <> '00' THEN 1 ELSE 0 END), 0) AS totalDeclinedTxnCount ");
				totalTransactionsQuery.append("FROM account_tran_master atm ");
				totalTransactionsQuery.append("WHERE atm.tran_type NOT IN ('TOT','TIN') ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					totalTransactionsQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					totalTransactionsQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				
				List<DashboardInternalDTO>  dashboardTxnData = jdbcTemplate.query(totalTransactionsQuery.toString(),
				new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), new Object[]
						  {});
				if(dashboardTxnData.isEmpty())
				{
					DashboardInternalDTO dashboardInternalDto = new DashboardInternalDTO();
					return dashboardInternalDto;
				}
				else
				{
					DashboardInternalDTO dashboardInternalDTO = dashboardTxnData.get(0);
					return dashboardInternalDTO;
				}
			}


			@Override
			public List<Map<String, Object>> getDeclinedTransactionsByResponseCodeV2(
					DashboardRequest dashboardRequest)
			{
				String responseCodeNotIncluded = "00";
				try
				{
					StringBuilder declinedStatusCodeQuery = new StringBuilder("SELECT ");
					declinedStatusCodeQuery.append("COUNT(atm.txn_id) As txnCount,");
					declinedStatusCodeQuery.append("CAST(COALESCE(SUM(transaction_amount),0) AS DECIMAL(20, 2)) AS declinedTxnAmount, ");
					declinedStatusCodeQuery.append("atm.response_code AS responseCode, ");
					declinedStatusCodeQuery.append("rcdm.resp_descr AS responseCodeDescr ");
					declinedStatusCodeQuery.append("FROM account_tran_master atm ");
					declinedStatusCodeQuery.append("JOIN response_code_participant_wise_master rcpwm ON atm.response_code = rcpwm.resp_code ");
					declinedStatusCodeQuery.append("JOIN response_code_descrption_master rcdm ON rcpwm.linked_resp_code = rcdm.resp_code ");
					declinedStatusCodeQuery.append("WHERE atm.response_code <> '"+responseCodeNotIncluded+"' ");
					declinedStatusCodeQuery.append("AND rcpwm.participant_id = '"+dashboardRequest.getParticipantId()+"' ");
					if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
							&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
					{
						declinedStatusCodeQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
						declinedStatusCodeQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
					}
					declinedStatusCodeQuery.append("GROUP BY atm.response_code;");
					List<Map<String,Object>> queryForList = jdbcTemplate.queryForList(declinedStatusCodeQuery.toString());
					return queryForList;
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
				return null;
			}


			@Override
			public List<Map<String,Object>> getTransferInAndTransferOutByDate(DashboardRequest dashboardRequest)
			{
				List<Map<String,Object>> queryForList = new ArrayList<>();
				try
				{
				StringBuilder query1 = new StringBuilder("SELECT ");
				query1.append("'TIN' AS tranType,");
				query1.append("COALESCE(SUM(CASE WHEN atm.tran_type = 'TIN' THEN 1 ELSE 0 END), 0) AS txnCount, ");
				query1.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN atm.tran_type = 'TIN' THEN atm.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS txnAmount ");
				query1.append("FROM account_tran_master atm ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					query1.append("WHERE atm.local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					query1.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				
				//"UNION ALL"

				StringBuilder query2 = new StringBuilder("SELECT ");
				query2.append("'TOT' AS tranType,");
				query2.append("COALESCE(SUM(CASE WHEN atm.tran_type = 'TOT' THEN 1 ELSE 0 END), 0) AS txnCount, ");
				query2.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN atm.tran_type = 'TOT' THEN atm.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS txnAmount ");
				query2.append("FROM account_tran_master atm ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					query2.append("WHERE atm.local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					query2.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				
				StringBuilder mainQuery = new StringBuilder(query1.toString()+" UNION ALL "+query2.toString());
				
				queryForList = jdbcTemplate.queryForList(mainQuery.toString());
				System.out.print(queryForList);
				return queryForList;
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
				return queryForList; 
			}
			
			@Override
			public DashboardInternalDTO getUniqueSuccessAndDeclinedTransactionCountByDateV3(
					DashboardRequest dashboardRequest) {
				
				StringBuilder totalTINTOUTCountQuery = new StringBuilder("SELECT ");
				totalTINTOUTCountQuery.append("DISTINCT(atm.txn_id) ");
				totalTINTOUTCountQuery.append("FROM account_tran_master atm ");
				totalTINTOUTCountQuery.append("WHERE atm.tran_type IN ('TIN','TOT') ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					totalTINTOUTCountQuery.append("AND atm.switch_txn_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
					totalTINTOUTCountQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
				}
				
				StringBuilder totalTxnCountQuery = new StringBuilder("SELECT ");
				totalTxnCountQuery.append("DISTINCT atm.txn_id AS totalTransactionCount ");
				totalTxnCountQuery.append("FROM account_tran_master atm ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					totalTxnCountQuery.append("WHERE atm.switch_txn_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
					totalTxnCountQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
				}
				
				StringBuilder totalSucessTxnCountQuery = new StringBuilder("SELECT ");
				totalSucessTxnCountQuery.append("DISTINCT atm.txn_id AS successTransactionCount ");
				totalSucessTxnCountQuery.append("FROM account_tran_master atm ");
				totalSucessTxnCountQuery.append("WHERE atm.response_code = '00' ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					totalSucessTxnCountQuery.append("AND atm.switch_txn_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
					totalSucessTxnCountQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59' ");
				}
				totalSucessTxnCountQuery.append("AND atm.txn_id NOT IN ("+totalTINTOUTCountQuery+") ");
				
				StringBuilder totalDeclinedTxnCountQuery = new StringBuilder("SELECT ");
				totalDeclinedTxnCountQuery.append("DISTINCT atm.txn_id AS declinedTransactionCount ");
				totalDeclinedTxnCountQuery.append("FROM account_tran_master atm ");
				totalDeclinedTxnCountQuery.append("WHERE atm.response_code <> '00' ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					totalDeclinedTxnCountQuery.append("AND atm.switch_txn_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
					totalDeclinedTxnCountQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59' ");
				}
				totalDeclinedTxnCountQuery.append("AND atm.txn_id NOT IN ("+totalTINTOUTCountQuery+") ");
				
				
				
				StringBuilder totalTransactionsQuery = new StringBuilder("SELECT ");
				totalTransactionsQuery.append("(SELECT COUNT(*) FROM ("+totalTxnCountQuery+") t ) ");
				totalTransactionsQuery.append(" AS totalTxnCount,");
				
				totalTransactionsQuery.append("(SELECT COUNT(*) FROM ("+totalSucessTxnCountQuery+") t ) ");
				totalTransactionsQuery.append(" AS totalSuccessTxnCount,");
				
				totalTransactionsQuery.append("(SELECT COUNT(*) FROM ("+totalDeclinedTxnCountQuery+") t ) ");
				totalTransactionsQuery.append(" AS totalDeclinedTxnCount ");
				
//				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
//						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
//				{
//					totalTransactionsQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
//					totalTransactionsQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
//				}
				
				List<DashboardInternalDTO>  dashboardTxnData = 
						jdbcTemplate.query(
								totalTransactionsQuery.toString(),
						 new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), new Object[]
						  {});
				if(dashboardTxnData.isEmpty())
				{
					DashboardInternalDTO dashboardInternalDto = new DashboardInternalDTO();
					return dashboardInternalDto;
				}
				else
				{
					DashboardInternalDTO dashboardInternalDTO = dashboardTxnData.get(0);
					return dashboardInternalDTO;
				}
			}
			
	
			@Override
			public DashboardInternalDTO getSuccessAndDeclinedTransactionEntriesByDateV3(
					DashboardRequest dashboardRequest) {
				
				StringBuilder totalTINTOUTCountQuery = new StringBuilder("SELECT ");
				totalTINTOUTCountQuery.append("DISTINCT(atm.txn_id) ");
				totalTINTOUTCountQuery.append("FROM account_tran_master atm ");
				totalTINTOUTCountQuery.append("WHERE atm.tran_type IN ('TIN','TOT') ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					totalTINTOUTCountQuery.append("AND atm.switch_txn_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
					totalTINTOUTCountQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
				}
				
				StringBuilder totalTransactionsQuery = new StringBuilder("SELECT ");
				totalTransactionsQuery.append("COUNT(*) AS totalTxnEntries,");
				totalTransactionsQuery.append("COALESCE(SUM(CASE WHEN atm.response_code = '00' THEN 1 ELSE 0 END), 0) AS totalSuccessTxnEntries,");
				totalTransactionsQuery.append("COALESCE(SUM(CASE WHEN atm.response_code <> '00' THEN 1 ELSE 0 END), 0) AS totalDeclinedTxnEntries ");
				totalTransactionsQuery.append("FROM account_tran_master atm ");
				totalTransactionsQuery.append("WHERE atm.txn_id NOT IN ("+totalTINTOUTCountQuery+") ");
				if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
						&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
				{
					totalTransactionsQuery.append("AND local_tran_date BETWEEN '" + dashboardRequest.getFromDate().trim() + "' ");
					totalTransactionsQuery.append("AND '" + dashboardRequest.getToDate().trim() + "'");
				}
				
				List<DashboardInternalDTO>  dashboardTxnData = 
						jdbcTemplate.query(
								totalTransactionsQuery.toString(),
						 new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), new Object[]
						  {});
				if(dashboardTxnData.isEmpty())
				{
					DashboardInternalDTO dashboardInternalDto = new DashboardInternalDTO();
					return dashboardInternalDto;
				}
				else
				{
					DashboardInternalDTO dashboardInternalDTO = dashboardTxnData.get(0);
					return dashboardInternalDTO;
				}
			}


			@Override
			public ProcessWebResponse getTxnReportSearchList(String keyword, String fromDate, String toDate,String pageno, int rwcount) 
			{
				ProcessWebResponse processResponse = new ProcessWebResponse();
				try
				  {
					StringBuilder sqlQuery = new StringBuilder();
					sqlQuery.append("SELECT (SELECT COUNT(*) FROM account_tran_master atm WHERE ");
					sqlQuery.append("atm.txn_id LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.tran_type LIKE CONCAT('%', LOWER('").append(keyword).append("'), '%') ");
					sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.from_account_number LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.to_account_number LIKE '%").append(keyword).append("%' AND atm.local_tran_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
					sqlQuery.append("DATE(atm.local_tran_date) AS txn_date,TIME(atm.local_tran_time) AS txn_Time,atm.txn_id AS strTxn_id ,atm.tran_type AS strTran_type, ");
					sqlQuery.append("atm.transaction_amount AS strTransaction_amount,atm.response_code AS strResponseCode, ");
					sqlQuery.append("atm.from_account_number AS strFrom_account_number,atm.to_account_number AS strTo_account_number,atm.tran_start_date_time AS tranStartDateTime ,atm.tran_end_date_time AS tranEndDateTime ");
					sqlQuery.append("FROM account_tran_master atm WHERE ");
					sqlQuery.append("atm.txn_id LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.tran_type LIKE CONCAT('%', LOWER('").append(keyword).append("'), '%') ");
					sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.from_account_number LIKE '%").append(keyword).append("%' ");
					sqlQuery.append("OR atm.to_account_number LIKE '%").append(keyword).append("%' AND atm.local_tran_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
					sqlQuery.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
					
				    System.out.println(sqlQuery.toString());
				    List<AccountTranMaster> txnResportSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
				    new BeanPropertyRowMapper<AccountTranMaster>(AccountTranMaster.class),
					new Object[] {});
				    if (txnResportSearchlist.isEmpty())
					 {
							processResponse.setMessage("Data Not Found");
							processResponse.setStatus("Failed");
							processResponse.setCode("E0000");
					 }
					 else
					 {
							processResponse.setCode("S0000");
							processResponse.setAccountTranMaster(txnResportSearchlist);
							processResponse.setTotalElementsSize(txnResportSearchlist.get(0).getStrTotalCount());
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



