package ams.cms.api.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.AccountsInfoMasterDao;
import ams.cms.api.model.AccountsInfoMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.TransactionTypeModel;
import ams.cms.model.TxnReqRespLogMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class AccountsInfoMasterDaoImpl extends AbstractGenericDao<AccountsInfoMaster> implements AccountsInfoMasterDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountsInfoMasterDaoImpl.class);
	
	@Autowired
	private	JdbcTemplate jdbcTemplate;

	@Override
	public AccountsInfoMaster getAccountsInfoMasterInstanceBasedOnAccountNumber(AccountsInfoMaster accountsInfoMaster) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT aim.account_number AS accountNumber,	aim.closing_balance AS closingBalance, ");
			queryBuilder.append("aim.first_credit_amount AS firstCreditAmount, aim.first_debit_amount AS firstDebitAmount, ");
			queryBuilder.append("aim.total_credit_txn_amounts AS totalCreditTxnAmounts, aim.total_debit_txn_amounts AS totalDebitTxnAmounts, ");
			queryBuilder.append("aim.total_credit_txn_counts AS totalCreditTxnCounts, aim.total_debit_txn_counts AS totalDebitTxnCounts ");
			queryBuilder.append("FROM accounts_info_master AS aim ");
			queryBuilder.append("WHERE aim.account_number = '"+accountsInfoMaster.getAccountNumber().trim()+"'");
			
			amsLogger.writeInfoLog("Inside getAccountsInfoMasterInstanceBasedOnAccountNumber Query---->>>"+queryBuilder.toString());
			
			List<AccountsInfoMaster> getAccountsinfoList = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<AccountsInfoMaster>(AccountsInfoMaster.class), new Object[] {});
			
			if(getAccountsinfoList != null && getAccountsinfoList.size() > 0)
			{
				  return getAccountsinfoList.get(0);
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateAccountsInfoMaster(AccountsInfoMaster accountsInfoMaster) 
	{
		int count = 0;
		try 
		{
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE accounts_info_master SET ");
			
			if (accountsInfoMaster.getTranType() != null && accountsInfoMaster.getTranType().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tran_type = ").append("?");
				objectList.add(accountsInfoMaster.getTranType().trim());
			}
			
			if (accountsInfoMaster.getClosingBalance() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("closing_balance = ").append("?");
				objectList.add(accountsInfoMaster.getClosingBalance());
			}
			if (accountsInfoMaster.getFirstCreditDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("first_credit_date = ").append("?");
				objectList.add(accountsInfoMaster.getFirstCreditDate());
			}
			if (accountsInfoMaster.getFirstCreditAmount() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("first_credit_amount = ").append("?");
				objectList.add(accountsInfoMaster.getFirstCreditAmount());
			}
			if (accountsInfoMaster.getFirstCreditTranType() != null && accountsInfoMaster.getFirstCreditTranType().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("first_credit_tran_type = ").append("?");
				objectList.add(accountsInfoMaster.getFirstCreditTranType().trim());
			}
			if (accountsInfoMaster.getLastCreditDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("last_credit_date = ").append("?");
				objectList.add(accountsInfoMaster.getLastCreditDate());
			}
			if (accountsInfoMaster.getLastCreditAmount() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("last_credit_amount = ").append("?");
				objectList.add(accountsInfoMaster.getLastCreditAmount());
			}
			if (accountsInfoMaster.getFirstDebitDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("first_debit_date = ").append("?");
				objectList.add(accountsInfoMaster.getFirstDebitDate());
			}			
			if (accountsInfoMaster.getFirstDebitAmount() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("first_debit_amount = ").append("?");
				objectList.add(accountsInfoMaster.getFirstDebitAmount());
			}
			if (accountsInfoMaster.getFirstDebitTranType() != null && accountsInfoMaster.getFirstDebitTranType().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("first_debit_tran_type = ").append("?");
				objectList.add(accountsInfoMaster.getFirstDebitTranType().trim());
			}
			if (accountsInfoMaster.getLastDebitDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("last_debit_date = ").append("?");
				objectList.add(accountsInfoMaster.getLastDebitDate());
			}
			if (accountsInfoMaster.getLastDebitAmount() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("last_debit_amount = ").append("?");
				objectList.add(accountsInfoMaster.getLastDebitAmount());
			}
			if (accountsInfoMaster.getTotalCreditTxnCounts() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_credit_txn_counts = ").append("?");
				objectList.add(accountsInfoMaster.getTotalCreditTxnCounts());
			}
			if (accountsInfoMaster.getTotalCreditTxnAmounts() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_credit_txn_amounts = ").append("?");
				objectList.add(accountsInfoMaster.getTotalCreditTxnAmounts());
			}
			if (accountsInfoMaster.getTotalDebitTxnCounts() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_debit_txn_counts = ").append("?");
				objectList.add(accountsInfoMaster.getTotalDebitTxnCounts());
			}
			if (accountsInfoMaster.getTotalDebitTxnAmounts() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_debit_txn_amounts = ").append("?");
				objectList.add(accountsInfoMaster.getTotalDebitTxnAmounts());
			}
			// Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024 -Start.
			if (accountsInfoMaster.getTotalTxnBalance() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_txn_balance = ").append("?");
				objectList.add(accountsInfoMaster.getTotalTxnBalance());
			}
			if (accountsInfoMaster.getLastCreditTranType() != null && accountsInfoMaster.getLastCreditTranType().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("last_credit_tran_type = ").append("?");
				objectList.add(accountsInfoMaster.getLastCreditTranType().trim());
			}
			if (accountsInfoMaster.getLastDebitTranType() != null && accountsInfoMaster.getLastDebitTranType().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("last_debit_tran_type = ").append("?");
				objectList.add(accountsInfoMaster.getLastDebitTranType().trim());
			}
			// Added by Pramod S [To update last transaction detail and total txn amount] on 02-02-2024 -End.
			
			queryBuilder.append(" WHERE account_number = ").append("?");
			objectList.add(accountsInfoMaster.getAccountNumber());
			
			amsLogger.writeInfoLog("Inside updateAccountsInfoMaster Query::"+queryBuilder.toString());
			
			Object[] object = objectList.toArray();			
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}
	
	@Override
	public List<AccountsInfoMaster> getMerchantAccountsInfoForSettlementByAccountNumber(AccountsInfoMaster accountsInfoMaster) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT aim.total_settled_txn_counts AS totalSettledTxnCount, ");
			queryBuilder.append("aim.account_type AS accountType, aim.account_number AS accountNumber, ");
			queryBuilder.append("aim.total_settled_amount AS totalSettledAmount ");
			queryBuilder.append("FROM accounts_info_master aim ");
			queryBuilder.append("Where aim.account_number = '"+accountsInfoMaster.getAccountNumber()+"'");			
			
			amsLogger.writeInfoLog("Inside getAccoutInfoListbyAccountNumber Query---->>>"+queryBuilder.toString());
			
			List<AccountsInfoMaster> getAccountInfo = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<AccountsInfoMaster>(AccountsInfoMaster.class), new Object[] {});
			if(getAccountInfo != null && getAccountInfo.size() > 0)
			{
				  return getAccountInfo;
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateSettledDataByAccountNumber(AccountsInfoMaster accountsInfoMaster) 
	{
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE accounts_info_master am ");
			updateQueryBuilder.append( "SET am.total_settled_txn_counts = '"+accountsInfoMaster.getTotalSettledTxnCount()+"' ");
			updateQueryBuilder.append( ",am.total_settled_amount = '"+accountsInfoMaster.getTotalSettledAmount()+"' ");
			updateQueryBuilder.append("WHERE am.account_number = '"+accountsInfoMaster.getAccountNumber()+"'");
			
			amsLogger.writeInfoLog("In updateHoldAmount Query::"+updateQueryBuilder.toString());
			int update = this.jdbcTemplate.update(updateQueryBuilder.toString(), new Object[] {});
			amsLogger.writeInfoLog("result of update::"+update);
			return update;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	// Added by Pramod S [To update total collected balance for merchant txns] on 02-02-2024 -START.
	@Override
	public int updateCollectedBalanceByAccountNumber(AccountsInfoMaster accountsInfoMaster) 
	{
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE accounts_info_master am ");
			updateQueryBuilder.append( "SET am.total_collected_balance = '"+accountsInfoMaster.getTotalCollectedBalance()+"' ");
			updateQueryBuilder.append("WHERE am.account_number = '"+accountsInfoMaster.getAccountNumber()+"'");
			
			amsLogger.writeInfoLog("In update collected balance Query::"+updateQueryBuilder.toString());
			int update = this.jdbcTemplate.update(updateQueryBuilder.toString(), new Object[] {});
			amsLogger.writeInfoLog("update result =>"+update);
			return update;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured in updateCollectedBalanceByAccountNumber ::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	// Added by Pramod S [To update total collected balance for merchant txns] on 02-02-2024 -END.

	@Override
	public ProcessWebResponse getAccountsInfoData(AccountsInfoMaster accountsInfoMaster, String pageNo, int offSet) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder statementQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) FROM accounts_info_master aim ");
			
			if( !(accountsInfoMaster.getAccountNumber().trim().equals("ALL")) && accountsInfoMaster.getAccountNumber() != null  && accountsInfoMaster.getAccountNumber().trim().length() > 0)
			{
				statementQuerySb.append("WHERE ");
				statementQuerySb.append("account_number = '").append(accountsInfoMaster.getAccountNumber().trim()).append("' ");
			}
			else if( !(accountsInfoMaster.getIsGlAccount().trim().equals("ALL")) && accountsInfoMaster.getIsGlAccount() != null && accountsInfoMaster.getIsGlAccount().trim().length() > 0)
			{
				statementQuerySb.append("WHERE ");
				statementQuerySb.append("is_gl_account = '" ).append(accountsInfoMaster.getIsGlAccount().trim()).append("' ");
				
				if( !(accountsInfoMaster.getAccountType().trim().equals("ALL")) && accountsInfoMaster.getAccountType() != null && accountsInfoMaster.getAccountType().trim().length() > 0)
				{
					statementQuerySb.append(" AND account_type = '").append(accountsInfoMaster.getAccountType().trim()).append("' ");
				}
			}
			else if( !(accountsInfoMaster.getAccountType().trim().equals("ALL")) && accountsInfoMaster.getAccountType() != null && accountsInfoMaster.getAccountType().trim().length() > 0)
			{
				statementQuerySb.append("WHERE ");
				statementQuerySb.append(" account_type = '").append(accountsInfoMaster.getAccountType().trim()).append("' ");
			}
			
			statementQuerySb.append(") AS strTotalCount , ");
						
			statementQuerySb.append("aim.account_type , aim.account_number , aim.cust_id , ");
			statementQuerySb.append("aim.account_opened_date , aim.closing_balance , aim.total_txn_balance , ");
			statementQuerySb.append("aim.total_collected_balance , aim.tran_type , aim.first_credit_tran_type ,");
			statementQuerySb.append("aim.first_credit_date , aim.first_debit_date , aim.first_credit_amount ,");
			statementQuerySb.append("aim.first_debit_amount , aim.first_debit_tran_type , aim.last_debit_tran_type ,");
			statementQuerySb.append("aim.last_credit_tran_type , aim.last_credit_date , aim.last_debit_date ,");
			statementQuerySb.append("aim.last_credit_amount ,aim.last_debit_amount ,aim.total_credit_txn_amounts ,");
			statementQuerySb.append("aim.total_debit_txn_amounts , aim.total_credit_txn_counts , aim.total_debit_txn_counts , ");
			statementQuerySb.append("aim.total_settled_txn_count as totalSettledTxnCount , aim.total_settled_amount as totalSettledAmount , aim.account_status as accountStatus , ");
			statementQuerySb.append("aim.total_hold_balance as totalHoldBalance , aim.dormant_status as dormantStatus , aim.dormant_date as dormantDate ");
			
			statementQuerySb.append(" FROM accounts_info_master aim ");
			
			if( !(accountsInfoMaster.getAccountNumber().trim().equals("ALL")) && accountsInfoMaster.getAccountNumber() != null  && accountsInfoMaster.getAccountNumber().trim().length() > 0)
			{
				statementQuerySb.append("WHERE ");
				statementQuerySb.append("account_number = '").append(accountsInfoMaster.getAccountNumber().trim()).append("' ");
			}
			else if( !(accountsInfoMaster.getIsGlAccount().trim().equals("ALL")) && accountsInfoMaster.getIsGlAccount() != null && accountsInfoMaster.getIsGlAccount().trim().length() > 0)
			{
				statementQuerySb.append("WHERE ");
				statementQuerySb.append("is_gl_account = '" ).append(accountsInfoMaster.getIsGlAccount().trim()).append("' ");
				
				if( !(accountsInfoMaster.getAccountType().trim().equals("ALL")) && accountsInfoMaster.getAccountType() != null && accountsInfoMaster.getAccountType().trim().length() > 0)
				{
					statementQuerySb.append(" AND account_type = '").append(accountsInfoMaster.getAccountType().trim()).append("' ");
				}
			}
			else if( !(accountsInfoMaster.getAccountType().trim().equals("ALL")) && accountsInfoMaster.getAccountType() != null && accountsInfoMaster.getAccountType().trim().length() > 0)
			{
				statementQuerySb.append("WHERE ");
				statementQuerySb.append(" account_type = '").append(accountsInfoMaster.getAccountType().trim()).append("' ");
			}
			
			statementQuerySb.append("ORDER BY aim.account_opened_date DESC LIMIT "+pageNo+" OFFSET "+offSet+" ");
			
			List<AccountsInfoMaster> accountsInfoMastersList = jdbcTemplate.query(statementQuerySb.toString(),
					new BeanPropertyRowMapper<AccountsInfoMaster>(AccountsInfoMaster.class), new Object[] {});
			
			if (accountsInfoMastersList.isEmpty())
			{
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
			}
			else 
			{
				processResponse.setCode("S0000");
				processResponse.setAccountInfoMasterList(accountsInfoMastersList);
				processResponse.setTotalElementsSize(accountsInfoMastersList.get(0).getStrTotalCount());
				
				return processResponse;
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("TxnReqRespLogMasterDaoImpl.getTxnReqResLogs()"+e);
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}

	@Override
	public AccountsInfoMaster getAccountsInfoDataByAccNumber(AccountsInfoMaster accountsInfoMaster) throws Exception 
	{
		
		AccountsInfoMaster accInfoMaster = null;
	    try 
		{
			if(accountsInfoMaster != null && accountsInfoMaster.getAccountNumber() != null )
			{
				String AccNumber = accountsInfoMaster.getAccountNumber().trim();
				
				StringBuilder statementQuerySb = new StringBuilder("Select ");
				
				statementQuerySb.append("aim.account_type , aim.account_number , aim.cust_id , ");
				statementQuerySb.append("aim.account_opened_date , aim.closing_balance , aim.total_txn_balance , ");
				statementQuerySb.append("aim.total_collected_balance , aim.tran_type , aim.first_credit_tran_type ,");
				statementQuerySb.append("aim.first_credit_date , aim.first_debit_date , aim.first_credit_amount ,");
				statementQuerySb.append("aim.first_debit_amount , aim.first_debit_tran_type , aim.last_debit_tran_type ,");
				statementQuerySb.append("aim.last_credit_tran_type , aim.last_credit_date , aim.last_debit_date ,");
				statementQuerySb.append("aim.last_credit_amount ,aim.last_debit_amount ,aim.total_credit_txn_amounts ,");
				statementQuerySb.append("aim.total_debit_txn_amounts , aim.total_credit_txn_counts , aim.total_debit_txn_counts , ");
				statementQuerySb.append("aim.total_settled_txn_count as totalSettledTxnCount , aim.total_settled_amount as totalSettledAmount , aim.account_status as accountStatus , ");
				statementQuerySb.append("aim.dormant_status as dormantStatus , aim.dormant_date as dormantDate , aim.total_hold_balance AS totalHoldBalance ");
				statementQuerySb.append(",( CASE WHEN aim.is_gl_account = 'N' THEN ( SELECT CONCAT ( ");
				statementQuerySb.append("am.first_name ,' ' ,am.last_name ) accName FROM account_master am WHERE account_number = '").append(AccNumber).append("' ) ");
				statementQuerySb.append("WHEN aim.is_gl_account = 'Y' THEN ( SELECT gam.account_description AS accName FROM gl_account_type_master gam ");
				statementQuerySb.append("WHERE account_number = '").append(AccNumber).append("' ) ELSE '' END ) AS accountName ");
				
				statementQuerySb.append("FROM accounts_info_master aim where account_number = '").append(AccNumber).append("' ");				
				
				List<AccountsInfoMaster> accountsInfobyAccNumber  = jdbcTemplate.query(statementQuerySb.toString(), new BeanPropertyRowMapper<AccountsInfoMaster>(AccountsInfoMaster.class), new Object[] {});
				if(accountsInfobyAccNumber != null)
				{
				    accInfoMaster = accountsInfobyAccNumber.get(0);
				}
				
			}
			
		}
		catch(Exception ex)
		{
			
		}
		return accInfoMaster;
	}
	
	@Override
	public ProcessWebResponse getAccountInfoStatementSearch(String keyword, String fromDate, String toDate,String pageno, String rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM accounts_info_master atm WHERE ");
			sqlQuery.append("atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_gl_account LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_debit_tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_credit_txn_counts LIKE CONCAT('%', LOWER('").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.total_debit_txn_counts LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_settled_txn_count LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.closing_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_credit_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_credit_amount LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.first_debit_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_debit_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_credit_txn_amounts LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_debit_txn_amounts LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_settled_amount LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.total_collected_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_debit_tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_credit_tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_hold_balance LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.account_status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.dormant_status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_credit_tran_type LIKE '%").append(keyword).append("%' AND atm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append("atm.cust_id AS custId ,atm.account_type AS accountType, ");
			sqlQuery.append("atm.account_number AS accountNumber,atm.is_gl_account AS isGlAccount, ");
			sqlQuery.append("atm.tran_type AS tranType,atm.first_credit_tran_type AS firstCreditTranType, ");
			sqlQuery.append("atm.first_debit_tran_type AS firstDebitTranType,atm.total_credit_txn_counts AS totalCreditTxnCounts, ");
			sqlQuery.append("atm.total_debit_txn_counts AS totalDebitTxnCounts,atm.total_settled_txn_count AS totalSettledTxnCount, ");
			sqlQuery.append("atm.closing_balance AS closingBalance,atm.first_credit_amount AS firstCreditAmount, ");
			sqlQuery.append("atm.last_credit_amount AS lastCreditAmount,atm.first_debit_amount AS firstDebitAmount, ");
			sqlQuery.append("atm.last_debit_amount AS lastDebitAmount,atm.total_credit_txn_amounts AS totalCreditTxnAmounts, ");
			sqlQuery.append("atm.total_debit_txn_amounts AS totalDebitTxnAmounts,atm.total_settled_amount AS totalSettledAmount, ");
			sqlQuery.append("atm.total_collected_balance AS totalCollectedBalance,atm.total_txn_balance AS totalTxnBalance, ");
			sqlQuery.append("atm.last_debit_tran_type AS lastDebitTranType,atm.last_credit_tran_type AS lastCreditTranType, ");
			sqlQuery.append("atm.total_hold_balance AS totalHoldBalance,atm.account_opened_date AS accountOpenedDate, ");
			sqlQuery.append("atm.first_credit_date AS firstCreditDate,atm.last_credit_date AS lastCreditDate, ");
			sqlQuery.append("atm.first_debit_date AS firstDebitDate,atm.last_debit_date AS lastDebitDate, ");
			sqlQuery.append("atm.account_status AS accountStatus,atm.dormant_status AS dormantStatus, ");
			sqlQuery.append("atm.dormant_date AS dormantDate,atm.created_date AS createdDate, ");
			sqlQuery.append("atm.updated_date AS updatedDate,atm.dormant_status AS dormantStatus ");
			sqlQuery.append("FROM accounts_info_master atm WHERE ");
			sqlQuery.append("atm.cust_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_type LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_gl_account LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_debit_tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_credit_txn_counts LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.total_debit_txn_counts LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_settled_txn_count LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.closing_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_credit_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_credit_amount LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.first_debit_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_debit_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_credit_txn_amounts LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_debit_txn_amounts LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_settled_amount LIKE CONCAT('%', LOWER('").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.total_collected_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_debit_tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.last_credit_tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_hold_balance LIKE CONCAT('%', LOWER('%").append(keyword).append("'), '%') ");
			sqlQuery.append("OR atm.account_status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_balance LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.first_credit_tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.dormant_status LIKE '%").append(keyword).append("%' AND atm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			
			sqlQuery.append("order by atm.account_opened_date desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		    System.out.println(sqlQuery.toString());
		    List<AccountsInfoMaster> accountInfoSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<AccountsInfoMaster>(AccountsInfoMaster.class),
			new Object[] {});
		    if (accountInfoSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setAccountInfoMaster(accountInfoSearchlist);
					processResponse.setTotalElementsSize(accountInfoSearchlist.get(0).getStrTotalCount());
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
