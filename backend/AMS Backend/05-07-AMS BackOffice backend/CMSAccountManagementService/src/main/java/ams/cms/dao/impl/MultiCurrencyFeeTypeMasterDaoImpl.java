package ams.cms.dao.impl;

import org.springframework.stereotype.Repository;

import ams.cms.dao.MultiCurrencyFeeTypeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MultiCurrencyFeeTypeMaster;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

@Repository
public class MultiCurrencyFeeTypeMasterDaoImpl extends AbstractGenericDao<MultiCurrencyFeeTypeMaster> implements MultiCurrencyFeeTypeMasterDao{


	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public MultiCurrencyFeeTypeMaster getFeeTypeDetails(MultiCurrencyFeeTypeMaster feeTypeMaster) {
		
		return null;
	}

	@Override
	public boolean isFeeTypeAlreadyExit(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster) 
	{
		try
		{
			String sql = "SELECT COUNT(*) FROM multi_currency_fee_type_master AS mftm WHERE mftm.fee_type='"+multiCurrencyFeeTypeMaster.getFeeType()+"'";
			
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
	public boolean IsGLAccTypeAlreadyExistOnFeeType(MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster) 
	{
		try
		{
			String sql = "SELECT COUNT(*) FROM multi_currency_fee_type_master WHERE gl_account_type = '"+multiCurrencyFeeTypeMaster.getGlAccountType()+"' AND gl_account_number = '"+multiCurrencyFeeTypeMaster.getGlAccountNumber()+"' ";
			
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


}
