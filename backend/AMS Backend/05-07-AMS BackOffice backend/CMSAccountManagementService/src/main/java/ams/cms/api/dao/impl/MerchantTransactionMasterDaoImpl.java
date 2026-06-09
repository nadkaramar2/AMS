package ams.cms.api.dao.impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.MerchantTransactionMasterDao;
import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.response.CustomerByAccountResponse;
import ams.cms.api.utitlity.Utils;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;

@Repository
public class MerchantTransactionMasterDaoImpl extends AbstractGenericDao<MerchantTransactionMaster> implements MerchantTransactionMasterDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(MerchantTransactionMasterDaoImpl.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
     
	@Override
	public List<MerchantTransactionMaster> findAllByAccountNumber(MerchantTransactionMaster merchantTxnMaster)
	{
		try
		{
			StringBuilder statementQuerySb = new StringBuilder("SELECT mtm.account_number AS accountNumber, mtm.txn_id AS txnId,");
			statementQuerySb.append("mtm.pg_txn_id AS pgTxnId, mtm.mid As mid ,mtm.tran_date AS tranDate ,");
			statementQuerySb.append("mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAccount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append("mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append("am.cid AS cid ");
			statementQuerySb.append("FROM merchant_transaction_master mtm ");
			statementQuerySb.append("INNER JOIN account_master am ");
			statementQuerySb.append("ON mtm.account_number = am.account_number ");
			statementQuerySb.append("WHERE mtm.account_number = '"+merchantTxnMaster.getAccountNumber()+"'");

			amsLogger.writeInfoLog("In findAllByAccountNumber Query::"+statementQuerySb.toString());

			List<MerchantTransactionMaster> merchantTxnMasterResponseList = jdbcTemplate.query(statementQuerySb.toString(), new BeanPropertyRowMapper<>(MerchantTransactionMaster.class), new Object[] {});
			return merchantTxnMasterResponseList;

		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public List<MerchantTransactionMaster> findByPGTransactionId(MerchantTransactionMaster merchantTransactionMaster)
	{
		try
		{
			StringBuilder sql = new StringBuilder("SELECT id As Id,participant_id AS participantId, account_number AS accountNumber, txn_id AS txnId,");
			sql.append("pg_txn_id AS pgTxnId, montra_txn_id, Mid As mid , tran_date AS tranDate , transaction_amount AS transactionAmount,");
			sql.append("msc_amount As mscAccount, tran_type AS tranType, tran_mode AS tranMode , account_number AS accountNumber,");
			sql.append("tran_settlement_status AS tranSettlementStatus, tran_settlement_date AS tranSettlementDate, tran_settlement_date AS tranSettlementDate,");
			sql.append("entity_info AS entityInfo, entity_number AS entityNumber, response_code AS responseCode, auth_code AS authCode FROM merchant_transaction_master");
			sql.append(" WHERE pg_txn_id = '"+merchantTransactionMaster.getPgTxnId().trim()+"'");			

			amsLogger.writeInfoLog("In findByPGTransactionId Query::"+sql.toString());
			
			List<MerchantTransactionMaster> merchantTxnMasterResponseList = jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(MerchantTransactionMaster.class),  new Object[] {});
			return merchantTxnMasterResponseList;

		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public boolean isPGTransactionExists(String pgTransactionId)
	{
		try
		{
			String countSql = "SELECT count(*) FROM merchant_transaction_master where pg_txn_id = '"+pgTransactionId.trim()+"'";
			amsLogger.writeInfoLog("In isPGTransactionExists Query::"+countSql);
			
			Integer count = jdbcTemplate.queryForObject(countSql, Integer.class, new Object[] {});	
			if(count>0)
			{
				return true;
			}
			else 
			{
				return false;
			}
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return false;
	}

	@Override
	public List<CustomerByAccountResponse> getAllDataRelatedToTransaction(String strPGTransactionId)
	{
		List<CustomerByAccountResponse> customerAccountResponsesList = null;
		try 
		{
			StringBuilder statementQuery = new StringBuilder("SELECT am.cust_id as strCustId, am.account_number AS strAccountNumber,");
			statementQuery.append("mtm.account_number AS strToAccountNumber,");
			statementQuery.append("am.account_type AS strAccountType,am.ear_mark_amount AS strEarMarkAmount, ");  
			statementQuery.append("am.pre_cred_amount AS strPreCredAmount,am.closing_balance AS strClosingBalance,am.`status` AS strStatus, ");
			statementQuery.append("am.load_count AS strLoadCount,am.total_outstanding_balance AS strTotalOutstandingBal, ");
			statementQuery.append("am.total_available_grace_period AS strAvailableGracePeriod,am.available_credit_limit AS strAvailableCreditLimit, ");
			statementQuery.append("am.available_daily_limit AS strAvailableDailyLimit,am.available_monthly_limit AS strAvailableMonthlyLimit, ");
			statementQuery.append("am.available_yearly_limit AS strAvailableYearlyLimit,atym.account_type_category AS strAccountTypeCategory, ");
			statementQuery.append("atym.allow_load_cash AS strAllowLoadCash,atym.`status` AS strTStatus,atym.gl_account_type AS strGLAccountType, ");
			statementQuery.append("atym.gl_account_no AS strGLAccountNumber,atym.nuban_type AS strNubanType,atym.account_type_code AS strAccountTypeCode, ");
			statementQuery.append("cm.active_tier AS strActiveTier,tam.tier1_cummulative_balance AS tier1CummBalance,tam.tier2_cummulative_balance AS tier2CummBalance, ");
			statementQuery.append("tam.tier3_cummulative_balance AS tier3CummBalance,tam.available_tier1_daily_cum_limit AS strAvailableTier1DailyCumlimit, ");
			statementQuery.append("tam.available_tier2_daily_cum_limit AS strAvailableTier2DailyCumlimit,tam.available_tier3_daily_cum_limit AS strAvailableTier3DailyCumlimit, ");
			statementQuery.append("mtm.transaction_amount AS transferAmount, mtm.pg_txn_id AS pgTxnId,");
			statementQuery.append("glatm.account_type AS glAccountType, glatm.account_number AS glAccountNo, glatm.closing_balance AS glAccountBalance, glatm.account_description AS glAccountDescr ");

			statementQuery.append("FROM account_master AS am ");
			statementQuery.append("INNER JOIN customer_master AS cm ON am.cust_id = cm.cust_id ");
			statementQuery.append("INNER JOIN account_type_master AS atym ON atym.account_type = am.account_type ");
			statementQuery.append("INNER JOIN tier_account_master AS tam ON tam.account_no = am.account_number ");			
			statementQuery.append("INNER JOIN merchant_transaction_master AS mtm ON mtm.account_number = am.account_number ");			
			statementQuery.append("INNER JOIN gl_account_type_master AS glatm ON TRIM(glatm.account_number) = TRIM(atym.gl_account_no) ");

			statementQuery.append("WHERE mtm.pg_txn_id ='");			
			statementQuery.append(strPGTransactionId);			
			statementQuery.append("'");
			
			amsLogger.writeInfoLog("Inside getAllDataRelatedToTransaction Query::"+statementQuery.toString());

			customerAccountResponsesList = jdbcTemplate.query(statementQuery.toString(), new BeanPropertyRowMapper<CustomerByAccountResponse>(CustomerByAccountResponse.class), new Object[] { });			
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return customerAccountResponsesList;
	}

	@Override
	public int[] batchUpdateEntryOfMerchantTransactionsListData(List<MerchantTransactionMaster> updateMerchantTransactionMasterList)
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE merchant_transaction_master mtm SET mtm.tran_settlement_status = ?, ");
			updateQueryBuilder.append("mtm.tran_settlement_date = ?,");
			updateQueryBuilder.append("mtm.txn_id = ? ");
			updateQueryBuilder.append("WHERE mtm.pg_txn_id = ?");
			
			return this.jdbcTemplate.batchUpdate(updateQueryBuilder.toString(), new BatchPreparedStatementSetter() 
			{
				@Override
				public void setValues(PreparedStatement psmt, int i) throws SQLException 
				{
					psmt.setString(1, updateMerchantTransactionMasterList.get(i).getTranSettlementStatus());
					psmt.setDate(2, Utils.getCurrentSqlDate());
					psmt.setString(3, updateMerchantTransactionMasterList.get(i).getTxnId());
					psmt.setString(4, updateMerchantTransactionMasterList.get(i).getPgTxnId());
				}
				
				@Override
				public int getBatchSize() {
					return updateMerchantTransactionMasterList.size();
				}
			});
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}

	@Override
	public int updateMerchantTxnData(MerchantTransactionMaster merchantTxnMastger) 
	{
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE merchant_transaction_master mtm SET ");
			updateQueryBuilder.append("mtm.tran_settlement_status = '"+merchantTxnMastger.getTranSettlementStatus()+"',");
			updateQueryBuilder.append("mtm.tran_settlement_date = '"+Utils.getCurrentSqlDate()+"',");
			updateQueryBuilder.append("mtm.txn_id = '"+merchantTxnMastger.getTxnId()+"' ");
			updateQueryBuilder.append("WHERE mtm.pg_txn_id = '"+merchantTxnMastger.getPgTxnId()+"' ");
			
			amsLogger.writeInfoLog("In updateMerchantTxnData update Query=["+updateQueryBuilder.toString()+"]");
		
			int update = this.jdbcTemplate.update(updateQueryBuilder.toString(), new Object[] {});
					
			amsLogger.writeInfoLog("In updateMerchantTxnData update=["+update+"]");			
			return update;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return 0;
	}
	
	@Override
	public List<MerchantTransactionMaster> findAllCollectedTransactionsByAccountNumber(MerchantTransactionMaster merchantTxnMaster,String offset)
	{
		try
		{
			StringBuilder countQuery = new StringBuilder("SELECT COUNT(*) ");
			countQuery.append("FROM merchant_transaction_master ");
			if(merchantTxnMaster.getAccountNumber().trim().length() > 0)
			{
				countQuery.append("WHERE account_number = '"+merchantTxnMaster.getAccountNumber().trim()+"' ");
				countQuery.append("AND tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				countQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			else
			{
				countQuery.append("WHERE tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				countQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			
			StringBuilder sumQuery = new StringBuilder("SELECT SUM(transaction_amount) ");
			sumQuery.append("FROM merchant_transaction_master ");
			if(merchantTxnMaster.getAccountNumber().trim().length() > 0)
			{
				sumQuery.append("WHERE account_number = '"+merchantTxnMaster.getAccountNumber().trim()+"' ");
				sumQuery.append("AND tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				sumQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			else
			{
				sumQuery.append("WHERE tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				sumQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			
			StringBuilder statementQuerySb = new StringBuilder("SELECT ("+countQuery.toString()+") AS totalCount, ("+sumQuery.toString()+") AS totalCollectedAmount,");
			statementQuerySb.append("mtm.associate_account_number AS associateAccountNumber,mtm.account_number AS accountNumber,mtm.pg_txn_id AS pgTxnId, mtm.mid As mid ,mtm.tran_date AS tranDate ,");
			statementQuerySb.append("mtm.txn_id AS txnId, mtm.mid As mid, mtm.tran_date AS tranDate,");
			statementQuerySb.append("mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAmount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append("mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append("mtm.cid AS cid ");
			statementQuerySb.append("FROM merchant_transaction_master mtm ");
			if(merchantTxnMaster.getAccountNumber().trim().length() > 0)
			{
				statementQuerySb.append("WHERE mtm.account_number = '"+merchantTxnMaster.getAccountNumber().trim()+"' ");
				statementQuerySb.append("AND mtm.tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				statementQuerySb.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59' ");
			}
			else
			{
				statementQuerySb.append("WHERE mtm.tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				statementQuerySb.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59' ");
			}
			statementQuerySb.append("ORDER BY mtm.tran_date ");
			statementQuerySb.append("LIMIT "+merchantTxnMaster.getPageSize()+" ");
			statementQuerySb.append("OFFSET "+offset+"");
			
			amsLogger.writeInfoLog("In findAllCollectedByAccountNumber Query::"+statementQuerySb.toString());
			
			List<MerchantTransactionMaster> merchantsAllTxnList = jdbcTemplate.query(statementQuerySb.toString(), new BeanPropertyRowMapper<>(MerchantTransactionMaster.class), new Object[] {});
			if (merchantsAllTxnList != null && merchantsAllTxnList.size() > 0)
			{
				return merchantsAllTxnList;
			}			
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public List<MerchantTransactionMaster> findAllSettledTransactionsByAccountNumber(MerchantTransactionMaster merchantTxnMaster,String offset)
	{
		List<MerchantTransactionMaster> merchantsAllTxnList = new ArrayList<MerchantTransactionMaster>();
		try
		{
			
			StringBuilder countQuery = new StringBuilder("SELECT COUNT(*) ");
			countQuery.append("FROM merchant_transaction_master ");
			if(merchantTxnMaster.getAccountNumber().trim().length() > 0)
			{
				countQuery.append("WHERE account_number = '"+merchantTxnMaster.getAccountNumber().trim()+"' ");
				countQuery.append("AND tran_settlement_status = '"+"settled"+"' ");
				countQuery.append("AND tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				countQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			else
			{
				countQuery.append("WHERE tran_settlement_status = '"+"settled"+"' ");
				countQuery.append("AND tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				countQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			
			StringBuilder sumQuery = new StringBuilder("SELECT SUM(transaction_amount)");
			sumQuery.append("FROM merchant_transaction_master ");
			if(merchantTxnMaster.getAccountNumber().trim().length() > 0)
			{
				sumQuery.append("WHERE account_number = '"+merchantTxnMaster.getAccountNumber().trim()+"' ");
				sumQuery.append("AND tran_settlement_status = '"+"settled"+"' ");
				sumQuery.append("AND tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				sumQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			{
				sumQuery.append("WHERE tran_settlement_status = '"+"settled"+"' ");
				sumQuery.append("AND tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				sumQuery.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59'");
			}
			
			StringBuilder statementQuerySb = new StringBuilder("SELECT ("+countQuery.toString()+") AS totalCount, ("+sumQuery.toString()+") AS totalCollectedAmount,");
			statementQuerySb.append("mtm.associate_account_number AS associateAccountNumber,mtm.account_number AS accountNumber,mtm.pg_txn_id AS pgTxnId, mtm.mid As mid ,mtm.tran_date AS tranDate ,");
			statementQuerySb.append("mtm.txn_id AS txnId, mtm.mid As mid, mtm.tran_date AS tranDate, ");
			statementQuerySb.append("mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAmount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append("mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append("mtm.cid AS cid ");
			statementQuerySb.append("FROM merchant_transaction_master mtm ");
			if(merchantTxnMaster.getAccountNumber().trim().length() > 0)
			{
				statementQuerySb.append("WHERE mtm.account_number = '"+merchantTxnMaster.getAccountNumber().trim()+"' ");
				statementQuerySb.append("AND mtm.tran_settlement_status = '"+"settled"+"' ");
				statementQuerySb.append("AND mtm.tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				statementQuerySb.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59' ");
			}
			else
			{
				statementQuerySb.append("WHERE mtm.tran_settlement_status = '"+"settled"+"' ");
				statementQuerySb.append("AND mtm.tran_date BETWEEN '"+merchantTxnMaster.getFromDate().trim()+" 00:00:00' " );
				statementQuerySb.append("AND '"+merchantTxnMaster.getToDate().trim()+" 23:59:59' ");
			}
			statementQuerySb.append("ORDER BY mtm.tran_date ");
			statementQuerySb.append("LIMIT "+merchantTxnMaster.getPageSize()+" ");
			statementQuerySb.append("OFFSET "+offset+"");
			
			amsLogger.writeInfoLog("In findAllSettledByAccountNumber Query::"+statementQuerySb.toString());
			
			 merchantsAllTxnList = jdbcTemplate.query(statementQuerySb.toString(), new BeanPropertyRowMapper<>(MerchantTransactionMaster.class), new Object[] {});
			
			if (merchantsAllTxnList!=null && merchantsAllTxnList.size() > 0)
			{
				return merchantsAllTxnList;
			}
		}
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return merchantsAllTxnList;
	}

	@Override
	public int updateMerchantTxnMode(MerchantTransactionMaster merchantTxnMastger) 
	{
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE merchant_transaction_master mtm SET ");
			updateQueryBuilder.append("mtm.tran_mode = '"+merchantTxnMastger.getTranMode().trim()+"',");
			updateQueryBuilder.append("WHERE mtm.pg_txn_id = '"+merchantTxnMastger.getPgTxnId()+"' ");
			
			amsLogger.writeInfoLog("In updateMerchantTxnMode update Query=["+updateQueryBuilder.toString()+"]");
		
			int update = this.jdbcTemplate.update(updateQueryBuilder.toString(), new Object[] {});
					
			amsLogger.writeInfoLog("In updateMerchantTxnData update=["+update+"]");			
			return update;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return 0;
	}

	// added by ankit [start]
	@Override
	public List<MerchantTransactionMaster> findAllCollectedTransactionsByTillAccountNumber(
			MerchantTransactionMaster merchantTxnMaster, String offset) {
		try {
			StringBuilder countQuery = new StringBuilder("SELECT COUNT(*) ");
			countQuery.append("FROM merchant_transaction_master ");
			countQuery.append(
					"WHERE associate_account_number = '" + merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
			countQuery.append("AND tran_mode = '" + merchantTxnMaster.getTranMode().trim() + "' ");
			countQuery.append("AND tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
			countQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");

			StringBuilder sumQuery = new StringBuilder("SELECT SUM(transaction_amount) ");
			sumQuery.append("FROM merchant_transaction_master ");
			sumQuery.append(
					"WHERE associate_account_number = '" + merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
			sumQuery.append("AND tran_mode = '" + merchantTxnMaster.getTranMode().trim() + "' ");
			sumQuery.append("AND tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
			sumQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");

			StringBuilder statementQuerySb = new StringBuilder("SELECT (" + countQuery.toString() + ") AS totalCount, ("
					+ sumQuery.toString() + ") AS totalCollectedAmount,");
			statementQuerySb.append("mtm.pg_txn_id AS pgTxnId, mtm.mid As mid ,mtm.tran_date AS tranDate ,");
			statementQuerySb.append("mtm.txn_id AS txnId, mtm.mid As mid, mtm.tran_date AS tranDate,");
			statementQuerySb.append("mtm.tap_and_pay_txn_id AS tapAndPayTxnId, ");
			statementQuerySb.append("mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAmount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append(
					"mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append("mtm.cid AS cid ");
			statementQuerySb.append("FROM merchant_transaction_master mtm ");
			statementQuerySb.append("WHERE mtm.associate_account_number = '"
					+ merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
			statementQuerySb.append("AND mtm.tran_mode = '" + merchantTxnMaster.getTranMode().trim() + "' ");
			statementQuerySb
					.append("AND mtm.tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
			statementQuerySb.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59' ");
			statementQuerySb.append("ORDER BY mtm.tran_date ");
			statementQuerySb.append("LIMIT " + merchantTxnMaster.getPageSize() + " ");
			statementQuerySb.append("OFFSET " + offset + "");

			amsLogger.writeInfoLog("In findAllCollectedByAccountNumber Query::" + statementQuerySb.toString());

			List<MerchantTransactionMaster> merchantsAllTxnList = jdbcTemplate.query(statementQuerySb.toString(),
					new BeanPropertyRowMapper<>(MerchantTransactionMaster.class), new Object[] {});
			if (merchantsAllTxnList != null && merchantsAllTxnList.size() > 0) {
				return merchantsAllTxnList;
			}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<MerchantTransactionMaster> findAllTransactionsByTillAccountNumber(
			MerchantTransactionMaster merchantTxnMaster, String offset) {
		try {
			
			StringBuilder countQuery = new StringBuilder("SELECT COUNT(*) ");
			countQuery.append("FROM merchant_transaction_master ");
			
			if(merchantTxnMaster.getAssociateAccountNumber() != null && merchantTxnMaster.getAssociateAccountNumber().trim().length() > 0)
			{
				countQuery.append(
						"WHERE associate_account_number = '" + merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
				countQuery.append("AND tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
				countQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");
			}
			else
			{

				countQuery.append("WHERE tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
				countQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");
				countQuery.append("AND associate_account_number IS NOT NULL ");
			}
			
			StringBuilder sumQuery = new StringBuilder("SELECT SUM(transaction_amount) ");
			sumQuery.append("FROM merchant_transaction_master ");
				
			if(merchantTxnMaster.getAssociateAccountNumber() != null  && merchantTxnMaster.getAssociateAccountNumber().trim().length() > 0)
			{
				sumQuery.append(
						"WHERE associate_account_number = '" + merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
				sumQuery.append("AND tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
				sumQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");
			}
			else
			{
				sumQuery.append("WHERE tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
				sumQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");
				sumQuery.append("AND associate_account_number IS NOT NULL ");
			}
			
			StringBuilder statementQuerySb = new StringBuilder("SELECT (" + countQuery.toString() + ") AS totalCount, ("
					+ sumQuery.toString() + ") AS totalAmount,");
			statementQuerySb.append("mtm.pg_txn_id AS pgTxnId, mtm.mid As mid ,mtm.tran_date AS tranDate ,");
			statementQuerySb.append("mtm.txn_id AS txnId, mtm.mid As mid, mtm.tran_date AS tranDate,");
			statementQuerySb.append("mtm.tap_and_pay_txn_id AS tapAndPayTxnId,");
			statementQuerySb.append(
					"mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAmount, mtm.msc_vat_amount AS mscVatAmount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append(
					"mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append(
					"mtm.tran_hold_amount AS tranHoldAmount, mtm.tran_hold_date AS tranHoldDate, mtm.tran_hold AS tranHold,"); // added
																																// code
			statementQuerySb.append(
					"mtm.tran_settled_amount AS tranSettledAmount, mtm.tran_settlement_date AS tranSettlementDate, mtm.tran_settled AS tranSettled,"); // added
																																						// code
			statementQuerySb.append(
					"mtm.convenience_fee_amount AS convenienceFeeAmount, mtm.convenience_fee_vat_amount AS convenienceFeeVatAmount,"); // added
																																		// cod
			statementQuerySb.append(
					"mtm.levy_fee_amount AS levyFeeAmount, mtm.associate_account_number AS associateAccountNumber,"); // added
																														// code
			statementQuerySb.append(
					"mtm.bank_ref_no AS bankRefNo, mtm.payment_process_source AS paymentProcessSource, mtm.processor_source AS processorSource,"); // added
																																					// cod
			statementQuerySb.append("mtm.auth_code AS authCode, "); // added cod
			statementQuerySb.append("mtm.cid AS cid ");
			
			if(merchantTxnMaster.getAssociateAccountNumber() != null  && merchantTxnMaster.getAssociateAccountNumber().trim().length() > 0)
			{
				statementQuerySb.append("FROM merchant_transaction_master mtm ");
				statementQuerySb.append("WHERE mtm.associate_account_number = '"
						+ merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
				statementQuerySb
						.append("AND mtm.tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
				statementQuerySb.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59' ");
				statementQuerySb.append("ORDER BY mtm.tran_date ");
				statementQuerySb.append("LIMIT " + merchantTxnMaster.getPageSize() + " ");
				statementQuerySb.append("OFFSET " + offset + "");
			}
			else
			{
				statementQuerySb.append("FROM merchant_transaction_master mtm ");
				statementQuerySb
						.append("WHERE mtm.tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
				statementQuerySb.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59' ");
				statementQuerySb.append("AND associate_account_number IS NOT NULL ");
				statementQuerySb.append("ORDER BY mtm.tran_date ");
				statementQuerySb.append("LIMIT " + merchantTxnMaster.getPageSize() + " ");
				statementQuerySb.append("OFFSET " + offset + "");
			}
			
			amsLogger.writeInfoLog("In findAllCollectedByAccountNumber Query::" + statementQuerySb.toString());

			List<MerchantTransactionMaster> merchantsAllTxnList = jdbcTemplate.query(statementQuerySb.toString(),
					new BeanPropertyRowMapper<>(MerchantTransactionMaster.class), new Object[] {});
			if (merchantsAllTxnList != null && merchantsAllTxnList.size() > 0) {
				return merchantsAllTxnList;
			}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public ProcessWebResponse getTillManagerTxnSearch(String keyword, String fromDate, String toDate, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM merchant_transaction_master atm WHERE ");
			sqlQuery.append("atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.pg_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tap_and_pay_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.montra_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settlement_status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.auth_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mode_of_transaction LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bank_ref_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.payment_process_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_vat_amount LIKE '%").append(keyword).append("%' AND atm.tran_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append("atm.cid AS cid ,atm.mid AS mid, ");
			sqlQuery.append(" atm.id AS id , atm.participant_id AS participantId , atm.cid AS cid , atm.mid AS mid  , atm.account_number AS accountNumber,atm.pg_txn_id AS pgTxnId, ");
			sqlQuery.append("atm.tap_and_pay_txn_id AS tapAndPayTxnId,atm.montra_txn_id AS montraTxnId , ");
			sqlQuery.append("atm.txn_id AS txnId ,atm.tran_date AS tranDate, ");
			sqlQuery.append("atm.transaction_amount AS transactionAmount,atm.msc_amount AS mscAmount, ");
			sqlQuery.append("atm.tran_type AS tranType,atm.tran_hold AS tranHold , atm.tran_hold_amount AS tranHoldAmount , atm.tran_hold_date AS tranHoldDate ,  ");
			sqlQuery.append("atm.tran_mode AS tranMode ,atm.tran_settled AS tranSettled, ");
			sqlQuery.append("atm.tran_settled_amount AS tranSettledAmount,atm.tran_settlement_status AS tranSettlementStatus, ");
			sqlQuery.append("atm.tran_settlement_date AS tranSettlementDate,atm.entity_info AS entityInfo , ");
			sqlQuery.append("atm.entity_number AS entityNumber ,atm.response_code AS responseCode, ");
			sqlQuery.append("atm.auth_code AS authCode,atm.mode_of_transaction AS modeOfTxn, ");
			sqlQuery.append("atm.bank_ref_no AS bankRefNo,atm.payment_process_source AS paymentProcessSource , ");
			sqlQuery.append("atm.processor_source AS processorSource,atm.msc_vat_amount AS mscVatAmount, ");
			sqlQuery.append("atm.convenience_fee_amount AS convenienceFeeAmount,atm.convenience_fee_vat_amount AS convenienceFeeVatAmount ");
			
			sqlQuery.append("FROM merchant_transaction_master atm WHERE ");
			sqlQuery.append("atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.pg_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tap_and_pay_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.montra_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settlement_status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.auth_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mode_of_transaction LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bank_ref_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.payment_process_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_vat_amount LIKE '%").append(keyword).append("%' AND atm.tran_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by tran_hold_date desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		    System.out.println(sqlQuery.toString());
		   
		    List<MerchantTransactionMaster> merchantTransactionMasterList = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<MerchantTransactionMaster>(MerchantTransactionMaster.class),
			new Object[] {});
		    if (merchantTransactionMasterList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setMerchantTransactionMasterList(merchantTransactionMasterList);
					processResponse.setTotalElementsSize(merchantTransactionMasterList.get(0).getStrTotalCount());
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
	public ProcessWebResponse getMerchantTxnSearch(String keyword, String fromDate, String toDate, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM merchant_transaction_master atm WHERE ");
			sqlQuery.append("atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.pg_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tap_and_pay_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.montra_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settlement_status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.auth_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mode_of_transaction LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bank_ref_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.payment_process_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_vat_amount LIKE '%").append(keyword).append("%' AND atm.tran_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append("atm.cid AS cid ,atm.mid AS mid, ");
			sqlQuery.append(" atm.id AS id , atm.participant_id AS participantId , atm.cid AS cid , atm.mid AS mid  , atm.account_number AS accountNumber,atm.pg_txn_id AS pgTxnId, ");
			sqlQuery.append("atm.tap_and_pay_txn_id AS tapAndPayTxnId,atm.montra_txn_id AS montraTxnId , ");
			sqlQuery.append("atm.txn_id AS txnId ,atm.tran_date AS tranDate, ");
			sqlQuery.append("atm.transaction_amount AS transactionAmount,atm.msc_amount AS mscAmount, ");
			sqlQuery.append("atm.tran_type AS tranType,atm.tran_hold AS tranHold , atm.tran_hold_amount AS tranHoldAmount , atm.tran_hold_date AS tranHoldDate ,  ");
			sqlQuery.append("atm.tran_mode AS tranMode ,atm.tran_settled AS tranSettled, ");
			sqlQuery.append("atm.tran_settled_amount AS tranSettledAmount,atm.tran_settlement_status AS tranSettlementStatus, ");
			sqlQuery.append("atm.tran_settlement_date AS tranSettlementDate,atm.entity_info AS entityInfo , ");
			sqlQuery.append("atm.entity_number AS entityNumber ,atm.response_code AS responseCode, ");
			sqlQuery.append("atm.auth_code AS authCode,atm.mode_of_transaction AS modeOfTxn, ");
			sqlQuery.append("atm.bank_ref_no AS bankRefNo,atm.payment_process_source AS paymentProcessSource , ");
			sqlQuery.append("atm.processor_source AS processorSource,atm.msc_vat_amount AS mscVatAmount, ");
			sqlQuery.append("atm.convenience_fee_amount AS convenienceFeeAmount,atm.convenience_fee_vat_amount AS convenienceFeeVatAmount ");
			
			sqlQuery.append("FROM merchant_transaction_master atm WHERE ");
			sqlQuery.append("atm.cid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mid LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.pg_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tap_and_pay_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.montra_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.transaction_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_hold_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_mode LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settled_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.tran_settlement_status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_info LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.entity_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.response_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.auth_code LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.mode_of_transaction LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.bank_ref_no LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.payment_process_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_source LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.msc_vat_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.convenience_fee_vat_amount LIKE '%").append(keyword).append("%' AND atm.tran_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by tran_hold_date desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		    System.out.println(sqlQuery.toString());
		   
		    List<MerchantTransactionMaster> viewMerchantSearch = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<MerchantTransactionMaster>(MerchantTransactionMaster.class),
			new Object[] {});
		    if (viewMerchantSearch.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setViewMerchantSearch(viewMerchantSearch);
					processResponse.setTotalElementsSize(viewMerchantSearch.get(0).getStrTotalCount());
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
	public ProcessWebResponse getMerchantTxnPaginationData(MerchantTransactionMaster merchantTransactionMaster,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM merchant_transaction_master atm WHERE ");
			sqlQuery.append(" atm.tran_date BETWEEN '"+merchantTransactionMaster.getFromDate().trim()+"' AND '"+merchantTransactionMaster.getToDate().trim()+"' ) AS strTotalCount, ");
			sqlQuery.append("atm.cid AS cid ,atm.mid AS mid, ");
			sqlQuery.append("atm.id AS id , atm.participant_id AS participantId , atm.cid AS cid , atm.mid AS mid  , atm.account_number AS accountNumber,atm.pg_txn_id AS pgTxnId, ");
			sqlQuery.append("atm.tap_and_pay_txn_id AS tapAndPayTxnId,atm.montra_txn_id AS montraTxnId , ");
			sqlQuery.append("atm.txn_id AS txnId ,atm.tran_date AS tranDate, ");
			sqlQuery.append("atm.transaction_amount AS transactionAmount,atm.msc_amount AS mscAmount, ");
			sqlQuery.append("atm.tran_type AS tranType,atm.tran_hold AS tranHold , atm.tran_hold_amount AS tranHoldAmount , atm.tran_hold_date AS tranHoldDate ,  ");
			sqlQuery.append("atm.tran_mode AS tranMode ,atm.tran_settled AS tranSettled, ");
			sqlQuery.append("atm.tran_settled_amount AS tranSettledAmount,atm.tran_settlement_status AS tranSettlementStatus, ");
			sqlQuery.append("atm.tran_settlement_date AS tranSettlementDate,atm.entity_info AS entityInfo , ");
			sqlQuery.append("atm.entity_number AS entityNumber ,atm.response_code AS responseCode, ");
			sqlQuery.append("atm.auth_code AS authCode,atm.mode_of_transaction AS modeOfTxn, ");
			sqlQuery.append("atm.bank_ref_no AS bankRefNo,atm.payment_process_source AS paymentProcessSource , ");
			sqlQuery.append("atm.processor_source AS processorSource,atm.msc_vat_amount AS mscVatAmount, ");
			sqlQuery.append("atm.convenience_fee_amount AS convenienceFeeAmount,atm.convenience_fee_vat_amount AS convenienceFeeVatAmount ");
			sqlQuery.append("FROM merchant_transaction_master atm ");
			sqlQuery.append("order by tran_hold_date desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		    System.out.println(sqlQuery.toString());
		   
		    List<MerchantTransactionMaster> viewMerchantSearch = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<MerchantTransactionMaster>(MerchantTransactionMaster.class),
			new Object[] {});
		    if (viewMerchantSearch.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setViewMerchantSearch(viewMerchantSearch);
					processResponse.setTotalElementsSize(viewMerchantSearch.get(0).getStrTotalCount());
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
	public ProcessWebResponse merchantTransactionSettledPaginationResponse(MerchantTransactionMaster merchantTransactionMaster, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder statementQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) from merchant_transaction_master as mtm) AS totalCount, ");
			statementQuerySb.append("mtm.associate_account_number AS associateAccountNumber,mtm.account_number AS accountNumber,mtm.pg_txn_id AS pgTxnId,");
			statementQuerySb.append("mtm.txn_id AS txnId, mtm.mid As mid, mtm.tran_date AS tranDate, ");
			statementQuerySb.append("mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAmount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append("mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append("mtm.cid AS cid ");
			statementQuerySb.append("FROM merchant_transaction_master as mtm ");
			statementQuerySb.append("order by mtm.txn_id LIMIT "+pageno+" OFFSET "+rwcount+" ");
 
			List<MerchantTransactionMaster> viewMerchantSearchPaigition = this.jdbcTemplate.query(statementQuerySb.toString(),
			new BeanPropertyRowMapper<MerchantTransactionMaster>(MerchantTransactionMaster.class),
			new Object[] {});
			if (viewMerchantSearchPaigition.isEmpty())
			{
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			}
			 else
			{
					processResponse.setCode("S0000");
					processResponse.setViewMerchantSearchPaigition(viewMerchantSearchPaigition);
					processResponse.setTotalElementsSize(viewMerchantSearchPaigition.get(0).getStrTotalCount());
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
	/*
	@Override
	public ProcessWebResponse merchantTransactionSettledPaginationResponse(MerchantTransactionMaster merchantTransactionMaster, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder statementQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) merchant_transaction_master as mtm) AS totalCount, ");
			statementQuerySb.append("mtm.associate_account_number AS associateAccountNumber,mtm.account_number AS accountNumber,mtm.pg_txn_id AS pgTxnId, mtm.mid As mid ,mtm.tran_date AS tranDate ,");
			statementQuerySb.append("mtm.txn_id AS txnId, mtm.mid As mid, mtm.tran_date AS tranDate, ");
			statementQuerySb.append("mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAmount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append("mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append("mtm.cid AS cid ");
			statementQuerySb.append("FROM merchant_transaction_master as mtm ");
			statementQuerySb.append("order by mtm.txn_id LIMIT "+pageno+" OFFSET "+rwcount+" ");

			List<MerchantTransactionMaster> viewMerchantSearchPaigition = this.jdbcTemplate.query(statementQuerySb.toString(),
			new BeanPropertyRowMapper<MerchantTransactionMaster>(MerchantTransactionMaster.class),
			new Object[] {});
			if (viewMerchantSearchPaigition.isEmpty())
			{
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			}
			 else
			{
					processResponse.setCode("S0000");
					processResponse.setViewMerchantSearchPaigition(viewMerchantSearchPaigition);
					processResponse.setTotalElementsSize(viewMerchantSearchPaigition.get(0).getStrTotalCount());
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
*/
	
	/*
	@Override
	public List<MerchantTransactionMaster> findAllTransactionsByTillAccountNumber(
			MerchantTransactionMaster merchantTxnMaster, String offset) {
		try {
			StringBuilder countQuery = new StringBuilder("SELECT COUNT(*) ");
			countQuery.append("FROM merchant_transaction_master ");
			countQuery.append(
					"WHERE associate_account_number = '" + merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
			countQuery.append("AND tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
			countQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");

			StringBuilder sumQuery = new StringBuilder("SELECT SUM(transaction_amount) ");
			sumQuery.append("FROM merchant_transaction_master ");
			sumQuery.append(
					"WHERE associate_account_number = '" + merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
			sumQuery.append("AND tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
			sumQuery.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59'");

			StringBuilder statementQuerySb = new StringBuilder("SELECT (" + countQuery.toString() + ") AS totalCount, ("
					+ sumQuery.toString() + ") AS totalAmount,");
			statementQuerySb.append("mtm.pg_txn_id AS pgTxnId, mtm.mid As mid ,mtm.tran_date AS tranDate ,");
			statementQuerySb.append("mtm.txn_id AS txnId, mtm.mid As mid, mtm.tran_date AS tranDate,");
			statementQuerySb.append("mtm.tap_and_pay_txn_id AS tapAndPayTxnId,");
			statementQuerySb.append(
					"mtm.transaction_amount AS transactionAmount, mtm.msc_amount As mscAmount, mtm.msc_vat_amount AS mscVatAmount,");
			statementQuerySb.append("mtm.tran_type AS tranType, mtm.tran_mode AS tranMode,");
			statementQuerySb.append(
					"mtm.tran_settlement_status AS tranSettlementStatus,mtm.tran_settlement_date AS tranSettlementDate,");
			statementQuerySb.append("mtm.entity_info AS entityInfo, mtm.entity_number AS entityNumber,");
			statementQuerySb.append("mtm.response_code AS responseCode, mtm.auth_code AS authCode,");
			statementQuerySb.append(
					"mtm.tran_hold_amount AS tranHoldAmount, mtm.tran_hold_date AS tranHoldDate, mtm.tran_hold AS tranHold,"); // added
																																// code
			statementQuerySb.append(
					"mtm.tran_settled_amount AS tranSettledAmount, mtm.tran_settlement_date AS tranSettlementDate, mtm.tran_settled AS tranSettled,"); // added
																																						// code
			statementQuerySb.append(
					"mtm.convenience_fee_amount AS convenienceFeeAmount, mtm.convenience_fee_vat_amount AS convenienceFeeVatAmount,"); // added
																																		// cod
			statementQuerySb.append(
					"mtm.levy_fee_amount AS levyFeeAmount, mtm.associate_account_number AS associateAccountNumber,"); // added
																														// code
			statementQuerySb.append(
					"mtm.bank_ref_no AS bankRefNo, mtm.payment_process_source AS paymentProcessSource, mtm.processor_source AS processorSource,"); // added
																																					// cod
			statementQuerySb.append("mtm.auth_code AS authCode, "); // added cod
			statementQuerySb.append("mtm.cid AS cid ");
			statementQuerySb.append("FROM merchant_transaction_master mtm ");
			statementQuerySb.append("WHERE mtm.associate_account_number = '"
					+ merchantTxnMaster.getAssociateAccountNumber().trim() + "' ");
			statementQuerySb
					.append("AND mtm.tran_date BETWEEN '" + merchantTxnMaster.getFromDate().trim() + " 00:00:00' ");
			statementQuerySb.append("AND '" + merchantTxnMaster.getToDate().trim() + " 23:59:59' ");
			statementQuerySb.append("ORDER BY mtm.tran_date ");
			statementQuerySb.append("LIMIT " + merchantTxnMaster.getPageSize() + " ");
			statementQuerySb.append("OFFSET " + offset + "");

			amsLogger.writeInfoLog("In findAllCollectedByAccountNumber Query::" + statementQuerySb.toString());

			List<MerchantTransactionMaster> merchantsAllTxnList = jdbcTemplate.query(statementQuerySb.toString(),
					new BeanPropertyRowMapper<>(MerchantTransactionMaster.class), new Object[] {});
			if (merchantsAllTxnList != null && merchantsAllTxnList.size() > 0) {
				return merchantsAllTxnList;
			}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return null;
	}
	*/
	// added by ankit [end]
