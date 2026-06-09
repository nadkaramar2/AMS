package ams.cms.api.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.CurrencyMasterDao;
import ams.cms.api.model.CurrencyMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.util.ProcessWebResponse;

@Repository
public class CurrencyMasterDaoImpl extends AbstractGenericDao<CurrencyMaster> implements CurrencyMasterDao 
{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public Boolean alreadyExist(CurrencyMaster currencyMaster) {
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT count(*) FROM currency_master WHERE currency_code = ? and base_country = 'Y';");
			int countryExists = this.jdbcTemplate.queryForObject(
					sql.toString(),
					Integer.class,
					new Object[]
					{
							currencyMaster.getCurrencyCode()
					}
				);
			if(countryExists > 0)
			{
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Boolean updateCurrencyMaster(CurrencyMaster currencyMaster) {
		StringBuilder statementQuery= new StringBuilder("UPDATE currency_master SET STATUS = ?, base_country = ? WHERE country = ?");
		try 
		{
			int count = this.jdbcTemplate.update(statementQuery.toString(),
					new Object[] { 
							currencyMaster.getStatus(),
							currencyMaster.getBaseCountry(),
							currencyMaster.getCountry()
					});
			if(count > 0)
			{
				return true;	
			}
			
		} catch (Exception e) 
		{
	//		amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Boolean isBaseCountryExists(CurrencyMaster currencyMaster) 
	{
		String baseCountry = "Y";
		try 
		{
			StringBuilder sql = new StringBuilder("SELECT count(*) FROM currency_master WHERE base_country = '"+baseCountry+"';");
			int basecountryExists = this.jdbcTemplate.queryForObject(
					sql.toString(),
					Integer.class,
					new Object[]
					{
					}
				);
			if(basecountryExists > 0)
			{
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<CurrencyMaster> getCurrencyList() 
	{
		try 
		{
			StringBuilder statementQuery = new StringBuilder("Select * from currency_master; ");
			
			List<CurrencyMaster> currencyMasterList  = jdbcTemplate.query(statementQuery.toString(),
			new BeanPropertyRowMapper<CurrencyMaster>(CurrencyMaster.class),
			new Object[] {});
			return currencyMasterList;
		}
		catch (Exception e) 
		{
			System.out.println("Exception in updateAccountStatementlist::"+e);
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean IsGLAccTypeAlreadyExist(CurrencyMaster currencyMaster) 
	{
		try
		{
			String sql = "SELECT COUNT(*) FROM currency_master AS cm WHERE cm.gl_account_type='"+currencyMaster.getGlAccountType()+"'AND '"+currencyMaster.getGlAccountNumber()+"'";
			int count = jdbcTemplate.queryForObject(sql, Integer.class,
			new Object[] { });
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
	public ProcessWebResponse getCurrencySearchList(String keyword, String pageno, int rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			    StringBuilder queryStringBuilder = new StringBuilder();
			    queryStringBuilder.append("SELECT ");
	            queryStringBuilder.append("(SELECT COUNT(*) FROM currency_master cm WHERE ");
	            queryStringBuilder.append("cm.country LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.currency_code LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.currency_symbol LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.currency_descr LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.base_country LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.`status` LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.gl_account_type LIKE '%").append(keyword).append("%' )  AS strTotalCount,");
			    queryStringBuilder.append("cm.country,cm.currency_code,cm.currency_symbol,");
	            queryStringBuilder.append("cm.currency_descr,cm.base_country,cm.status,");
	            queryStringBuilder.append("cm.gl_account_type,cm.gl_account_number");
	            queryStringBuilder.append(" FROM currency_master cm WHERE ");
	            queryStringBuilder.append("cm.country LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.currency_code LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.currency_symbol LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.currency_descr LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.base_country LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.`status` LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("OR cm.gl_account_type LIKE '%").append(keyword).append("%' ");
	            queryStringBuilder.append("order by cm.country desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(queryStringBuilder.toString());
		    List<CurrencyMaster> currencySearchList = this.jdbcTemplate.query(queryStringBuilder.toString(),
		    new BeanPropertyRowMapper<CurrencyMaster>(CurrencyMaster.class),
			new Object[] {});
		    if (currencySearchList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setCurrencySearchList(currencySearchList);
					processResponse.setTotalElementsSize(currencySearchList.get(0).getStrTotalCount());
					return processResponse;
				}
			}
			catch (Exception e)
			{
				processResponse.setMessage("Internal Server Error");
				e.printStackTrace();
			}
		return processResponse;
	}

}
