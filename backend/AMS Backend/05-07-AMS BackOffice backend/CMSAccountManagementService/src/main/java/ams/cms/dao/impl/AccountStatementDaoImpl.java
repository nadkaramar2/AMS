package ams.cms.dao.impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.dao.AccountStatementDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountStatement;
import ams.cms.util.ProcessWebResponse;

@Repository
public class AccountStatementDaoImpl extends AbstractGenericDao<AccountStatement> implements AccountStatementDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountStatementDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<AccountStatement> getAccountStatementBasedonParameter(AccountStatement accountStatement) 
	{
		try
		{
			String statementQuery = "SELECT account_number AS strAccountNumber, "
					+ "account_type AS strAccountType, transaction_id AS strTranID, "
					+ "transaction_date AS strTransactionDate, "
					+ "naration AS strTransactionDetails, transaction_id AS strTransactionID, "
					+ "transaction_amount AS strTransactionAmount, txn_mode AS strTranMode, "
					+ "closing_balance AS strClosingBalance,txn_type AS strTransactionType "
					+ "FROM account_statement "
					+ "where account_type = '"+accountStatement.getStrAccountType()+"' AND account_number = '"+accountStatement.getStrAccountNumber()+"' "
					+ "and transaction_date BETWEEN '"+accountStatement.getFromDate()+" 00:00:00' AND '"+accountStatement.getToDate()+" 23:59:59' "
					+ "ORDER BY transaction_date DESC";
			
			List<AccountStatement> accountStatementsList = jdbcTemplate.query(statementQuery,
					new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class),
			new Object[] 
			{ 
					//accountStatement.getStrAccountType(), 
					//accountStatement.getStrAccountNumber(),
					//accountStatement.getFromDate(), 
					//accountStatement.getToDate()
			});
			return accountStatementsList;
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			//e.printStackTrace();
		}
		return null;
	}

	@SuppressWarnings({ "unchecked", "deprecation", "rawtypes" })
	@Override
	public List<AccountStatement> getAccountStatementlist(AccountStatement accountStatement) 
	{
		try 
		{
				          
			Criteria criteria = createEntityCriteria();
			{
			if(accountStatement.getStrTransactionDate() != null && accountStatement.getStrTransactionDate().trim().length() > 0)
			   criteria.add(Restrictions.eq("fromDate",accountStatement.getStrTransactionDate()));
			}
			if(accountStatement.getStrTransactionDate() != null && accountStatement.getStrTransactionDate().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("toDate",accountStatement.getStrTransactionDate()));
			}
			if(accountStatement.getStrAccountType() != null && accountStatement.getStrAccountType().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("strAccountType",accountStatement.getStrAccountType()));
			}
			if(accountStatement.getStrAccountNumber() != null && accountStatement.getStrAccountNumber().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("strAccountNumber",accountStatement.getStrAccountNumber()));
			}
			
			List<AccountStatement> accountlist = (List<AccountStatement>) criteria.list();
			if (accountlist !=null && accountlist.size() > 0) 
			{
				return accountlist;
			}
		}
		catch (Exception e) 
		{
			System.out.println("Exception in getAccountstatementlist::"+e);
			e.printStackTrace();
		}
		return null;
	}
	
	//for account statement last 5 record fetch DaoImpl
	@Override
	public List<AccountStatement> updateAccountStatementlist(AccountStatement accountStatement) 
	{
		try
		{
			String statementQuery = "SELECT participant_id AS strParticipantId,account_number AS strAccountNumber, "
					+"account_type AS strAccountType,closing_balance AS strClosingBalance, "  
					+"transaction_amount AS strTransactionAmount, " 
					+"transaction_date AS strTransactionDate,transaction_id AS strTransactionID, " 
					+"txn_type AS strTransactionType, txn_mode AS strTranMode FROM account_statement "
					+"where account_type = ? AND account_number = ? " 
					+"ORDER BY transaction_date DESC LIMIT 5 ";
			
			List<AccountStatement> accountStatementsList = jdbcTemplate.query(statementQuery,
					new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class),
			new Object[] 
			{ 
					accountStatement.getStrAccountType(), 
					accountStatement.getStrAccountNumber()
			});
			return accountStatementsList;
		}
		catch (Exception e)
		{
			System.out.println("getAccountStatementBasedonParameter::"+e);
			e.printStackTrace();
		}
		return null;	
	}

	@Override
	public List<AccountStatement> getAccountStatements(AccountStatement accountStatement) 
	{
		try 
		{
			String accounStatementQuery = "SELECT CONCAT_WS(' ', acmst.first_name, acmst.middle_name, acmst.last_name) AS strAccountHolderName,"
					+ "accstmt.account_number AS strAccountNumber, accstmt.account_type AS strAccountType, "
					+ "DATE(accstmt.transaction_date) AS strTxnDate, TIME(accstmt.transaction_date) AS strTxnTime,"
					+ "accstmt.transaction_id AS strTransactionID, accstmt.transaction_date AS strTransactionDate, "
					+ "accstmt.transaction_amount AS strTransactionAmount, accstmt.closing_balance AS strClosingBalance, "
					+ "accstmt.naration AS strTransactionDetails, accstmt.txn_type AS strTranType, "
					+ "accstmt.txn_mode AS strTranMode "
					+ "from account_statement accstmt LEFT JOIN account_master acmst "
					+ "ON accstmt.account_number = acmst.account_number "
					+ "where accstmt.account_type = '"+accountStatement.getStrAccountType()+"' "
					+ "and accstmt.account_number = '"+accountStatement.getStrAccountNumber()+"' "
					+ "and accstmt.transaction_date BETWEEN '"+accountStatement.getFromDate()+" 00:00:00' "
					+ "AND '"+accountStatement.getToDate()+" 23:59:59' "
					+ "ORDER BY accstmt.transaction_date DESC";
			
			System.out.println("accounStatementQuery::"+accounStatementQuery);
			
			List<AccountStatement> getAccountStatement = jdbcTemplate.query(accounStatementQuery,
			new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class), 
			new Object[]
			{ 
				/*accountStatement.getStrAccountType(), 
				accountStatement.getStrAccountNumber(),
				accountStatement.getFromDate(), 
				accountStatement.getToDate()*/ 
			});

			System.out.println("getAccountStatements:::" + getAccountStatement.size());
			return getAccountStatement;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<AccountStatement> getAccountStatementByDate(AccountStatement accountStatement) 
	{
		try 
		{
			String accounStatementQuery = "SELECT CONCAT_WS(' ', acmst.first_name, acmst.middle_name, acmst.last_name) AS strAccountHolderName,"
					+ "accstmt.account_number AS strAccountNumber, accstmt.account_type AS strAccountType, "
					+ "accstmt.transaction_id AS strTransactionID, accstmt.transaction_date AS strTransactionDate, "
					+ "accstmt.transaction_amount AS strTransactionAmount, accstmt.closing_balance AS strClosingBalance, "
					+ "accstmt.naration AS strTransactionDetails, accstmt.txn_type AS strTranType, "
					+ "accstmt.txn_mode AS strTranMode "
					+ "from account_statement accstmt LEFT JOIN account_master acmst "
					+ "ON accstmt.account_number = acmst.account_number "
					+ "where is_gl_type = 'N' "
					+ "and accstmt.transaction_date BETWEEN ? AND ? "
					+ "ORDER BY accstmt.transaction_date DESC";
			
			List<AccountStatement> getAccountStatement = jdbcTemplate.query(accounStatementQuery,
			new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class), 
			new Object[]
			{ 
				accountStatement.getFromDate(), 
				accountStatement.getToDate() 
			});

			System.out.println("getAccountStatements:::" + getAccountStatement.size());
			return getAccountStatement;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public List<AccountStatement> getAccountTranscation(AccountStatement accountStatement) 
	{
		try
		{
			String statementQuery = "SELECT transaction_id AS strTransactionID,account_type AS strAccountType, "
					+ "closing_balance AS strClosingBalance,transaction_amount AS transactionAmount, "
					+ "transaction_date AS strTransactionDate,txn_type AS strTransactionType, "  
					+ "txn_mode AS strTranMode FROM account_statement where account_type = '"+accountStatement.getStrAccountType()+"' "
					+ "AND account_number = '"+accountStatement.getStrAccountNumber()+"' "
					+ "AND transaction_date BETWEEN '"+accountStatement.getFromDate()+" 00:00:00' "
					+ "AND '"+accountStatement.getToDate()+" 23:59:59' ORDER BY transaction_date DESC ";
			
			List<AccountStatement> accountTranList = jdbcTemplate.query(statementQuery,
			new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class),
			new Object[] 
			{ 
					//accountStatement.getStrAccountType(), 
					//accountStatement.getStrAccountNumber(),
					//accountStatement.getFromDate(),
					//accountStatement.getToDate()
					
			});
			return accountTranList;
		}
		catch (Exception e)
		{
			System.out.println("getAccountTransactionParametere::"+e);
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<AccountStatement> getLastFiveAccountTxn(AccountStatement accountStatement) 
	{
		try 
		{
			String statementQuery = "SELECT transaction_id AS strTransactionID,account_type AS strAccountType, "
					+ "closing_balance AS strClosingBalance,transaction_amount AS transactionAmount, "
					+ "transaction_date AS strTransactionDate,txn_type AS strTransactionType, "  
					+ "txn_mode AS strTranMode FROM account_statement where account_type = ? AND account_number = ?"
			        + "ORDER BY transaction_date DESC LIMIT 5 ";
			List<AccountStatement> accountTranList = jdbcTemplate.query(statementQuery,
					new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class),
			new Object[] 
			{ 
					accountStatement.getStrAccountType(), 
					accountStatement.getStrAccountNumber()
			});
			return accountTranList;	
		} catch (Exception e) 
		{
			System.out.println("getLastFiveAccountTxn::"+e);
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int[] batchEntryOfAccountStatementMaster(List<AccountStatement> accountStatements) 
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder batchInsertQuerySb = new StringBuilder("INSERT INTO account_statement");
			batchInsertQuerySb.append("(participant_id, account_number, account_type, closing_balance, is_gl_type, transaction_amount,");
			batchInsertQuerySb.append("transaction_date, naration, transaction_id, txn_type, txn_mode) ");
			batchInsertQuerySb.append("values(?,?,?,?,?,?,?,?,?,?,?)");
			
			return this.jdbcTemplate.batchUpdate(batchInsertQuerySb.toString(), new BatchPreparedStatementSetter() 
					{
						@Override
						public void setValues(PreparedStatement psmt, int i) throws SQLException 
						{
							psmt.setString(1, accountStatements.get(i).getStrParticipantId());
							psmt.setString(2, accountStatements.get(i).getStrAccountNumber());
							psmt.setString(3, accountStatements.get(i).getStrAccountType());
							psmt.setBigDecimal(4, accountStatements.get(i).getStrClosingBalance());
							psmt.setString(5, accountStatements.get(i).getStrIsGLType());
							psmt.setBigDecimal(6, accountStatements.get(i).getStrTransactionAmount());
							//psmt.setDate(7, Utils.getCurrentSqlDate());
							psmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
							psmt.setString(8, accountStatements.get(i).getStrNaration());
							psmt.setString(9, accountStatements.get(i).getStrTransactionID());
							psmt.setString(10, accountStatements.get(i).getStrTransactionType());
							psmt.setString(11, accountStatements.get(i).getStrTransactionMode());
						}
						
						@Override
						public int getBatchSize() {
							return accountStatements.size();
						}
					});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}
	
	@Override
	public List<AccountStatement> getAccountStatementListByDates(AccountStatement accountStatement) {
		try
		{
			String statementQuery = "SELECT account_number AS strAccountNumber, "
					+ "account_type AS strAccountType, transaction_id AS strTranID, "
					+ "DATE(transaction_date) AS strTxnDate, TIME(transaction_date) AS strTxnTime, "
					+ "transaction_date AS strTransactionDate, "
					+ "naration AS strTransactionDetails, transaction_id AS strTransactionID, "
					+ "transaction_amount AS strTransactionAmount, txn_mode AS strTranMode, "
					+ "closing_balance AS strClosingBalance,txn_type AS strTransactionType "
					+ "FROM account_statement where "
					+ " transaction_date BETWEEN '"+accountStatement.getFromDate()+" 00:00:00' AND '"+accountStatement.getToDate()+" 23:59:59' "
					+ "ORDER BY transaction_date DESC";
			
			List<AccountStatement> accountStatementsList = jdbcTemplate.query(statementQuery,
					new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class),
			new Object[] 
			{ 
			
			});
			return accountStatementsList;
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			//e.printStackTrace();
		}
		return null;
	}

	@Override
	public String getAccountStatementListAmt(AccountStatement accountStatement) {
		try 
		{
			String sql = "SELECT SUM(ast.transaction_amount) AS totaTxnAmount FROM account_statement AS ast"
					+" WHERE ast.txn_mode = '"+accountStatement.getStrTranMode()+"' AND "
							+ "account_type = '"+accountStatement.getStrAccountType()+"' AND ast.transaction_date"
					+" BETWEEN '"+accountStatement.getFromDate()+" 00:00:00' "
					+"AND '"+accountStatement.getToDate()+" 23:59:59' ORDER BY transaction_date DESC ";
			String strControlAccountBalance = this.jdbcTemplate.queryForObject(sql, String.class, new Object[] {} );
			if (strControlAccountBalance!=null && strControlAccountBalance.trim().length() > 0) 
			{
				strControlAccountBalance = strControlAccountBalance;
			}
			return strControlAccountBalance;
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public ProcessWebResponse getAccountStatementPaginationData(AccountStatement accountStatement, String pageno,
			int rwcount) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
	    /*	 StringBuilder statementQuery=new StringBuilder(" SELECT (SELECT COUNT(*) from account_statement accstmt LEFT JOIN account_master acmst ");
			 statementQuery.append("ON accstmt.account_number = acmst.account_number ");
			 statementQuery.append("where accstmt.account_type = '"+accountStatement.getStrAccountType()+"' ");
			 statementQuery.append("and accstmt.account_number = '"+accountStatement.getStrAccountNumber()+"' ");
	   	     statementQuery.append("and accstmt.transaction_date BETWEEN '"+accountStatement.getFromDate()+" 00:00:00' ");
     		 statementQuery.append("AND '"+accountStatement.getToDate()+" 23:59:59' ");
     		 statementQuery.append(") AS strTotalCount,");
			 statementQuery.append("CONCAT_WS(' ', acmst.first_name, acmst.middle_name, acmst.last_name) AS strAccountHolderName,");
			 statementQuery.append("accstmt.account_number AS strAccountNumber, accstmt.account_type AS strAccountType, ");
			 statementQuery.append("DATE(accstmt.transaction_date) AS strTxnDate, TIME(accstmt.transaction_date) AS strTxnTime,");
     		 statementQuery.append("accstmt.transaction_id AS strTransactionID, accstmt.transaction_date AS strTransactionDate, ");
	   		 statementQuery.append("accstmt.transaction_amount AS strTransactionAmount, accstmt.closing_balance AS strClosingBalance, ");
			 statementQuery.append("accstmt.naration AS strTransactionDetails, accstmt.txn_type AS strTranType, ");
			 statementQuery.append("accstmt.txn_mode AS strTranMode ");
			 statementQuery.append("from account_statement accstmt LEFT JOIN account_master acmst ");
			 statementQuery.append("ON accstmt.account_number = acmst.account_number ");
			 statementQuery.append("where accstmt.account_type = '"+accountStatement.getStrAccountType()+"' ");
			 statementQuery.append("and accstmt.account_number = '"+accountStatement.getStrAccountNumber()+"' ");
	   	     statementQuery.append("and accstmt.transaction_date BETWEEN '"+accountStatement.getFromDate()+" 00:00:00' ");
     		 statementQuery.append("AND '"+accountStatement.getToDate()+" 23:59:59' ");
			 statementQuery.append("order by accstmt.transaction_date ASC LIMIT "+pageno+" OFFSET "+rwcount+"");
		*/		//+ "ORDER BY accstmt.transaction_date DESC";
			
			StringBuilder statementQuery = new StringBuilder("SELECT (SELECT COUNT(*) FROM account_statement accstmt LEFT JOIN account_master acmst ");
			statementQuery.append("ON accstmt.account_number = acmst.account_number ");
			statementQuery.append("WHERE accstmt.account_type = '" + accountStatement.getStrAccountType() + "' ");
			statementQuery.append("AND accstmt.account_number = '" + accountStatement.getStrAccountNumber() + "' ");
			statementQuery.append("AND accstmt.transaction_date BETWEEN '" + accountStatement.getFromDate() + " 00:00:00' ");
			statementQuery.append("AND '" + accountStatement.getToDate() + " 23:59:59') AS strTotalCount, ");
			statementQuery.append("CONCAT_WS(' ', acmst.first_name, acmst.middle_name, acmst.last_name) AS strAccountHolderName, ");
			statementQuery.append("accstmt.account_number AS strAccountNumber, accstmt.account_type AS strAccountType, ");
			statementQuery.append("DATE(accstmt.transaction_date) AS strTxnDate, TIME(accstmt.transaction_date) AS strTxnTime, ");
			statementQuery.append("accstmt.transaction_id AS strTransactionID, accstmt.transaction_date AS strTransactionDate, ");
			statementQuery.append("accstmt.transaction_amount AS strTransactionAmount, accstmt.closing_balance AS strClosingBalance, ");
			statementQuery.append("accstmt.naration AS strTransactionDetails, accstmt.txn_type AS strTranType, ");
			statementQuery.append("accstmt.txn_mode AS strTranMode, cm.active_tier AS strActiveTier, ");
			statementQuery.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.tier1_daily_cum_limit ");
			statementQuery.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_daily_cum_limit ");
			statementQuery.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_daily_cum_limit ");
			statementQuery.append("ELSE NULL END AS dailyAssignCummulativelimit, ");
			statementQuery.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.available_tier1_daily_cum_limit ");
			statementQuery.append("WHEN cm.active_tier = 'tier2' THEN tam.available_tier2_daily_cum_limit ");
			statementQuery.append("WHEN cm.active_tier = 'tier3' THEN tam.available_tier3_daily_cum_limit ");
			statementQuery.append("ELSE NULL END AS availabledailyCummulativelimit, ");
			statementQuery.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.tier1_cummulative_balance ");
			statementQuery.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_cummulative_balance ");
			statementQuery.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_cummulative_balance ");
			statementQuery.append("ELSE NULL END AS assignCummulativeBalance ");
			statementQuery.append("FROM account_statement accstmt LEFT JOIN account_master acmst ON accstmt.account_number = acmst.account_number ");
			statementQuery.append("INNER JOIN tier_account_master AS tam ON tam.account_no = accstmt.account_number INNER JOIN customer_master AS cm ON cm.cust_id = tam.cust_id ");
			statementQuery.append("WHERE accstmt.account_type = '" + accountStatement.getStrAccountType() + "' ");
			statementQuery.append("AND accstmt.account_number = '" + accountStatement.getStrAccountNumber() + "' ");
			statementQuery.append("AND accstmt.transaction_date BETWEEN '" + accountStatement.getFromDate() + " 00:00:00' AND '" + accountStatement.getToDate() + " 23:59:59' ");
			statementQuery.append("ORDER BY accstmt.transaction_date ASC LIMIT " + pageno + " OFFSET " + rwcount);

		
			 System.out.println("........."+statementQuery);
			List<AccountStatement> glAccountTypeMasters = this.jdbcTemplate.query(statementQuery.toString(),
          (RowMapper<AccountStatement>) new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class), 
					new Object[] {}
			);
			if (glAccountTypeMasters.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
			}
			else {
				processResponse.setCode("S0000");
				processResponse.setAccountStatementList(glAccountTypeMasters);
				processResponse.setTotalElementsSize(glAccountTypeMasters.get(0).getStrTotalCount());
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
	

	//added by ankit for dashboard -
	@Override
	public Map<String, Object> getTotalTxnCountAndAmount(AccountStatement accountStatement)
	{

		try
		{	
			String responseStatus = "00";
			StringBuilder getCount = new StringBuilder("SELECT COUNT(txn_id) AS totalTxnCount ");
			getCount.append("FROM account_tran_master ");
			getCount.append("WHERE response_code = '" + responseStatus + "' ");
			if(accountStatement.getFromDate() != null && !accountStatement.getFromDate().trim().isEmpty()
					&& accountStatement.getToDate() != null && !accountStatement.getToDate().trim().isEmpty())
			{
				getCount.append("AND local_tran_date BETWEEN '" + accountStatement.getFromDate().trim() + "' ");
				getCount.append("AND '" + accountStatement.getToDate().trim() + "'");
			}
			Integer totalTxnCount = jdbcTemplate.queryForObject(getCount.toString(), Integer.class);
			
			
			StringBuilder objectQuery = new StringBuilder("SELECT COUNT(txn_id) AS totalDeclinedTxnCount ,");
			objectQuery.append("COALESCE(SUM(transaction_amount),0) AS totalDeclinedTxnAmount ");
			objectQuery.append("FROM account_tran_master ");
			objectQuery.append("WHERE response_code <> '" + responseStatus + "' ");
			if(accountStatement.getFromDate() != null && !accountStatement.getFromDate().trim().isEmpty()
					&& accountStatement.getToDate() != null && !accountStatement.getToDate().trim().isEmpty())
			{
				objectQuery.append("AND local_tran_date BETWEEN '" + accountStatement.getFromDate().trim() + "' ");
				objectQuery.append("AND '" + accountStatement.getToDate().trim() + "'");
			}
			
			Map<String, Object> mapDeclineData = jdbcTemplate.queryForMap(objectQuery.toString());
			
			Object totalDeclinedTxnCount =  mapDeclineData.get("totalDeclinedTxnCount");
			Object totalDeclinedTxnAmount =  mapDeclineData.get("totalDeclinedTxnAmount");
			
			
			StringBuilder queryBuilder = new StringBuilder("SELECT ");
			queryBuilder.append("COUNT(CASE WHEN ast.txn_mode = 'DEBIT' THEN 1 END) AS totalDebitTxnCount, ");
			//queryBuilder.append("SUM(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount  ELSE 0 END) AS toalDebitTxnAmount, ");
			queryBuilder.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS toalDebitTxnAmount, ");
			queryBuilder.append("COUNT(CASE WHEN ast.txn_mode = 'CREDIT' THEN 1 END) AS totalCreditTxnCount, ");
			//queryBuilder.append("SUM(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount  ELSE 0 END) AS toalCreditTxnAmount ");
			queryBuilder.append("COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS toalCreditTxnAmount ");
			queryBuilder.append("FROM account_statement AS ast ");
			
			if(accountStatement.getFromDate() != null && !accountStatement.getFromDate().trim().isEmpty()
					&& accountStatement.getToDate() != null && !accountStatement.getToDate().trim().isEmpty())
			{
				queryBuilder.append("WHERE transaction_date BETWEEN '" + accountStatement.getFromDate().trim() + " 00:00:00' ");
				queryBuilder.append("AND '" + accountStatement.getToDate().trim() + " 23:59:59'");
			}
			
			Map<String, Object> mapTxnData = jdbcTemplate.queryForMap(queryBuilder.toString());
			
			mapTxnData.put("totalDeclinedTxnCount", totalDeclinedTxnCount);
			mapTxnData.put("totalDeclinedTxnAmount", totalDeclinedTxnAmount);
			mapTxnData.put("totalTxnCount", totalTxnCount);
			
			
			
			
			return mapTxnData;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	return null;
	}
	//added by ankit for dashboard -
	
	//added by ankit for dashboard -
		@Override
		public DashboardInternalDTO getCreditDebitAmountAndCountByDate(DashboardRequest dashboardRequest)
		{
			StringBuilder CdtDbtTxnQuery = new StringBuilder("SELECT ");
			CdtDbtTxnQuery.append("COUNT(txn_mode) AS totalStatementCount,");
			CdtDbtTxnQuery.append("COALESCE(SUM(CASE WHEN ast.txn_mode = 'CREDIT' THEN 1 ELSE 0 END), 0) AS totalAccountCreditTxnCount,");
			CdtDbtTxnQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccountCreditTxnAmount, ");
			CdtDbtTxnQuery.append("COALESCE(SUM(CASE WHEN ast.txn_mode = 'DEBIT' THEN 1 ELSE 0 END), 0) AS totalAccountDebitTxnCount, ");
			CdtDbtTxnQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccountDebitTxnAmount ");
			CdtDbtTxnQuery.append("FROM account_statement ast ");
			//CdtDbtTxnQuery.append("WHERE ast.txn_type NOT IN ('TOT','TIN') ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				CdtDbtTxnQuery.append("WHERE transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				CdtDbtTxnQuery.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			
			List<DashboardInternalDTO> accountTxnData = this.jdbcTemplate.query(CdtDbtTxnQuery.toString(),
			          (RowMapper<DashboardInternalDTO>) new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), 
								new Object[] {}
						);
			
			if(accountTxnData.isEmpty())
			{
				DashboardInternalDTO dashboardInternalDTO =new DashboardInternalDTO();
				return dashboardInternalDTO;
			}
			else
			{
				return accountTxnData.get(0);
			}
		}
		//added by ankit for dashboard -
		
		//created v3 new for dashboard to remove the reverse transactions
				@Override
				public DashboardInternalDTO getCreditDebitAmountAndCountByDateV3(DashboardRequest dashboardRequest)
				{
					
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
					
					StringBuilder getSuccessTxn = new StringBuilder("SELECT ");
					getSuccessTxn.append("DISTINCT(atm.txn_id) ");
					getSuccessTxn.append("FROM account_tran_master atm ");
					getSuccessTxn.append("WHERE atm.response_code = '00' ");
					if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
							&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
					{
						getSuccessTxn.append("AND atm.switch_txn_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
						getSuccessTxn.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
					}
					getSuccessTxn.append("AND atm.txn_id NOT IN ("+totalTINTOUTCountQuery+") ");
					
					
					
					
					StringBuilder CdtDbtTxnQuery = new StringBuilder("SELECT ");
					CdtDbtTxnQuery.append("COUNT(txn_mode) AS totalStatementCount,");
					CdtDbtTxnQuery.append("COALESCE(SUM(CASE WHEN ast.txn_mode = 'CREDIT' THEN 1 ELSE 0 END), 0) AS totalAccountCreditTxnCount,");
					CdtDbtTxnQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccountCreditTxnAmount, ");
					CdtDbtTxnQuery.append("COALESCE(SUM(CASE WHEN ast.txn_mode = 'DEBIT' THEN 1 ELSE 0 END), 0) AS totalAccountDebitTxnCount, ");
					CdtDbtTxnQuery.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalAccountDebitTxnAmount ");
					CdtDbtTxnQuery.append("FROM account_statement ast ");
					CdtDbtTxnQuery.append("WHERE ast.transaction_id IN ("+getSuccessTxn+") ");
					
					
					
					List<DashboardInternalDTO> accountTxnData = this.jdbcTemplate.query(CdtDbtTxnQuery.toString(),
					          (RowMapper<DashboardInternalDTO>) new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), 
										new Object[] {}
								);
					
					if(accountTxnData.isEmpty())
					{
						DashboardInternalDTO dashboardInternalDTO =new DashboardInternalDTO();
						return dashboardInternalDTO;
					}
					else
					{
						return accountTxnData.get(0);
					}
				}
				//created v3 new for dashboard to remove the reverse transactions

	 @Override
	 public ProcessWebResponse getAccountStatementSearchList(String keyword, String fromDate, String toDate,String pageno, int rwcount) {
		  ProcessWebResponse processResponse = new ProcessWebResponse();
		  try
		  {
			  StringBuilder sb = new StringBuilder();
			  sb.append("SELECT ");
			  sb.append("(SELECT COUNT(*) FROM account_statement ast ");
			  sb.append("WHERE ast.transaction_id LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.txn_type LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.transaction_amount LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.closing_balance LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.txn_mode LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.naration LIKE '%").append(keyword).append("%' AND ast.transaction_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			  sb.append(" ast.transaction_id AS strTransactionID,");
			  sb.append("ast.txn_type as strTranType,");
			  sb.append(" ast.transaction_amount AS strTransactionAmount,");
			  sb.append("ast.closing_balance AS strClosingBalance,");
			  sb.append(" ast.txn_mode AS strTranMode,");
			  sb.append("ast.naration AS strTransactionDetails,");
			  sb.append("DATE(ast.transaction_date) AS strTxnDate,");
			  sb.append("TIME(ast.transaction_date) AS strTxnTime FROM account_statement ast ");
			  sb.append("WHERE ast.transaction_id LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.txn_type LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.transaction_amount LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.closing_balance LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.txn_mode LIKE '%").append(keyword).append("%' ");
			  sb.append("OR ast.naration LIKE '%").append(keyword).append("%' AND ast.transaction_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ");
			  sb.append("order by ast.transaction_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			   
		    System.out.println(sb.toString());
		    List<AccountStatement> serachAcctStatementlist = this.jdbcTemplate.query(sb.toString(),
		    new BeanPropertyRowMapper<AccountStatement>(AccountStatement.class),
			new Object[] {} );
		    if (serachAcctStatementlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setSerachAcctStatementlist(serachAcctStatementlist);
					processResponse.setTotalElementsSize(serachAcctStatementlist.get(0).getStrTotalCount());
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
	public ProcessWebResponse serchByCashBackAccountStatement(String keyword, String fromDate, String toDate,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM cashback_account_statement atm WHERE ");
			sqlQuery.append("atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_cashback LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_gl_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cashback LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.naration LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%'AND atm.transaction_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			
			sqlQuery.append(" atm.id AS strId , atm.participant_id AS strParticipantId  ,atm.cust_id AS custId ,atm.cid AS cid , atm.account_number AS strAccountNumber , atm.account_type AS strAccountType , ");
			sqlQuery.append("atm.total_cashback AS totalCashback,atm.is_gl_type AS strIsGLType, ");
			sqlQuery.append("atm.cashback AS cashback, atm.transaction_date AS transactionDate  ,atm.naration AS strNaration , atm.transaction_id as strTransactionID  ,  ");
			sqlQuery.append("atm.txn_type AS strTransactionType ,atm.txn_mode AS strTransactionMode , atm.entity_info as entityInfo    ");
			
			
			sqlQuery.append("FROM cashback_account_statement atm WHERE ");
			sqlQuery.append("atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_cashback LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_gl_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.cashback LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.naration LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%' AND atm.transaction_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by atm.transaction_date desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		   
			System.out.println(sqlQuery.toString());
		    List<CashbackAccountStatement> txnResportSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<CashbackAccountStatement>(CashbackAccountStatement.class),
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
					processResponse.setCashbackAccountStatement(txnResportSearchlist);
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

	@Override
	public ProcessWebResponse serchByRewardAccountStatement(String keyword , String PageNo , int rowCount) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM reward_point_account_statement atm WHERE ");
			sqlQuery.append("atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.points LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_gl_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_available_points LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.naration LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.points_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.points_descr LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			
			sqlQuery.append("atm.id AS id ,atm.participant_id AS participantId , atm.account_number AS accountNumber , atm.account_type AS accountType, ");
			sqlQuery.append("atm.points AS points,atm.is_gl_type AS isGLType, ");
			sqlQuery.append("atm.total_available_points AS totalAvailablePoints,atm.transaction_date AS transactionDate , atm.naration as naration  , atm.entity_info AS entityInfo  , ");
			sqlQuery.append("atm.transaction_id AS transactionId ,atm.txn_type AS transactionType , atm.txn_mode as transactionMode , atm.points_type AS pointsType , atm.points_descr AS  pointsDescr  ");
		
			sqlQuery.append("FROM reward_point_account_statement atm WHERE ");
			sqlQuery.append("atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.points LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_gl_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_available_points LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.naration LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.points_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.points_descr LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("order by atm.transaction_date desc LIMIT "+PageNo+" OFFSET "+rowCount+" ");
		    
			System.out.println(sqlQuery.toString());
		    List<RewardPointAccountStatement> rewardPointAccountStatement = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<RewardPointAccountStatement>(RewardPointAccountStatement.class),
			new Object[] {});
		    if (rewardPointAccountStatement.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setRewardPointAccountStatement(rewardPointAccountStatement);
					processResponse.setTotalElementsSize(rewardPointAccountStatement.get(0).getStrTotalCount());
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

