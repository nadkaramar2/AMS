package ams.cms.api.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.RewardPointAccountDao;
import ams.cms.api.model.RewardPointAccountMaster;
import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;

@Repository
public class RewardPointAccountDaoImpl extends AbstractGenericDao<RewardPointAccountMaster> implements RewardPointAccountDao 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(RewardPointAccountDaoImpl.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	
	@Override
	public RewardPointAccountMaster getRewardPointAccountByAccountNumber(RewardPointAccountMaster rewardPointAccountMaster) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT rpam.point_balance AS pointBalance ,rpam.reward_account_number AS rewardAccountNumber ");
			queryBuilder.append("FROM reward_point_account_master rpam ");
			queryBuilder.append("Where rpam.reward_account_number = '"+rewardPointAccountMaster.getRewardAccountNumber()+"' AND rpam.cust_id =  '"+rewardPointAccountMaster.getCustId()+"' ");
			
			
			List<RewardPointAccountMaster> rewardAccountMaster  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<RewardPointAccountMaster>(RewardPointAccountMaster.class), new Object[]  {});
			if (rewardAccountMaster!=null && rewardAccountMaster.size() > 0) 
			{
				return rewardAccountMaster.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
}
