package ams.cms.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.config.TransactionPostingConfig;
import ams.cms.dao.TxnReqRespLogMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.TxnReqRespLogMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class TxnReqRespLogMasterDaoImpl extends AbstractGenericDao<TxnReqRespLogMaster> implements TxnReqRespLogMasterDao {

	private AMSLogger amsLogger = AMSLogger.getInstance(AccountStatementDaoImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public void addTransactionRequestLogData(TransactionPostingConfig transactionPostingConfig) {

	}

	@Override
	public void updateTransactionRequestLogData(TxnReqRespLogMaster txnReqRespLogMaster) {

		try {
			StringBuilder updateQuerySb = new StringBuilder("UPDATE transaction_request_response_log SET ");
			updateQuerySb.append("res_txn_date = ? , txn_response = ?  ");
			updateQuerySb.append("WHERE txn_id = ?");
			int count = this.jdbcTemplate.update(updateQuerySb.toString(), new Object[] {

					txnReqRespLogMaster.getResTxnDate(), txnReqRespLogMaster.getTxnResponse(),
					txnReqRespLogMaster.getTxnId()

			});

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public TxnReqRespLogMaster getReqRespLogMasterByTxnId(TransactionPostingConfig transactionPostingConfig) {
		try {

			StringBuilder queryBuilder = new StringBuilder("SELECT trrl.participant_id AS participantId, ");
			queryBuilder.append("trrl.txn_id AS txnId,trrl.txn_request AS txnRequest, ");
			queryBuilder.append("trrl.txn_response AS txnResponse,trrl.req_txn_date AS reqTxnDate,");
			queryBuilder.append("trrl.res_txn_date AS resTxnDate ");
			queryBuilder.append("FROM transaction_request_response_log AS trrl ");
			queryBuilder.append("WHERE trrl.txn_id = ?  ");

			List<TxnReqRespLogMaster> accCreationList = jdbcTemplate.query(queryBuilder.toString(),
					new BeanPropertyRowMapper<TxnReqRespLogMaster>(TxnReqRespLogMaster.class),
					new Object[] { transactionPostingConfig.getTxnId() });
			return accCreationList.get(0);
		} catch (Exception e) {
			// amsLogger.writeExceptionLog("Exception
			// occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public List<TxnReqRespLogMaster> getTxnReqResLogs(TxnReqRespLogMaster txnReqRespLogMaster) 
	{
		try 
		{
			StringBuilder statementQuerySb = new StringBuilder("SELECT trrl.montra_txn_id,trrl.txn_id,trrl.req_txn_date AS reqTxnDate, ");
			statementQuerySb.append("trrl.txn_request,trrl.res_txn_date AS resTxnDate,trrl.txn_response ");
			statementQuerySb.append("FROM transaction_request_response_log trrl ");
			statementQuerySb.append("WHERE req_txn_date BETWEEN ");
			statementQuerySb.append("'").append(txnReqRespLogMaster.getFromDate()).append(" ").append(txnReqRespLogMaster.getFromTime());
			statementQuerySb.append("' AND '").append(txnReqRespLogMaster.getToDate()).append(" ").append(txnReqRespLogMaster.getToTime()).append("'");

			List<TxnReqRespLogMaster> txnReqResLogList = jdbcTemplate.query(statementQuerySb.toString(),
					new BeanPropertyRowMapper<TxnReqRespLogMaster>(TxnReqRespLogMaster.class), new Object[] {});
			return txnReqResLogList;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("TxnReqRespLogMasterDaoImpl.getTxnReqResLogs()"+e);
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public ProcessWebResponse getTxnReqResLogsPagination(TxnReqRespLogMaster txnReqRespLogMaster, String pageNo,
			int offset) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder statementQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) FROM transaction_request_response_log trrl ");
			statementQuerySb.append("WHERE req_txn_date BETWEEN ");
			statementQuerySb.append("'").append(txnReqRespLogMaster.getFromDate()).append(" ").append(txnReqRespLogMaster.getFromTime());
			statementQuerySb.append("' AND '").append(txnReqRespLogMaster.getToDate()).append(" ").append(txnReqRespLogMaster.getToTime()).append("'");
			statementQuerySb.append(") AS strTotalCount,");
			statementQuerySb.append("trrl.montra_txn_id,trrl.txn_id,trrl.req_txn_date AS reqTxnDate,");
			statementQuerySb.append("trrl.txn_request,trrl.res_txn_date AS resTxnDate,trrl.txn_response ");
			statementQuerySb.append("FROM transaction_request_response_log trrl ");
			statementQuerySb.append("WHERE req_txn_date BETWEEN ");
			statementQuerySb.append(" ' ").append(txnReqRespLogMaster.getFromDate()).append(" ").append(txnReqRespLogMaster.getFromTime());
			statementQuerySb.append(" ' AND ' ").append(txnReqRespLogMaster.getToDate()).append(" ").append(txnReqRespLogMaster.getToTime()).append("'");
			statementQuerySb.append("ORDER BY trrl.req_txn_date DESC LIMIT "+pageNo+" OFFSET "+offset+"");
			
			List<TxnReqRespLogMaster> txnReqResLogList = jdbcTemplate.query(statementQuerySb.toString(),
			new BeanPropertyRowMapper<TxnReqRespLogMaster>(TxnReqRespLogMaster.class), new Object[] {});
			if (txnReqResLogList.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
			}
			else {
				processResponse.setCode("S0000");
				processResponse.setGetTxnReqResLogsList(txnReqResLogList);
				processResponse.setTotalElementsSize(txnReqResLogList.get(0).getStrTotalCount());
				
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
	public ProcessWebResponse getTxnReqResLogsSearch(String keyword, String fromDate, String toDate, String pageno,int offset) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM transaction_request_response_log atm WHERE ");
			sqlQuery.append("atm.montra_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_request LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_response LIKE '%").append(keyword).append("%' AND atm.req_txn_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			
			sqlQuery.append(" atm.id AS id , atm.participant_id AS participantId , atm.montra_txn_id AS montra_txn_id ,atm.txn_id AS txnId,");
			sqlQuery.append("atm.txn_request AS txnRequest, atm.txn_response AS txnResponse,atm.req_txn_date AS reqTxnDate");
		
			sqlQuery.append("FROM transaction_request_response_log atm WHERE ");
			sqlQuery.append("atm.montra_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_request LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_response LIKE '%").append(keyword).append("%' AND atm.req_txn_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
				
			sqlQuery.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+offset+" ");
		    System.out.println(sqlQuery.toString());
		    List<TxnReqRespLogMaster> txnReqResponseLogSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<TxnReqRespLogMaster>(TxnReqRespLogMaster.class),
			new Object[] {});
		    if (txnReqResponseLogSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setGetTxnReqResLogsList(txnReqResponseLogSearchlist);
					processResponse.setTotalElementsSize(txnReqResponseLogSearchlist.get(0).getStrTotalCount());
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