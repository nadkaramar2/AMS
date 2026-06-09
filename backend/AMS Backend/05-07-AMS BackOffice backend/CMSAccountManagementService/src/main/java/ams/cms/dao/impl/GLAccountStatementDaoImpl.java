package ams.cms.dao.impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.model.AccountStatementHeader;
import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.dao.GLAccountStatementDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Repository
public class GLAccountStatementDaoImpl extends AbstractGenericDao<GLAccountStatement> implements GLAccountStatementDao 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(GLAccountStatementDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<GLAccountStatement> getGLAccountStatement(GLAccountStatement glAccountStatement) 
	{
		try 
		{
			StringBuilder statementSelectQuerySb = new StringBuilder("SELECT accstmt.account_number AS strAccountNumber, accstmt.account_type AS strGLAccountType, ");
			statementSelectQuerySb.append("accstmt.tran_id AS strTxnId, accstmt.transaction_date AS strTransactionDate, ");
			statementSelectQuerySb.append("DATE(accstmt.transaction_date) AS strTxnDate, TIME(accstmt.transaction_date) AS strTxnTime,");
			statementSelectQuerySb.append("accstmt.amount AS strAmount, ");
			statementSelectQuerySb.append("accstmt.Ref AS strRef, accstmt.tran_type AS strTranType, accstmt.tran_mode AS strTranMode  ");
			statementSelectQuerySb.append("from gl_account_statement accstmt LEFT JOIN gl_account_type_master acmst  ");
			statementSelectQuerySb.append("ON accstmt.account_number = acmst.account_number ");
			statementSelectQuerySb.append("where accstmt.account_type = '"+glAccountStatement.getStrGLAccountType()+"' and accstmt.account_number = '"+glAccountStatement.getStrAccountNumber()+"'  ");
			statementSelectQuerySb.append("and accstmt.transaction_date BETWEEN '"+glAccountStatement.getFromDate()+" 00:00:00' AND '"+glAccountStatement.getToDate()+" 23:59:59'  ");
			statementSelectQuerySb.append("ORDER BY accstmt.transaction_date ASC");
			
			System.out.println("statementSelectQuerySb to String::"+statementSelectQuerySb.toString());
			
			List<GLAccountStatement> getAccountStatement = jdbcTemplate.query(statementSelectQuerySb.toString(), new BeanPropertyRowMapper<GLAccountStatement>(GLAccountStatement.class), new Object[] {});

			System.out.println("getAccountStatements:::" + getAccountStatement.size());
			return getAccountStatement;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	
	
	//added by sunil Y , new api creation for header response in gl account statement and account statement , started
	@Override
	public List<AccountStatementHeader> getAccountStatementAndGlDetails(String strAccountNumber) 
	{
		try 
		{
			StringBuilder statementSelectQuerySb = new StringBuilder("SELECT am.email AS strEmail, am.account_type AS strAccountType , am.closing_balance AS strClosingBalance ,");
			statementSelectQuerySb.append("atm.description AS strDescription, am.account_number As strAccountNumber ,");
			statementSelectQuerySb.append("CONCAT_WS(' ', am.address1, am.address2, am.address3) AS strAccountHolderAdress ,");
			statementSelectQuerySb.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName ");
			statementSelectQuerySb.append("FROM account_master am INNER JOIN account_type_master atm ON atm.account_type=am.account_type ");
			statementSelectQuerySb.append("WHERE am.account_number='"+strAccountNumber+"'");
			System.out.println("statementSelectQuerySb to String::"+statementSelectQuerySb.toString());
			
			
			List<AccountStatementHeader> getAccountStatement = jdbcTemplate.query(statementSelectQuerySb.toString(), new BeanPropertyRowMapper<AccountStatementHeader>(AccountStatementHeader.class), new Object[] {});
			
			return getAccountStatement;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;

			
	} 

	//added by sunil Y , new api creation for header response in gl account statement and account statement , started
	@Override
	public List<GLAccountTypeMaster> getGlDetailsHeader(String id) 
	{
		try 
		{
			StringBuilder statementSelectQuerySb = new StringBuilder("SELECT  glatm.account_type AS strAccountType , glatm.closing_balance AS strClosingBalance ,");
			statementSelectQuerySb.append("glatm.account_description AS strGLAccountDescription, glatm.account_number As strAccountNumber ");
			statementSelectQuerySb.append("  FROM gl_account_type_master glatm WHERE glatm.account_number='"+id+"'");
			System.out.println("statementSelectQuerySb to String::"+statementSelectQuerySb.toString());
			System.out.println(statementSelectQuerySb);			
			
			List<GLAccountTypeMaster> getAccountStatement = jdbcTemplate.query(statementSelectQuerySb.toString(), new BeanPropertyRowMapper<GLAccountTypeMaster>(GLAccountTypeMaster.class), new Object[] {});
			
			return getAccountStatement;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}


	@Override
	public int[] batchEntryOfGLAccountStatement(List<GLAccountStatement> glAccountStatements) 
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder batchInsertQuerySb = new StringBuilder("INSERT INTO gl_account_statement");
			batchInsertQuerySb.append("(account_type, account_number, Ref, tran_id, amount, closing_balance,");
			batchInsertQuerySb.append("transaction_date, tran_type, tran_mode, created_date) ");
			batchInsertQuerySb.append("values(?,?,?,?,?,?,?,?,?,?)");
			
			return this.jdbcTemplate.batchUpdate(batchInsertQuerySb.toString(), new BatchPreparedStatementSetter() 
					{
						@Override
						public void setValues(PreparedStatement psmt, int i) throws SQLException 
						{
							psmt.setString(1, glAccountStatements.get(i).getStrGLAccountType());
							psmt.setString(2, glAccountStatements.get(i).getStrAccountNumber());
							psmt.setString(3, glAccountStatements.get(i).getStrRef());
							psmt.setString(4, glAccountStatements.get(i).getStrTxnId());
							psmt.setBigDecimal(5, glAccountStatements.get(i).getStrAmount());
							psmt.setBigDecimal(6, glAccountStatements.get(i).getStrClosingBalance());
							//psmt.setDate(7, Utils.getCurrentSqlDate());
							psmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
							psmt.setString(8, glAccountStatements.get(i).getStrTranType());
							psmt.setString(9, glAccountStatements.get(i).getStrTranMode());
							psmt.setDate(10, Utils.getCurrentSqlDate());
						}
						
						@Override
						public int getBatchSize() {
							return glAccountStatements.size();
						}
					});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	} 
	
	@Override
	public String getGlAccountStatementListAmt(GLAccountStatement glAccountStatementObj) {
		try 
		{
			String sql = "SELECT SUM(glas.amount) AS totaTxnAmount FROM gl_account_statement  AS glas"
					+" WHERE glas.tran_mode  = '"+glAccountStatementObj.getStrTranMode()+"' AND "
							+ "glas.account_type = '"+glAccountStatementObj.getStrGLAccountType()+"' AND glas.transaction_date"
					+" BETWEEN '"+glAccountStatementObj.getFromDate()+" 00:00:00' "
					+"AND '"+glAccountStatementObj.getToDate()+" 23:59:59' ORDER BY transaction_date DESC ";
			String strglAccountStatementSum = this.jdbcTemplate.queryForObject(sql, String.class, new Object[] {} );
			if (strglAccountStatementSum!=null && strglAccountStatementSum.trim().length() > 0) 
			{
				strglAccountStatementSum = strglAccountStatementSum;
			}
			return strglAccountStatementSum;
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	} 
	
	@Override
	public List<GLAccountStatement> getGlDetailsBasedOnDateAndAccountType(GLAccountStatement glAccountStatement) {
		List<GLAccountStatement> getAccountStatement = new ArrayList<>();
		try 
		{
			StringBuilder statementSelectQuerySb = new StringBuilder("SELECT accstmt.account_number AS strAccountNumber, accstmt.account_type AS strGLAccountType,");
			statementSelectQuerySb.append("accstmt.tran_id AS strTxnId, accstmt.transaction_date AS strTransactionDate,");
			statementSelectQuerySb.append("DATE(accstmt.transaction_date) AS strTxnDate, TIME(accstmt.transaction_date) AS strTxnTime,");
			statementSelectQuerySb.append("accstmt.amount AS strAmount, accstmt.Ref AS strRef, accstmt.tran_type AS strTranType,");
			statementSelectQuerySb.append("accstmt.tran_mode AS strTranMode from gl_account_statement accstmt");
			statementSelectQuerySb.append(" WHERE accstmt.tran_type NOT IN('TIN','TOT') AND accstmt.account_type IN ");
			statementSelectQuerySb.append(" (SELECT gat.account_type FROM gl_account_type_master AS gat WHERE gat.third_party_allow = 'Y')");
			statementSelectQuerySb.append(" and accstmt.transaction_date BETWEEN '"+glAccountStatement.getFromDate()+" 00:00:00' AND '"+glAccountStatement.getToDate()+" 23:59:59'  ");
			statementSelectQuerySb.append("ORDER BY accstmt.transaction_date ASC");
			
			System.out.println("statementSelectQuerySb to String::"+statementSelectQuerySb.toString());
			
			List<GLAccountStatement> getAccountStatementObj = jdbcTemplate.query(statementSelectQuerySb.toString(), new BeanPropertyRowMapper<GLAccountStatement>(GLAccountStatement.class), new Object[] {});

			System.out.println("getAccountStatements:::" + getAccountStatement.size());
			return getAccountStatement = getAccountStatementObj;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		return getAccountStatement;
	}
	
	@Override
	public ProcessWebResponse getGLAccountStatementPaginationlist(GLAccountStatement glAccountStatement,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			StringBuilder statementSelectQuerySb=new StringBuilder(" SELECT (SELECT COUNT(*) from gl_account_statement accstmt ");
			statementSelectQuerySb.append("WHERE accstmt.tran_type NOT IN('TIN','TOT') AND accstmt.account_type IN ");
			statementSelectQuerySb.append("(SELECT gat.account_type FROM gl_account_type_master AS gat WHERE  gat.account_type = '"+glAccountStatement.getStrGLAccountType()+"')");
			statementSelectQuerySb.append(" and accstmt.transaction_date BETWEEN '"+glAccountStatement.getFromDate()+" 00:00:00' AND '"+glAccountStatement.getToDate()+" 23:59:59'  ");
			statementSelectQuerySb.append(") AS strTotalCount, ");
			statementSelectQuerySb.append("accstmt.account_number AS strAccountNumber, accstmt.closing_balance AS strClosingBalance,accstmt.account_type AS strGLAccountType,");
			statementSelectQuerySb.append("accstmt.tran_id AS strTxnId, accstmt.transaction_date AS strTransactionDate,");
			statementSelectQuerySb.append("DATE(accstmt.transaction_date) AS strTxnDate, TIME(accstmt.transaction_date) AS strTxnTime,");
			statementSelectQuerySb.append("accstmt.amount AS strAmount, accstmt.Ref AS strRef, accstmt.tran_type AS strTranType,");
			statementSelectQuerySb.append("accstmt.tran_mode AS strTranMode from gl_account_statement accstmt");
			statementSelectQuerySb.append(" WHERE accstmt.tran_type NOT IN('TIN','TOT') AND accstmt.account_type IN ");
			statementSelectQuerySb.append(" (SELECT gat.account_type FROM gl_account_type_master AS gat WHERE gat.account_type = '"+glAccountStatement.getStrGLAccountType()+"')");
			statementSelectQuerySb.append(" and accstmt.transaction_date BETWEEN '"+glAccountStatement.getFromDate()+" 00:00:00' AND '"+glAccountStatement.getToDate()+" 23:59:59'  ");
			statementSelectQuerySb.append("AND accstmt.account_number = '"+glAccountStatement.getStrAccountNumber()+"' ");
			//statementSelectQuerySb.append("ORDER BY accstmt.transaction_date DESC LIMIT "+rwcount+",OFFSET "+pagn+"");  //rwcount OFFSET pagn
			statementSelectQuerySb.append("ORDER BY accstmt.transaction_date DESC LIMIT "+pageno+" OFFSET "+rwcount+"");  //rwcount OFFSET pagn
			
			System.out.println("statementSelectQuerySb to String::"+statementSelectQuerySb.toString());
			

			List<GLAccountStatement> getAccountStatementObj = jdbcTemplate.query(statementSelectQuerySb.toString(), new BeanPropertyRowMapper<GLAccountStatement>(GLAccountStatement.class), new Object[] {});
			if (getAccountStatementObj.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
			}
			else {
				processResponse.setCode("S0000");
				processResponse.setgLAccountStatementList(getAccountStatementObj);
				processResponse.setTotalElementsSize(getAccountStatementObj.get(0).getStrTotalCount());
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
	
	//added by ankit for -dashboard-
		@Override
		public DashboardInternalDTO getCreditDebitGLAmountAndCountByDate(DashboardRequest dashboardRequest)
		{
			
			StringBuilder getCrdDbtDataNonLkdGl = new StringBuilder("SELECT ");
			getCrdDbtDataNonLkdGl.append("COUNT(gas.tran_mode) AS totalGLStatementCount, ");
			getCrdDbtDataNonLkdGl.append("COALESCE(SUM(CASE WHEN gas.tran_mode = 'CREDIT' THEN 1 ELSE 0 END),0) AS totalGLCreditTxnCount,");
			getCrdDbtDataNonLkdGl.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'CREDIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLCreditTxnAmount,");
			getCrdDbtDataNonLkdGl.append("COALESCE(SUM(CASE WHEN gas.tran_mode = 'DEBIT' THEN 1 ELSE 0 END),0) AS totalGLDebitTxnCount, ");
			getCrdDbtDataNonLkdGl.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'DEBIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLDebitTxnAmount ");
			getCrdDbtDataNonLkdGl.append("FROM gl_account_statement gas ");
			getCrdDbtDataNonLkdGl.append("LEFT JOIN account_type_master atm ON gas.account_number= atm.gl_account_no ");
			getCrdDbtDataNonLkdGl.append("WHERE atm.gl_account_no IS NULL ");
			getCrdDbtDataNonLkdGl.append("AND gas.tran_type NOT IN ('TIN','TOT') ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				getCrdDbtDataNonLkdGl.append("AND transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				getCrdDbtDataNonLkdGl.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}
			
			List<DashboardInternalDTO> getGLStatementData = jdbcTemplate.query(getCrdDbtDataNonLkdGl.toString(), new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), new Object[] {});

			if(getGLStatementData.isEmpty())
			{
				DashboardInternalDTO dashboardInternalDTO = new DashboardInternalDTO();
				return dashboardInternalDTO;
			}
			else
			{
				return getGLStatementData.get(0);
			}
			
		}
		
		@Override
		public DashboardInternalDTO getLinkedGLCreditDebitGLAmountAndCountByDate(DashboardRequest dashboardRequest)
		{
			
			StringBuilder getCrdDbtDataLinkedGL = new StringBuilder("SELECT ");
			getCrdDbtDataLinkedGL.append("COUNT(gas.tran_mode) AS totalLinkedGLStatementCount, ");
			getCrdDbtDataLinkedGL.append("COALESCE(SUM(CASE WHEN gas.tran_mode = 'CREDIT' THEN 1 ELSE 0 END),0) AS totalLinkedGLCreditTxnCount,");
			getCrdDbtDataLinkedGL.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'CREDIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalLinkedGLCreditTxnAmount,");
			getCrdDbtDataLinkedGL.append("COALESCE(SUM(CASE WHEN gas.tran_mode = 'DEBIT' THEN 1 ELSE 0 END),0) AS totalLinkedGLDebitTxnCount, ");
			getCrdDbtDataLinkedGL.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'DEBIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalLinkedGLDebitTxnAmount ");
			getCrdDbtDataLinkedGL.append("FROM gl_account_statement gas ");
			if(dashboardRequest.getFromDate() != null && !dashboardRequest.getFromDate().trim().isEmpty()
					&& dashboardRequest.getToDate() != null && !dashboardRequest.getToDate().trim().isEmpty())
			{
				getCrdDbtDataLinkedGL.append("WHERE transaction_date BETWEEN '" + dashboardRequest.getFromDate().trim() + " 00:00:00' ");
				getCrdDbtDataLinkedGL.append("AND '" + dashboardRequest.getToDate().trim() + " 23:59:59'");
			}

			
			List<DashboardInternalDTO> getGLStatementData = jdbcTemplate.query(getCrdDbtDataLinkedGL.toString(), new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), new Object[] {});

			if(getGLStatementData.isEmpty())
			{
				DashboardInternalDTO dashboardInternalDTO = new DashboardInternalDTO();
				return dashboardInternalDTO;
			}
			else
			{
				return getGLStatementData.get(0);
			}
			
		}
		//added by ankit for -dashboard-	
		
		@Override
		public DashboardInternalDTO getCreditDebitGLAmountAndCountByDateV3(DashboardRequest dashboardRequest)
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
			
			StringBuilder getCrdDbtDataNonLkdGl = new StringBuilder("SELECT ");
			getCrdDbtDataNonLkdGl.append("COUNT(gas.tran_mode) AS totalGLStatementCount, ");
			getCrdDbtDataNonLkdGl.append("COALESCE(SUM(CASE WHEN gas.tran_mode = 'CREDIT' THEN 1 ELSE 0 END),0) AS totalGLCreditTxnCount,");
			getCrdDbtDataNonLkdGl.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'CREDIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLCreditTxnAmount,");
			getCrdDbtDataNonLkdGl.append("COALESCE(SUM(CASE WHEN gas.tran_mode = 'DEBIT' THEN 1 ELSE 0 END),0) AS totalGLDebitTxnCount, ");
			getCrdDbtDataNonLkdGl.append("CAST(COALESCE(SUM(COALESCE(CASE WHEN gas.tran_mode = 'DEBIT' THEN gas.amount ELSE 0 END, 0)), 0) AS DECIMAL(20, 2)) AS totalGLDebitTxnAmount ");
			getCrdDbtDataNonLkdGl.append("FROM gl_account_statement gas ");
			getCrdDbtDataNonLkdGl.append("LEFT JOIN gl_account_type_master gatm ON gas.account_number = gatm.account_number ");
			getCrdDbtDataNonLkdGl.append("WHERE gatm.third_party_allow = 'Y' ");
			getCrdDbtDataNonLkdGl.append("AND gas.tran_id IN ("+getSuccessTxn+") ");
//			getCrdDbtDataNonLkdGl.append("AND gas.tran_type NOT IN ('TIN','TOT') ");
			
			List<DashboardInternalDTO> getGLStatementData = jdbcTemplate.query(getCrdDbtDataNonLkdGl.toString(), new BeanPropertyRowMapper<DashboardInternalDTO>(DashboardInternalDTO.class), new Object[] {});

			if(getGLStatementData.isEmpty())
			{
				DashboardInternalDTO dashboardInternalDTO = new DashboardInternalDTO();
				return dashboardInternalDTO;
			}
			else
			{
				return getGLStatementData.get(0);
			}
		}


		@Override
		public ProcessWebResponse getGlAccountStatementSearchList(String keyword, String fromDate, String toDate,String pageno, int rwcount) {
			ProcessWebResponse processResponse = new ProcessWebResponse();
			try 
			{
				   StringBuilder sqlQuery = new StringBuilder();
				    sqlQuery.append("SELECT ");
			        sqlQuery.append("(SELECT COUNT(*) FROM gl_account_statement AS gas ");
			        sqlQuery.append("WHERE gas.tran_id LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.tran_type LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.amount LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.tran_mode LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.Ref LIKE '%").append(keyword).append("%' AND gas.transaction_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			        sqlQuery.append("DATE(gas.transaction_date) AS strTxnDate, ");
			        sqlQuery.append("TIME(gas.transaction_date) AS strTxnTime,");
			        sqlQuery.append("gas.tran_id AS strTxnId,");
			        sqlQuery.append("gas.tran_type AS strTranType,");
			        sqlQuery.append("gas.amount AS strAmount,");
			        sqlQuery.append("gas.tran_mode AS strTranMode,");
			        sqlQuery.append("gas.Ref AS strRef ");
			        sqlQuery.append("FROM gl_account_statement AS gas ");
			        sqlQuery.append("WHERE gas.tran_id LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.tran_type LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.amount LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.tran_mode LIKE '%").append(keyword).append("%' ");
			        sqlQuery.append("OR gas.Ref LIKE '%").append(keyword).append("%' AND gas.transaction_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
				    sqlQuery.append("order by gas.tran_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
				
				System.out.println("Check Query Dispaly::"+sqlQuery);
				List<GLAccountStatement> glAccountSearchList = this.jdbcTemplate.query(sqlQuery.toString(),
				new BeanPropertyRowMapper<GLAccountStatement>(GLAccountStatement.class),new Object[] {});
			    if (glAccountSearchList.isEmpty())
				 {
						processResponse.setMessage("Data Not Found");
						processResponse.setStatus("Failed");
						processResponse.setCode("E0000");
				 }
				 else
				 {
						processResponse.setCode("S0000");
					    processResponse.setGlAccountSearchList(glAccountSearchList);
						processResponse.setTotalElementsSize(glAccountSearchList.get(0).getStrTotalCount());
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
