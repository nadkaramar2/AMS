package ams.cms.dao.impl;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.CurrencyConversionDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.CurrencyConversionTable;


@Repository
public class CurrencyConversionDaoImpl extends AbstractGenericDao<CurrencyConversionTable> implements CurrencyConversionDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable) 
	{
		try
		{
			String sql = "SELECT COUNT(*) FROM currency_conversion_master AS ccm "
			+"WHERE ccm.from_currency='"+currencyConversionTable.getFromcurrency()+"' AND ccm.to_currency='"+currencyConversionTable.getTocurrency()+"' ";
			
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
	

/*	@Override
	public boolean isCurrencyConversionAlreadyExit(CurrencyConversionTable currencyConversionTable) {
		// TODO Auto-generated method stub
		return false;
	}
*/
