package ams.cms.dao.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.BatchTransactionMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.BatchTransactionMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class BatchTransactionMasterDaoImpl extends AbstractGenericDao<BatchTransactionMaster> implements BatchTransactionMasterDao
{

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public ProcessWebResponse getViewBatchTransactionPagination(BatchTransactionMaster batchTransactionMaster,
			String pageno,int rwcount)
	 {
	   ProcessWebResponse processResponse = new ProcessWebResponse();
       try 
       {
			
			StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM batch_transaction_master) AS strTotalCount, ");
			queryBuilder.append("(select SUM(btm.txn_amount) from batch_transaction_master AS btm) AS strTotalSum,btm.txn_batch_id AS txnBatchId,btm.txn_id AS txnId,btm.txn_type AS txnType, ");
			queryBuilder.append("btm.txn_date AS txnDate,btm.txn_amount AS txnAmount, btm.is_txn_batch_setted AS isTxnBatchSettled, ");
			queryBuilder.append("btm.txn_batch_settled_txn_id AS txnBatchSettledTxnId,btm.processor_id AS processorId, ");
			queryBuilder.append("btm.processor_batch_id AS processorBatchId,btm.is_processor_batch_settled AS isProcessorBatchSettled,");
			queryBuilder.append("btm.processor_batch_settled_txn_id AS processorBatchSettledTxnId  FROM batch_transaction_master AS btm ");
			queryBuilder.append("order by btm.txn_date desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			//changed txn_batch to btm.txn_date in order by
			List<BatchTransactionMaster> viewTxnMaster = this.jdbcTemplate.query(queryBuilder.toString(),
			          (RowMapper<BatchTransactionMaster>) new BeanPropertyRowMapper<BatchTransactionMaster>(BatchTransactionMaster.class), 
								new Object[] {});
			 
			 if (viewTxnMaster.isEmpty()) {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
				}
				else {
					processResponse.setCode("S0000");
					processResponse.setViewTxnMaster(viewTxnMaster);
					processResponse.setTotalElementsSize(viewTxnMaster.get(0).getStrTotalCount());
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
	public ProcessWebResponse getTransactionBatchSummaryStatementSearch(String keyword, String fromDate, String toDate,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT ");
	        sqlQuery.append("(SELECT COUNT(*) FROM batch_transaction_master AS btm ");
	        sqlQuery.append("WHERE btm.txn_batch_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_type LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_amount LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.is_txn_batch_setted LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_batch_settled_txn_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.processor_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.processor_batch_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.is_processor_batch_settled LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.processor_batch_settled_txn_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' AND btm.txn_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
	        sqlQuery.append("btm.txn_batch_id AS txnBatchId,");
	        sqlQuery.append("btm.txn_id AS txnId,");
	        sqlQuery.append("btm.txn_type AS txnType,");
	        sqlQuery.append("btm.txn_date AS txnDate,");
	        sqlQuery.append("btm.txn_amount AS txnAmount,");
	        sqlQuery.append("btm.is_txn_batch_setted AS isTxnBatchSettled,");
	        sqlQuery.append("btm.txn_batch_settled_txn_id AS txnBatchSettledTxnId,");
	        sqlQuery.append("btm.processor_id AS processorId,");
	        sqlQuery.append("btm.processor_batch_id AS processorBatchId,");
	        sqlQuery.append("btm.is_processor_batch_settled AS isProcessorBatchSettled,");
	        sqlQuery.append("btm.processor_batch_settled_txn_id AS processorBatchSettledTxnId ");
	        sqlQuery.append("FROM batch_transaction_master AS btm ");
	        sqlQuery.append("WHERE btm.txn_batch_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_type LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_amount LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.is_txn_batch_setted LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.txn_batch_settled_txn_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.processor_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.processor_batch_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.is_processor_batch_settled LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' ");
	        sqlQuery.append("OR btm.processor_batch_settled_txn_id LIKE '%");
	        sqlQuery.append(keyword);
	        sqlQuery.append("%' AND btm.txn_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ");
			sqlQuery.append("order by btm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<BatchTransactionMaster> batchTxnMasterSearch = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<BatchTransactionMaster>(BatchTransactionMaster.class),
			new Object[] {});
		    if (batchTxnMasterSearch.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
				    processResponse.setBatchTxnMasterSearch(batchTxnMasterSearch);
					processResponse.setTotalElementsSize(batchTxnMasterSearch.get(0).getStrTotalCount());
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

