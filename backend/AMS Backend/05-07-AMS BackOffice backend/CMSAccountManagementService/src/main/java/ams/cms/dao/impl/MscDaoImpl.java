package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.MscDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MscMaster;

@Repository
public class MscDaoImpl extends AbstractGenericDao<MscMaster> implements MscDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public List<MscMaster> getAllMscTypeMaster() 
	{
		List<MscMaster> gstTypeMaster = new ArrayList<>();
		try 
		{	
			StringBuilder sql = new StringBuilder("SELECT * FROM msc_type_master ");
			gstTypeMaster  = jdbcTemplate.query(sql.toString(), 
			new BeanPropertyRowMapper<MscMaster>(MscMaster.class), new Object[]  {});
			if (gstTypeMaster!=null && gstTypeMaster.size() > 0) 
			{
				return gstTypeMaster;
			}	
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return gstTypeMaster;
	}


}
