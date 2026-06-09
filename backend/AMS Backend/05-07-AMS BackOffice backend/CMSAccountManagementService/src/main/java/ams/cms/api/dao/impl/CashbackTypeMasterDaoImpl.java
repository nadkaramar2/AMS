package ams.cms.api.dao.impl;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.CashbackTypeMasterDao;
import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.util.ProcessWebResponse;

@Repository
public class CashbackTypeMasterDaoImpl extends AbstractGenericDao<CashbackTypeMaster> implements CashbackTypeMasterDao 
{

	@Autowired
	private	JdbcTemplate jdbcTemplate;
	
	@Override
	public CashbackTypeMaster getCashbackType(CashbackTypeMaster cashbackTypeMaster) 
	{
		try 
		{
			StringBuilder querySb = new StringBuilder();
			querySb.append("SELECT ctm.cashback_type AS cashbackType , ctm.cashback_descr AS cashbackDescr,ctm.gl_account_type AS glAccountType");
			querySb.append(", ctm.gl_account_number AS glAccountNumber FROM cashback_type_master AS ctm ");
			querySb.append("WHERE ctm.cashback_type = '"+cashbackTypeMaster.getCashbackType()+"'");
			
			List<CashbackTypeMaster> cashbackType = jdbcTemplate.query(querySb.toString(),
					new BeanPropertyRowMapper<CashbackTypeMaster>(CashbackTypeMaster.class), new Object[] {});
			if (cashbackType!=null && cashbackType.size() > 0) 
			{
				return cashbackType.get(0);
			}
		}
		catch (Exception e) 
		{
			//amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateCashbackType(CashbackTypeMaster cashbackTypeMaster) {
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE cashback_type_master SET gl_account_type = ?, gl_account_number = ?  ,cashback_descr = ? WHERE cashback_type = ? ",
					new Object[] 
					{ 	
						cashbackTypeMaster.getGlAccountType(),
						cashbackTypeMaster.getGlAccountNumber(),
						cashbackTypeMaster.getCashbackDescr(),
						cashbackTypeMaster.getCashbackType()
					});
			return count;
		}
		catch (Exception e) 
		{
			//amsLogger.writeInfoLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public ProcessWebResponse getCashBackTypeSearchList(String keyword, String fromDate, String toDate, String pageno,int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM cashback_type_master AS ctm ");
			sqlQuery.append("WHERE ctm.cashback_type LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR ctm.cashback_descr LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR ctm.gl_account_type LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR ctm.gl_account_number LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR rptm.points_descr LIKE '").append(keyword).append("%' AND ctm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ) AS strTotalCount, ");
			sqlQuery.append("ctm.cashback_type AS cashbackType,ctm.cashback_descr AS cashbackDescr,");
			sqlQuery.append("ctm.gl_account_type AS glAccountType,ctm.gl_account_number AS glAccountNumber,");
			sqlQuery.append("ctm.created_date AS createdDate FROM  cashback_type_master AS ctm");
			sqlQuery.append("WHERE ctm.gl_account_number LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR ctm.cashback_type '").append(keyword).append("%'");
			sqlQuery.append("OR ctm.cashback_descr '").append(keyword).append("%'");
			sqlQuery.append("OR ctm.gl_account_type '").append(keyword).append("%' AND ctm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"'  ");
			sqlQuery.append("order by ctm.cashback_type desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<CashbackTypeMaster> cashbackTypeSearch = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<CashbackTypeMaster>(CashbackTypeMaster.class),
			new Object[] {});
		    if (cashbackTypeSearch.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setCashbackTypeSearch(cashbackTypeSearch);
					processResponse.setTotalElementsSize(cashbackTypeSearch.get(0).getTotalCount().doubleValue());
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
