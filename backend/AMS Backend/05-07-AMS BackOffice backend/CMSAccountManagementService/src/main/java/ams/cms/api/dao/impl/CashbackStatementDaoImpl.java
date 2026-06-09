package ams.cms.api.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.CashbackStatementDao;
import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;

@Repository
public class CashbackStatementDaoImpl extends AbstractGenericDao<CashbackAccountStatement> implements CashbackStatementDao{

	private AMSLogger amsLogger = AMSLogger.getInstance(CashbackStatementDaoImpl.class);

	@Autowired
	private	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<CashbackAccountStatement> getCashbackStatement(CashbackAccountStatement cashbackAccountStatement,int offSet) {
		
		List<CashbackAccountStatement> cashbackAccountStatementList = new ArrayList<>();
		
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM cashback_account_statement WHERE  transaction_date BETWEEN '"+cashbackAccountStatement.getFromDate().trim()+" 00:00:00'  AND '"+cashbackAccountStatement.getToDate().trim()+" 23:59:59' ) AS totalCount ,  cas.txn_mode AS strTransactionMode , cas.transaction_id AS strTransactionID , cas.cashback AS cashback , ");
			queryBuilder.append("cas.txn_type AS strTransactionType , cas.transaction_date AS transactionDate ,");
			queryBuilder.append("cas.entity_info AS entityInfo , am.total_cashback AS totalFinalcashback FROM cashback_account_statement cas  ");
			queryBuilder.append("inner JOIN account_master am ON am.account_number = cas.account_number ");
			queryBuilder.append("Where cas.cust_id = '"+cashbackAccountStatement.getCustId()+"' AND cas.account_number = '"+cashbackAccountStatement.getStrAccountNumber()+"' ");
			queryBuilder.append("AND transaction_date BETWEEN '"+cashbackAccountStatement.getFromDate().trim()+" 00:00:00' ");
			queryBuilder.append("AND '"+cashbackAccountStatement.getToDate().trim()+" 23:59:59' ");	
		
			queryBuilder.append(" ORDER BY cas.transaction_id DESC ");
			
			if (cashbackAccountStatement.getPageSize()!= null && cashbackAccountStatement.getPageSize().trim().length() > 0) 
			{
				queryBuilder.append("LIMIT "+cashbackAccountStatement.getPageSize().trim()+" ");
				queryBuilder.append("OFFSET "+offSet+" ");
			}
			
					
			 cashbackAccountStatementList = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<CashbackAccountStatement>(CashbackAccountStatement.class), new Object[] {});
			  
			if(cashbackAccountStatementList != null && cashbackAccountStatementList.size() > 0)
			{
				  return cashbackAccountStatementList;
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return cashbackAccountStatementList;
	}

}
