package ams.cms.api.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.FeeTypeMasterDao;
import ams.cms.api.model.FeeTypeMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;

@Repository
public class FeeTypeMasterDaoImpl extends AbstractGenericDao<FeeTypeMaster> implements FeeTypeMasterDao 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(FeeTypeMasterDaoImpl.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<FeeTypeMaster> getGLAccountInfoBasedOnFeeType(FeeTypeMaster feeTypeMaster) 
	{
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder("SELECT ftm.fee_type AS feeType, vtm.vat_type AS vatType, ");
			selectQuerySb.append("glatm.account_type AS glAccountType, glatm.account_number AS glAccountNo, ");
			selectQuerySb.append("glatm.account_description AS glAccountRef, glatm.closing_balance AS glAccountBalance ");
			selectQuerySb.append("FROM gl_account_type_master glatm ");
			selectQuerySb.append("LEFT JOIN fee_type_master ftm ON ftm.fee_type = glatm.account_type ");
			selectQuerySb.append("LEFT JOIN vat_type_master vtm ON vtm.vat_type = glatm.account_type ");
			selectQuerySb.append("WHERE glatm.account_type IN('"+feeTypeMaster.getFeeType()+"',(SELECT ftm.vat_type FROM fee_type_master ftm WHERE ftm.fee_type = '"+feeTypeMaster.getFeeType()+"'))");
			
			amsLogger.writeInfoLog("Inside getGLAccountInfoBasedOnFeeType Select Query is:: "+selectQuerySb.toString());
			List<FeeTypeMaster> glAccountList = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<FeeTypeMaster>) new BeanPropertyRowMapper<FeeTypeMaster>(FeeTypeMaster.class), new Object[] {});
			if (glAccountList!=null && glAccountList.size() > 0) 
			{
				return glAccountList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<FeeTypeMaster> getFeeCollectedBalance(FeeTypeMaster feeTypeMaster) {
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder(" SELECT '"+feeTypeMaster.getDate()+"' AS date, '"+feeTypeMaster.getTime()+"' AS time, ftm.fee_type AS feeType, ftm.fee_description AS feeDescription, ");
			selectQuerySb.append("gltm.account_number AS glAccountNo, gltm.closing_balance AS glAccountBalance ");
			selectQuerySb.append("FROM fee_type_master ftm ");
			selectQuerySb.append("INNER JOIN gl_account_type_master gltm ");
			selectQuerySb.append("ON ftm.fee_type = gltm.account_type ");
			
			amsLogger.writeInfoLog("Inside getFeeCollectedBalance Select Query is:: "+selectQuerySb.toString());
			List<FeeTypeMaster> feeTypeCollectedList = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<FeeTypeMaster>) new BeanPropertyRowMapper<FeeTypeMaster>(FeeTypeMaster.class), new Object[] {});
			if (feeTypeCollectedList!=null && feeTypeCollectedList.size() > 0) 
			{
				return feeTypeCollectedList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Boolean validateFeeType(FeeTypeMaster feeTypeMaster) {
		{
			try {	
				String sql = "SELECT COUNT(*) FROM fee_type_master "
						+ "where fee_type = ? ";

				String validateCount = this.jdbcTemplate.queryForObject(sql, String.class,
						new Object[]
						{
							feeTypeMaster.getFeeType()
						}
				);
				if(Integer.valueOf(validateCount) > 0)
				{
					return true;
				}
				
			}catch (Exception e) 
			{
				e.printStackTrace();
			}
			return false;
	}
}

	@Override
	public boolean isVatTypeAlreadyExist(FeeTypeMaster feeTypeMaster) {
		try
		{
			String sql = "SELECT COUNT(*) AS cnt FROM fee_type_master WHERE vat_type = ?";
			int count = jdbcTemplate.queryForObject(sql, Integer.class, new Object[] { feeTypeMaster.getVatType() });
			return count > 0;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	@Override
	public ProcessWebResponse getFeeCollectedBalance(FeeTypeMaster feeTypeMaster, String pageNo, int offSet) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder(" SELECT (SELECT COUNT(*) FROM fee_type_master ftm INNER JOIN gl_account_type_master gltm ON ftm.fee_type = gltm.account_type) AS strTotalCount, '"+feeTypeMaster.getDate()+"' AS date, '"+feeTypeMaster.getTime()+"' AS time, ftm.fee_type AS feeType, ftm.fee_description AS feeDescription, ");
			selectQuerySb.append("gltm.account_number AS glAccountNo, gltm.closing_balance AS glAccountBalance ");
			selectQuerySb.append("FROM fee_type_master ftm ");
			selectQuerySb.append("INNER JOIN gl_account_type_master gltm ");
			selectQuerySb.append("ON ftm.fee_type = gltm.account_type ");
			selectQuerySb.append("LIMIT "+pageNo+" OFFSET "+offSet+" ");
			amsLogger.writeInfoLog("Inside getFeeCollectedBalance Select Query is:: "+selectQuerySb.toString());
			List<FeeTypeMaster> feeTypeCollectedList = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<FeeTypeMaster>) new BeanPropertyRowMapper<FeeTypeMaster>(FeeTypeMaster.class), new Object[] {});
			 if (feeTypeCollectedList.isEmpty()) {
					processResponse.setMessage("Data Not Found");
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
				}
				else {
					processResponse.setCode("S0000");
					processResponse.setFeeCollectedList(feeTypeCollectedList);
					processResponse.setTotalElementsSize(feeTypeCollectedList.get(0).getStrTotalCount());
					return processResponse;
				}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return processResponse;
	}

	@Override
	public List<FeeTypeMaster> getAllFeeAccountTypes() 
	{

		List<FeeTypeMaster> feeTypelist = new ArrayList<>();
		try 
		{	
			StringBuilder sql = new StringBuilder(" SELECT * from multi_currency_fee_type_master");
			 feeTypelist  = jdbcTemplate.query(sql.toString(), 
					 new BeanPropertyRowMapper<FeeTypeMaster>(FeeTypeMaster.class), new Object[]  {});
			if (feeTypelist!=null && feeTypelist.size() > 0) 
			{
				return feeTypelist;
			}	
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public ProcessWebResponse getFeesCollectedSearch(String keyword, String pageno, int offset) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM fee_type_master vtm");
			sqlQuery.append(" INNER JOIN gl_account_type_master gltm ON vtm.vat_type = gltm.account_type ");
			sqlQuery.append("WHERE vtm.vat_type LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.fee_type LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR gltm.account_number LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR gltm.closing_balance LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.is_levy_fee_applicable LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.levy_fee_type LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.fee_description LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.status LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			sqlQuery.append("vtm.vat_type AS vatType , vtm.fee_description AS feeDescription ,    gltm.account_number AS glAccountNo , gltm.closing_balance AS glAccountBalance  ");
			sqlQuery.append("FROM fee_type_master vtm  ");
			sqlQuery.append("INNER JOIN gl_account_type_master gltm ON vtm.vat_type = gltm.account_type ");
			sqlQuery.append("WHERE vtm.vat_type LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.fee_type LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR gltm.account_number LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR gltm.closing_balance LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.is_levy_fee_applicable LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.levy_fee_type LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.fee_description LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.status LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("order by vtm.created_date desc LIMIT "+pageno+" OFFSET "+offset+" ");
		    System.out.println(sqlQuery.toString());
		    
		    List<FeeTypeMaster> feeTypeMasterSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<FeeTypeMaster>(FeeTypeMaster.class),
			new Object[] {});
		    if (feeTypeMasterSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setFeeTypeMasterSearchlist(feeTypeMasterSearchlist);
					processResponse.setTotalElementsSize(feeTypeMasterSearchlist.get(0).getStrTotalCount());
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