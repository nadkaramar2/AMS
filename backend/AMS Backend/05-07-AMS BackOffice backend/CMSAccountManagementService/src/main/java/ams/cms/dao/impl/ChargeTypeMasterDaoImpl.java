package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ChargeTypeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.ChargeTypeMaster;

@Repository
public class ChargeTypeMasterDaoImpl  extends AbstractGenericDao<ChargeTypeMaster> implements ChargeTypeMasterDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public boolean isChargeTypeAlready(ChargeTypeMaster chargeTypeMaster) 
	{
		try 
		{
		    String sql = "SELECT COUNT(*) FROM charge_type_master AS ctm WHERE ctm.charge_type= '" + chargeTypeMaster.getChargeType() + "'";
		    long count = jdbcTemplate.queryForObject(sql, Long.class, new Object[] { });

		    return count > 0;
		} catch (Exception e) {
		    e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean IsGLAccTypeAlreadyExistOnChargeType(ChargeTypeMaster chargeTypeMaster) {
		
		try
		{
			String sql = "SELECT COUNT(*) FROM charge_type_master WHERE gl_account_type = '"+chargeTypeMaster.getGlAccountType()+"' AND gl_account_number = '"+chargeTypeMaster.getGlAccountNumber()+"' ";
			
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
	public List<ChargeTypeMaster> getchargeType() {
		List<ChargeTypeMaster> chargeTypeList = new ArrayList<>();
		try 
		{	
			StringBuilder sql = new StringBuilder(" SELECT * from charge_type_master ");
	
			chargeTypeList  = jdbcTemplate.query(sql.toString(), 
			new BeanPropertyRowMapper<ChargeTypeMaster>
			(ChargeTypeMaster.class), new Object[]  {});
			if (chargeTypeList!=null && chargeTypeList.size() > 0) 
			{
				return chargeTypeList;
			}	
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return chargeTypeList;
	}


}
