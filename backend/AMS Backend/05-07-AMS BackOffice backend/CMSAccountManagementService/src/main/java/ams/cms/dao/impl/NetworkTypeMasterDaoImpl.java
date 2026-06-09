package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.NetworkTypeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.NetworkTypeMaster;

@Repository
public class NetworkTypeMasterDaoImpl  extends AbstractGenericDao<NetworkTypeMaster> implements NetworkTypeMasterDao
{
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public boolean isTcsAlreadyExist(NetworkTypeMaster networkTypeMaster) 
	{
		try 
		{
		    String sql = "SELECT COUNT(*) FROM network_type_master AS ntm WHERE ntm.network_type = '" + networkTypeMaster.getNetworkType() + "'";
		    long count = jdbcTemplate.queryForObject(sql, Long.class, new Object[] { });

		    return count > 0;
		} catch (Exception e) {
		    e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean IsGLAccTypeAlreadyExistOnNetworkType(NetworkTypeMaster networkTypeMaster) 
	{	
		try
		{
			String sql = "SELECT COUNT(*) FROM network_type_master WHERE gl_account_type = '"+networkTypeMaster.getGlAccountType()+"' AND gl_account_number = '"+networkTypeMaster.getGlAccountNumber()+"' ";
			
			int count = jdbcTemplate.queryForObject(sql, Integer.class,
					new Object[] {  });
			
			if (count > 0)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		return false;
	}

	@Override
	public List<NetworkTypeMaster> getNetworkTypeList() 
	{
		List<NetworkTypeMaster> networkTypeMaster = new ArrayList<>();
		try 
		{	
			StringBuilder sql = new StringBuilder(" SELECT * from network_type_master ");
			networkTypeMaster  = jdbcTemplate.query(sql.toString(), 
			new BeanPropertyRowMapper<NetworkTypeMaster>(NetworkTypeMaster.class), new Object[]  {});
			if (networkTypeMaster!=null && networkTypeMaster.size() > 0) 
			{
				return networkTypeMaster;
			}	
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return networkTypeMaster;
	}



}
