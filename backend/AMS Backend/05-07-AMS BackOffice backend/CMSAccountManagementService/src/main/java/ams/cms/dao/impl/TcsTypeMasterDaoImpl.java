package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import ams.cms.dao.TcsTypeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.TcsTypeMaster;

@Repository
public class TcsTypeMasterDaoImpl extends AbstractGenericDao<TcsTypeMaster> implements TcsTypeMasterDao 
{	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public boolean isTcsAlreadyExist(TcsTypeMaster tcsTypeMaster) 
	{
		try 
		{
		    String sql = "SELECT COUNT(*) FROM tcs_type_master AS ttm WHERE ttm.tcs_type = '" + tcsTypeMaster.getTcsType() + "'";
		    long count = jdbcTemplate.queryForObject(sql, Long.class, new Object[] { });

		    return count > 0;
		} catch (Exception e) 
		{
		    e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<GLAccountTypeMaster> getAllGlTypeMasterList() 
	{
		try {
			StringBuilder statementQuery = new StringBuilder("SELECT CONCAT(gm.account_type, '-', gm.account_number) AS strGLAccountType ");  
			statementQuery.append("FROM gl_account_type_master AS gm WHERE gm.is_multicurrency ='Y' ");

         	System.out.println(statementQuery);		
			List<GLAccountTypeMaster> glTypelist = jdbcTemplate.query(statementQuery.toString(),
					new BeanPropertyRowMapper<GLAccountTypeMaster>(GLAccountTypeMaster.class), new Object[] {});
			
			if (glTypelist !=null && glTypelist.size() > 0) 
			{
				return glTypelist;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
			return null;
	}

	@Override
	public boolean IsGLAccTypeAlreadyExistOnTcsType(TcsTypeMaster tcsTypeMaster) 
	{	
		try
		{
			String sql = "SELECT COUNT(*) FROM tcs_type_master AS ttm WHERE ttm.gl_account_type ='"+tcsTypeMaster.getGlAccountType()+"'AND ttm.gl_account_number='"+tcsTypeMaster.getGlAccountNumber()+"'";
	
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
	public List<TcsTypeMaster> getTcsType() {
	
		List<TcsTypeMaster> tcsTypeList = new ArrayList<>();
		try 
		{	
			StringBuilder sql = new StringBuilder(" SELECT * from tcs_type_master ");
	
			tcsTypeList  = jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<TcsTypeMaster>(TcsTypeMaster.class), new Object[]  {});
			if (tcsTypeList!=null && tcsTypeList.size() > 0) 
			{
				return tcsTypeList;
			}	
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return tcsTypeList;
	}
}

