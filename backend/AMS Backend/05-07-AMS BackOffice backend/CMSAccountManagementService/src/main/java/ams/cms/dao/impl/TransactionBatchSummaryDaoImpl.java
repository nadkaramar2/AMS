package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.TransactionBatchSummaryDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class TransactionBatchSummaryDaoImpl extends AbstractGenericDao<TransactionBatchSummaryMaster> implements TransactionBatchSummaryDao
{

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public ProcessWebResponse getViewBatchTxnBatchSummaryPagination(
			TransactionBatchSummaryMaster transactionBatchSummaryMaster, String pageno, int rwcount) 
	{
		  ProcessWebResponse processResponse = new ProcessWebResponse();
	       try 
	       {
				
				StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM transaction_batch_summary_master) AS strTotalCount,tbsm.txn_batch_id AS txnBatchId,tbsm.txn_type AS txnType,tbsm.batch_date AS batchDate, ");
				queryBuilder.append("tbsm.total_txn_count AS totalTxnCount,tbsm.total_txn_amount AS totalTxnAmount, ");
				queryBuilder.append("tbsm.is_txn_batch_settled AS isTxnBatchSettled,tbsm.txn_batch_settled_txn_id AS txnBatchSettledTxnId, ");
				queryBuilder.append("tbsm.created_date AS createdDate FROM transaction_batch_summary_master AS tbsm ");
				queryBuilder.append("order by  tbsm.txn_batch_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");

				List<TransactionBatchSummaryMaster> viewTxnBatchSummaryMaster = this.jdbcTemplate.query(queryBuilder.toString(),
				(RowMapper<TransactionBatchSummaryMaster>) new BeanPropertyRowMapper<TransactionBatchSummaryMaster>(TransactionBatchSummaryMaster.class), 
				new Object[] {});
				 
				 if (viewTxnBatchSummaryMaster.isEmpty()) {
						processResponse.setMessage("Data Not Found");
						processResponse.setStatus("Failed");
						processResponse.setCode("E0000");
					}
					else {
						processResponse.setCode("S0000");
						processResponse.setViewTxnBatchSummaryMaster(viewTxnBatchSummaryMaster);
						processResponse.setTotalElementsSize(viewTxnBatchSummaryMaster.get(0).getStrTotalCount());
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
	public ProcessWebResponse getbatchTxnMasterSearchList(String keyword, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder query = new StringBuilder();
			query.append("SELECT (SELECT COUNT(*) FROM transaction_batch_summary_master tbsm ");
			query.append("WHERE tbsm.txn_batch_id LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.txn_type LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.total_txn_count LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.total_txn_amount LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.is_txn_batch_settled LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.txn_batch_settled_txn_id LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			query.append("tbsm.txn_batch_id AS txnBatchId, tbsm.txn_type AS txnType, tbsm.batch_date AS batchDate, ");
			query.append("tbsm.total_txn_count AS totalTxnCount, tbsm.total_txn_amount AS totalTxnAmount, ");
			query.append("tbsm.is_txn_batch_settled AS isTxnBatchSettled, tbsm.txn_batch_settled_txn_id AS txnBatchSettledTxnId, ");
			query.append("tbsm.created_date AS createdDate ");
			query.append("FROM transaction_batch_summary_master AS tbsm ");
			query.append("WHERE tbsm.txn_batch_id LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.txn_type LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.total_txn_count LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.total_txn_amount LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.is_txn_batch_settled LIKE '%").append(keyword).append("%' ");
			query.append("OR tbsm.txn_batch_settled_txn_id LIKE '%").append(keyword).append("%' ");
			query.append("order by tbsm.txn_batch_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(query.toString());
		    List<TransactionBatchSummaryMaster> txnBatchSummarySearchlist = this.jdbcTemplate.query(query.toString(),
		    new BeanPropertyRowMapper<TransactionBatchSummaryMaster>(TransactionBatchSummaryMaster.class),
			new Object[] {});
		    if (txnBatchSummarySearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setTxnBatchSummarySearchlist(txnBatchSummarySearchlist);
					processResponse.setTotalElementsSize(txnBatchSummarySearchlist.get(0).getStrTotalCount());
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
