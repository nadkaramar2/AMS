package ams.cms.dao.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ProcessorBatchIdMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ProcessorBatchIdMaster;
import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class ProcessorBatchIdMasterDaoImpl extends AbstractGenericDao<ProcessorBatchIdMaster> implements ProcessorBatchIdMasterDao
{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public ProcessWebResponse getViewProcessorBatchIdPagination(ProcessorBatchIdMaster processorBatchIdMaster,
			String pageno, int rwcount )
	  {
		ProcessWebResponse processResponse = new ProcessWebResponse();
	       try 
	       {
				
				StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM processor_batch_id_master) AS strTotalCount, pbim.processor_id AS processorId, ");
				queryBuilder.append("pbim.current_batch_id AS currentBatchId ,pbim.created_date AS createdDate  from processor_batch_id_master AS pbim ");
				queryBuilder.append("order by pbim.processor_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");

				List<ProcessorBatchIdMaster> viewProcessorBatchIdMaster = this.jdbcTemplate.query(queryBuilder.toString(),
				          (RowMapper<ProcessorBatchIdMaster>) new BeanPropertyRowMapper<ProcessorBatchIdMaster>(ProcessorBatchIdMaster.class), 
									new Object[] {});
				 
				 if (viewProcessorBatchIdMaster.isEmpty()) {
						processResponse.setMessage("Data Not Found");
						processResponse.setStatus("Failed");
						processResponse.setCode("E0000");
					}
					else {
						processResponse.setCode("S0000");
						processResponse.setViewProcessorBatchIdMaster(viewProcessorBatchIdMaster);
						processResponse.setTotalElementsSize(viewProcessorBatchIdMaster.get(0).getStrTotalCount());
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
	public ProcessWebResponse getSearchProcessorBatchStatement(String keyword, String fromDate, String toDate,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM processor_batch_id_master pbim WHERE ");
			sqlQuery.append("pbim.processor_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR pbim.current_batch_id LIKE '%").append(keyword).append("%' AND pbim.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append("pbim.processor_id AS processorId,pbim.current_batch_id AS currentBatchId ,pbim.created_date AS createdDate  ");
			sqlQuery.append("FROM processor_batch_id_master pbim WHERE ");
			sqlQuery.append("pbim.processor_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR pbim.current_batch_id LIKE '%").append(keyword).append("%' AND pbim.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by pbim.processor_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		  
			System.out.println(sqlQuery.toString());
		   
		    List<TransactionBatchIdMaster> transactionBatchIdMaster = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<TransactionBatchIdMaster>(TransactionBatchIdMaster.class),
			new Object[] {});
		    if (transactionBatchIdMaster.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setTransactionBatchIdMaster(transactionBatchIdMaster);
					processResponse.setTotalElementsSize(transactionBatchIdMaster.get(0).getStrTotalCount());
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
