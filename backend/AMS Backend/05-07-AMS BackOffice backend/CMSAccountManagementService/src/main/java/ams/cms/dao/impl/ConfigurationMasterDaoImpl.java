package ams.cms.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ConfigurationMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ConfigurationMaster;
import ams.cms.model.TransactionTypeModel;

@Repository
public class ConfigurationMasterDaoImpl extends AbstractGenericDao<ConfigurationMaster> implements ConfigurationMasterDao
{
   
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public long getIdleTime(String particiapntId) 
	{
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT * from configuration WHERE participant_id = ? ");
			
			List<ConfigurationMaster> ConfigurationMasterList = this.jdbcTemplate.query(queryBuilder.toString(),
					(RowMapper) new BeanPropertyRowMapper(ConfigurationMaster.class),
					new Object[] 
					{ particiapntId }
				);
			
			if(ConfigurationMasterList != null )
			{
				return ConfigurationMasterList.get(0).getIdleTimeout();
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
		}
		return 0;
	}
}
