package ams.cms.api.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.RewardPointStatementDao;
import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;

@Repository
public class RewardPointStatementDaoImpl extends AbstractGenericDao<RewardPointAccountStatement> implements RewardPointStatementDao{

	private AMSLogger amsLogger = AMSLogger.getInstance(RewardPointStatementDaoImpl.class);
	
	@Autowired
	private	JdbcTemplate jdbcTemplate;
	@Override
	public List<RewardPointAccountStatement> getRewardPointsAccountStatementList(
			RewardPointAccountStatement rewardPointAccountStatement, int offset) 
	{
		List<RewardPointAccountStatement> rewardPointStatement = new ArrayList<>();
		try 
		{	
			StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM reward_point_account_statement WHERE  transaction_date BETWEEN '"+rewardPointAccountStatement.getFromDate().trim()+" 00:00:00'  AND '"+rewardPointAccountStatement.getToDate().trim()+" 23:59:59' ) AS totalCount , rpas.txn_mode AS transactionMode , rpas.points AS points ,rpas.transaction_date AS transactionDate ,");
			queryBuilder.append(" rpas.transaction_id AS transactionId ,rpas.txn_type AS  transactionType ,rpas.points_type AS pointsType ");
			queryBuilder.append(" , rpas.points_descr AS pointsDescr,rpas.entity_info AS entityInfo , rpam.point_balance AS totalPointBalance");
			queryBuilder.append(" FROM reward_point_account_statement AS rpas INNER JOIN reward_point_account_master AS rpam");
			queryBuilder.append(" ON rpam.reward_account_number = rpas.account_number where rpas.account_number = '"+rewardPointAccountStatement.getAccountNumber()+"'");
			queryBuilder.append("AND transaction_date BETWEEN '"+rewardPointAccountStatement.getFromDate().trim()+" 00:00:00' ");
			queryBuilder.append("AND '"+rewardPointAccountStatement.getToDate().trim()+" 23:59:59' ");	
		
			if (rewardPointAccountStatement.getPageSize()!= null && rewardPointAccountStatement.getPageSize().trim().length() > 0) 
			{
				queryBuilder.append("LIMIT "+rewardPointAccountStatement.getPageSize().trim()+" ");
				queryBuilder.append("OFFSET "+offset+" ");
			}
			rewardPointStatement  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<RewardPointAccountStatement>(RewardPointAccountStatement.class), new Object[]  {});
			if (rewardPointStatement!=null && rewardPointStatement.size() > 0) 
			{
				return rewardPointStatement;
			}	
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return rewardPointStatement;
	}

}
