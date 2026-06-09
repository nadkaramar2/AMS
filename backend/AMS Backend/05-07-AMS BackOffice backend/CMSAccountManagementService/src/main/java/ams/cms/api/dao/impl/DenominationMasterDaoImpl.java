package ams.cms.api.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.DenominationMasterDao;
import ams.cms.api.model.DenominationMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.util.ProcessWebResponse;

@Repository
public class DenominationMasterDaoImpl extends AbstractGenericDao<DenominationMaster> implements DenominationMasterDao
{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	/*
	@Override
	public List<DenominationMaster> getTxnDenominationDetails(DenominationMaster denominationMaster)
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT atm.local_tran_date AS strDate, atm.local_tran_time AS strTime, atm.txn_id AS txnId, ");
			queryBuilder.append("atm.from_account_number AS fromAccount, atm.to_account_number AS toAccount, ");
			queryBuilder.append("atm.tran_type AS strTxnType, atm.transaction_amount AS strTxnAmount, dm.d_10 AS d10, dm.d_20 AS d20, ");
			queryBuilder.append("dm.d_50 AS d50, dm.d_100 AS d100, dm.d_200 AS d200, dm.d_500 AS d500, ");
			queryBuilder.append("dm.d_1000 AS d1000, dm.d_2000 AS d2000 FROM account_tran_master atm ");
			queryBuilder.append("INNER JOIN denomination_master dm ON atm.txn_id = dm.txn_id ");
			queryBuilder.append("WHERE atm.local_tran_date BETWEEN ? AND ? ORDER BY atm.local_tran_date ASC ");
			
			List<DenominationMaster> denominationMasterResp  = jdbcCMSTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<DenominationMaster>(DenominationMaster.class),
			     new Object[]  {
			    		 denominationMaster.getStrFromDate(),
			    		 denominationMaster.getStrToDate()
			    		 
			     });
			if (denominationMasterResp!=null && denominationMasterResp.size() > 0) 
			{
				return denominationMasterResp;
			}	
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	*/
	
	@Override
	public List<DenominationMaster> getTxnDenominationDetails(DenominationMaster denominationMaster)
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT DATE(atm.switch_txn_date) AS strDate, TIME(atm.switch_txn_date) AS strTime, ");
			queryBuilder.append("atm.txn_id AS txnId, atm.from_account_number AS fromAccount, atm.to_account_number AS toAccount, ");
			queryBuilder.append("atm.tran_type AS strTxnType, atm.transaction_amount AS strTxnAmount, ");
			queryBuilder.append("IFNULL(dm.d_10,'0') AS d10, IFNULL(dm.d_20,'0') AS d20, ");
			queryBuilder.append("IFNULL(dm.d_50,'0') AS d50, IFNULL(dm.d_100,'0') AS d100, ");
			queryBuilder.append("IFNULL(dm.d_200,'0') AS d200, IFNULL(dm.d_500,'0') AS d500, ");
			queryBuilder.append("IFNULL(dm.d_1000,'0') AS d1000, IFNULL(dm.d_2000,'0') AS d2000 ");
			queryBuilder.append("FROM account_tran_master atm ");
			queryBuilder.append("INNER JOIN denomination_master dm ON atm.txn_id = dm.txn_id ");
			queryBuilder.append("WHERE atm.switch_txn_date BETWEEN '"+denominationMaster.getStrFromDate()+" 00:00:00' AND '"+denominationMaster.getStrToDate()+" 23:59:59' ");
			queryBuilder.append("AND atm.tran_type = '"+denominationMaster.getStrTxnType()+"' ");
			
			if ("DPT".equalsIgnoreCase(denominationMaster.getStrTxnType())) 
			{
				if (denominationMaster.getFromAccount()!=null && denominationMaster.getFromAccount().trim().length() > 0) 
				{
					queryBuilder.append("AND atm.from_account_number = '"+denominationMaster.getFromAccount()+"' ");
				}
			}
			else 
			{
				if (denominationMaster.getToAccount()!=null && denominationMaster.getToAccount().trim().length() > 0)
				{
					queryBuilder.append("AND atm.to_account_number='"+denominationMaster.getToAccount()+"' ");
				}
			}
			
			queryBuilder.append("ORDER BY atm.switch_txn_date DESC ");
			
