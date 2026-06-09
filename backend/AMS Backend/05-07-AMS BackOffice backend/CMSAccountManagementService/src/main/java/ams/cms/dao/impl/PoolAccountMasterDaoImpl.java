package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.PoolAccountMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.PoolAccountMaster;

@Repository
public class PoolAccountMasterDaoImpl extends AbstractGenericDao< PoolAccountMaster> implements PoolAccountMasterDao{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public int isAlreasyExists(PoolAccountMaster poolAccountMaster) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(poolaccount) AS strPoolAccount from pool_account_master WHERE poolaccount = ? ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] {
							poolAccountMaster.getStrPoolAccount()
					});
			if(Count > 0)
			{
				return Count;
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
		}
		return 0;
	}
	

	@Override
	public List<PoolAccountMaster> getAllPoolAccountList() {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT participant_id as strParticipantId, poolaccount as strPoolAccount, poolaccount_name as strPoolAccountName, poolaccount_currency as strPoolAccountCurrency, strPoolAccountBankCode as strPoolAccountBankCode FROM pool_account_master");
			List<PoolAccountMaster> poolAccountMasterList = this.jdbcTemplate.query(sql.toString(),
					new Object[] {},
					(RowMapper) new BeanPropertyRowMapper(PoolAccountMaster.class));
			
			if (poolAccountMasterList !=null && poolAccountMasterList.size() > 0) 
			{
				return poolAccountMasterList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

}
