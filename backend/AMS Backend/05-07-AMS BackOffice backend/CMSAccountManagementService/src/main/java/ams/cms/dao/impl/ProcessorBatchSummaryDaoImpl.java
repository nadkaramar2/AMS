package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ProcessorBatchSummaryDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ProcessorBatchSummaryMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class ProcessorBatchSummaryDaoImpl extends AbstractGenericDao<ProcessorBatchSummaryMaster> implements ProcessorBatchSummaryDao
{

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<ProcessorBatchSummaryMaster> findAllBatchSummaryData()
	{
		String sql = "Select processor_batch_id AS processorBatchId, processor_id AS processorId, txn_type AS txnType, "
				+ "batch_date AS batchDate, total_txn_count AS totalTxnCount, total_txn_amount AS totalTxnAmount, "
				+ "total_fees_amount AS totalFeesAmount, total_settled_amount AS totalSettledAmount, is_processor_batch_settled AS isProcessorBatchSettled,"
				+ "processor_batch_settled_txn_id, created_date AS createdDate FROM processor_batch_summary_master";
		
		List<ProcessorBatchSummaryMaster> processorBatchSummaryList = jdbcTemplate.query(sql, 
				new BeanPropertyRowMapper<ProcessorBatchSummaryMaster>(ProcessorBatchSummaryMaster.class),
				new Object[] {}
				);
		
		return processorBatchSummaryList;
	}
	
	@Override
	public List<ProcessorBatchSummaryMaster> findAllByProcessorBatchId(ProcessorBatchSummaryMaster processorBatchSummaryMaster)
	{
		String sql = "Select processor_batch_id AS processorBatchId, processor_id AS processorId, txn_type AS txnType"
				+ "batch_date AS batchDate, total_txn_count AS totalTxnCount, totalTxnAmount AS totalTxnAmount"
				+ "total_fees_amount AS totalFeesAmount, total_settled_amount AS totalSettledAmount, is_processor_batch_settled AS isProcessorBatchSettled,"
				+ "processor_batch_settled_txn_id, created_date AS createdDate FROM processor_batch_summary_master"
				+ "WHERE batch_id = ?";
		
		List<ProcessorBatchSummaryMaster> processorBatchSummaryList = jdbcTemplate.query(sql, 
				new BeanPropertyRowMapper<ProcessorBatchSummaryMaster>(ProcessorBatchSummaryMaster.class),
				new Object[] {processorBatchSummaryMaster.getProcessorBatchId()}
				);
		
		return processorBatchSummaryList;
	}

	@Override
	public ProcessWebResponse getViewProcessorBatchSummaryPagination(
			ProcessorBatchSummaryMaster processorBatchSummaryMaster, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
	       try 
	       {
				
				StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM processor_batch_summary_master) AS strTotalCount, ");
				queryBuilder.append("pbsm.processor_batch_id AS processorBatchId,pbsm.processor_id AS processorId, ");
				queryBuilder.append("pbsm.txn_type AS txnType, pbsm.batch_date AS batchDate,pbsm.total_txn_count AS totalTxnCount, ");
				queryBuilder.append("pbsm.total_txn_amount AS totalTxnAmount ,pbsm.total_fees_amount AS totalFeesAmount, ");
				queryBuilder.append("pbsm.total_settled_amount AS totalSettledAmount,pbsm.is_processor_batch_settled AS isProcessorBatchSettled, ");
				queryBuilder.append("pbsm.processor_batch_settled_txn_id AS processorBatchSettledTxnId,pbsm.created_date AS createdDate ");
				queryBuilder.append("FROM processor_batch_summary_master AS pbsm order by pbsm.processor_batch_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");

				List<ProcessorBatchSummaryMaster> viewPrcessorBatchSummaryMaster = this.jdbcTemplate.query(queryBuilder.toString(),
				          (RowMapper<ProcessorBatchSummaryMaster>) new BeanPropertyRowMapper<ProcessorBatchSummaryMaster>(ProcessorBatchSummaryMaster.class), 
									new Object[] {});
				 
				 if (viewPrcessorBatchSummaryMaster.isEmpty()) 
				    {
						processResponse.setMessage("Data Not Found");
						processResponse.setStatus("Failed");
						processResponse.setCode("E0000");
					}
					else {
						processResponse.setCode("S0000");
						processResponse.setViewPrcessorBatchSummaryMaster(viewPrcessorBatchSummaryMaster);
						processResponse.setTotalElementsSize(viewPrcessorBatchSummaryMaster.get(0).getStrTotalCount());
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
	public ProcessWebResponse getBatchProcessorSummaryStatement(String keyword, String fromDate, String toDate,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM processor_batch_summary_master atm WHERE ");
			sqlQuery.append("atm.processor_batch_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_count LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_processor_batch_settled LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_batch_settled_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_fees_amount LIKE '%").append(keyword).append("%' AND atm.batch_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			
			sqlQuery.append("atm.id AS id , atm.processor_batch_id AS processorBatchId ,atm.processor_id AS processorId, ");
			sqlQuery.append("atm.txn_type AS txnType,atm.total_txn_count AS totalTxnCount, atm.processor_batch_settled_txn_id AS processorBatchSettledTxnId ,  ");
			sqlQuery.append("atm.total_txn_amount AS totalTxnAmount,atm.total_fees_amount AS totalFeesAmount ,  ");
			sqlQuery.append("atm.total_settled_amount AS totalSettledAmount,atm.is_processor_batch_settled AS isProcessorBatchSettled , ");
			sqlQuery.append("atm.total_fees_amount AS totalFeesAmount , atm.created_date AS  createdDate ,atm.batch_date AS  batchDate ");
			
			sqlQuery.append("FROM processor_batch_summary_master atm WHERE ");
			sqlQuery.append("atm.processor_batch_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_count LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_txn_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.is_processor_batch_settled LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.processor_batch_settled_txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.total_fees_amount LIKE '%").append(keyword).append("%' AND atm.batch_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			
			sqlQuery.append("order by atm.processor_batch_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		    System.out.println(sqlQuery.toString());
		    List<ProcessorBatchSummaryMaster> processorBatchSummaryMaster = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<ProcessorBatchSummaryMaster>(ProcessorBatchSummaryMaster.class),
			new Object[] {});
		    if (processorBatchSummaryMaster.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setProcessorBatchSummaryMaster(processorBatchSummaryMaster);
					processResponse.setTotalElementsSize(processorBatchSummaryMaster.get(0).getStrTotalCount());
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