			List<DenominationMaster> denominationMasterResp  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<DenominationMaster>(DenominationMaster.class),
			new Object[]  {});
			
			if (denominationMasterResp!=null && denominationMasterResp.size() > 0) 
			{
				return denominationMasterResp;
			}	
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	@Override
	public List<DenominationMaster> getTxnDenominationDetailsbyAgent(DenominationMaster denominationMaster)
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT atm.local_tran_date AS strDate, atm.local_tran_time AS strTime, atm.txn_id AS txnId, ");
			queryBuilder.append("atm.from_account_number AS fromAccount, atm.to_account_number AS toAccount, ");
			queryBuilder.append("atm.tran_type AS strTxnType, atm.transaction_amount AS strTxnAmount, dm.d_10 AS d10, dm.d_20 AS d20, ");
			queryBuilder.append("dm.d_50 AS d50, dm.d_100 AS d100, dm.d_200 AS d200, dm.d_500 AS d500, ");
			queryBuilder.append("dm.d_1000 AS d1000, dm.d_2000 AS d2000 FROM account_tran_master atm ");
			queryBuilder.append("INNER JOIN denomination_master dm ON atm.txn_id = dm.txn_id");
			queryBuilder.append("WHERE atm.from_account_number = ? AND atm.local_tran_date BETWEEN ? AND ? ");
			
			List<DenominationMaster> denominationMasterResp  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<DenominationMaster>(DenominationMaster.class),
			     new Object[]  {
			    		 denominationMaster.getFromAccount(),
			    		 denominationMaster.getStrFromDate(),
			    		 denominationMaster.getStrToDate()
			    		 
			     });
			if (denominationMasterResp!=null && denominationMasterResp.size() > 0) 
			{
				return denominationMasterResp;
			}	
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public ProcessWebResponse getTxnDenominationPaginationData(DenominationMaster denominationMaster, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			 StringBuilder queryBuilder=new StringBuilder(" SELECT (SELECT COUNT(*) from denomination_master ) AS strTotalCount,");
		    queryBuilder.append("DATE(atm.switch_txn_date) AS strDate, TIME(atm.switch_txn_date) AS strTime, ");
			queryBuilder.append("atm.txn_id AS txnId, atm.from_account_number AS fromAccount, atm.to_account_number AS toAccount, ");
			queryBuilder.append("atm.tran_type AS strTxnType, atm.transaction_amount AS strTxnAmount, ");
			queryBuilder.append("IFNULL(dm.d_10,'0') AS d10, IFNULL(dm.d_20,'0') AS d20, ");
			queryBuilder.append("IFNULL(dm.d_50,'0') AS d50, IFNULL(dm.d_100,'0') AS d100, ");
			queryBuilder.append("IFNULL(dm.d_200,'0') AS d200, IFNULL(dm.d_500,'0') AS d500, ");
			queryBuilder.append("IFNULL(dm.d_1000,'0') AS d1000, IFNULL(dm.d_2000,'0') AS d2000 ");
			queryBuilder.append("FROM account_tran_master atm ");
			queryBuilder.append("INNER JOIN denomination_master dm ON atm.txn_id = dm.txn_id ");
			queryBuilder.append("WHERE atm.switch_txn_date BETWEEN '"+denominationMaster.getStrFromDate()+" 00:00:00' AND '"+denominationMaster.getStrToDate()+" 23:59:59' ");
			queryBuilder.append("AND atm.tran_type = '"+denominationMaster.getStrTxnType()+"' ");
			queryBuilder.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
			System.out.println(queryBuilder);
			if ("DPT".equalsIgnoreCase(denominationMaster.getStrTxnType())) 
			{
				if (denominationMaster.getFromAccount()!=null && denominationMaster.getFromAccount().trim().length() > 0) 
				{
					queryBuilder.append("AND atm.from_account_number = '"+denominationMaster.getFromAccount()+"' ");
				}
			}
			else 
			{
				if (denominationMaster.getToAccount()!=null && denominationMaster.getToAccount().trim().length() > 0)
				{
					queryBuilder.append("AND atm.to_account_number='"+denominationMaster.getToAccount()+"' ");
				}
			}
			
			queryBuilder.append("ORDER BY atm.switch_txn_date DESC LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
			List<DenominationMaster> denominationMasterRespPagination  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<DenominationMaster>(DenominationMaster.class),
			new Object[]  {});
			
			if (denominationMasterRespPagination.isEmpty()) {
				processResponse.setMessage("Data Not Found");
			}
			else {
				processResponse.setDenominationMasterResp(denominationMasterRespPagination);
				processResponse.setTotalElementsSize(denominationMasterRespPagination.get(0).getStrTotalCount());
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
	public ProcessWebResponse getCashDeptSearchList(String keyword, String fromDate, String toDate, String pageno,int rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM denomination_master dcm ");
			sqlQuery.append("INNER JOIN account_tran_master atm ON atm.txn_id = dcm.txn_id ");
			sqlQuery.append("WHERE dcm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.from_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.to_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.txn_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_10 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_20 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_50 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_100 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_200 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_500 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_1000 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_2000 LIKE '%").append(keyword).append("%' AND atm.switch_txn_date  BETWEEN '"+fromDate+"' AND '"+toDate+"') AS strTotalCount, ");
			sqlQuery.append("DATE(atm.switch_txn_date) AS strDate, TIME(atm.switch_txn_date) AS strTime, ");
			sqlQuery.append("atm.txn_id AS txnId, atm.from_account_number AS fromAccount, atm.to_account_number AS toAccount, ");
			sqlQuery.append("atm.tran_type AS strTxnType, atm.transaction_amount AS strTxnAmount, ");
			sqlQuery.append("IFNULL(dcm.d_10,'0') AS d10, IFNULL(dcm.d_20,'0') AS d20, ");
			sqlQuery.append("IFNULL(dcm.d_50,'0') AS d50, IFNULL(dcm.d_100,'0') AS d100, ");
			sqlQuery.append("IFNULL(dcm.d_200,'0') AS d200, IFNULL(dcm.d_500,'0') AS d500, ");
			sqlQuery.append("IFNULL(dcm.d_1000,'0') AS d1000, IFNULL(dcm.d_2000,'0') AS d2000 ");
			sqlQuery.append("FROM account_tran_master atm ");
			sqlQuery.append("INNER JOIN denomination_master dcm ON atm.txn_id = dcm.txn_id ");
			sqlQuery.append("WHERE dcm.txn_id LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.from_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR atm.to_account_number LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.txn_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.txn_amount LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_10 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_20 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_50 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_100 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_200 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_500 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_1000 LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR dcm.d_2000 LIKE '%").append(keyword).append("%' AND atm.switch_txn_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ");
			sqlQuery.append("order by dcm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<DenominationMaster> cashDptSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<DenominationMaster>(DenominationMaster.class),
			new Object[] {});
		    if (cashDptSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
				    processResponse.setCashDptSearchlist(cashDptSearchlist);
					processResponse.setTotalElementsSize(cashDptSearchlist.get(0).getStrTotalCount());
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
