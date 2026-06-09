package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.TransactionBatchIdMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.util.ProcessWebResponse;

@Repository
public class TransactionBatchIdMasterDaoImpl extends AbstractGenericDao<TransactionBatchIdMaster> implements TransactionBatchIdMasterDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public ProcessWebResponse getViewTransactionBatchIdPagination(TransactionBatchIdMaster transactionBatchIdMaster,
			String pageno, int rwcount ) 
	   {
		ProcessWebResponse processResponse = new ProcessWebResponse();
	       try 
	       {
				
				StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM transaction_batch_id_master) AS strTotalCount, tbim.tran_type AS tranType, ");
				queryBuilder.append("tbim.current_batch_id AS currentBatchId ,tbim.updated_date AS updateDate  from transaction_batch_id_master AS tbim ");
				queryBuilder.append("order by tbim.tran_type desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
				
				List<TransactionBatchIdMaster> viewTxnBatchIdMaster = this.jdbcTemplate.query(queryBuilder.toString(),
				          (RowMapper<TransactionBatchIdMaster>) new BeanPropertyRowMapper<TransactionBatchIdMaster>(TransactionBatchIdMaster.class), 
									new Object[] {});
				 
				 if (viewTxnBatchIdMaster.isEmpty()) {
						processResponse.setMessage("Data Not Found");
						processResponse.setStatus("Failed");
						processResponse.setCode("E0000");
					}
					else {
						processResponse.setCode("S0000");
						processResponse.setViewTxnBatchIdMaster(viewTxnBatchIdMaster);
						processResponse.setTotalElementsSize(viewTxnBatchIdMaster.get(0).getStrTotalCount());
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
	public ProcessWebResponse getTransactionBatchMasterStatementSearch(String keyword, String fromDate, String toDate,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM transaction_batch_id_master atm WHERE ");
			sqlQuery.append("atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.current_batch_id LIKE '%").append(keyword).append("%' AND atm.updated_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			
			sqlQuery.append("atm.tran_type AS tranType ,atm.current_batch_id AS currentBatchId , atm.updated_date AS updateDate ");
			
			sqlQuery.append("FROM transaction_batch_id_master atm WHERE ");
			sqlQuery.append("atm.tran_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.current_batch_id LIKE '%").append(keyword).append("%' AND atm.updated_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by atm.current_batch_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
		    
			System.out.println(sqlQuery.toString());
		    List<TransactionBatchIdMaster> txnBatxhIdSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<TransactionBatchIdMaster>(TransactionBatchIdMaster.class),
			new Object[] {});
		       if (txnBatxhIdSearchlist.isEmpty())
			   {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			   }
			   else
			   {
						processResponse.setCode("S0000");
						processResponse.setTxnBatxhIdSearchlist(txnBatxhIdSearchlist);
						processResponse.setTotalElementsSize(txnBatxhIdSearchlist.get(0).getStrTotalCount());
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
