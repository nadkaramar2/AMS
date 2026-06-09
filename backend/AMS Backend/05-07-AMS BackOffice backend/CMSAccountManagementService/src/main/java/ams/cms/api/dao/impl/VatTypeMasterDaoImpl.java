package ams.cms.api.dao.impl;


import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.VatTypeMasterDao;
import ams.cms.api.model.VatTypeMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessWebResponse;

@Repository
public class VatTypeMasterDaoImpl extends AbstractGenericDao<VatTypeMaster> implements VatTypeMasterDao {

	private AMSLogger amsLogger = AMSLogger.getInstance(VatTypeMasterDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<VatTypeMaster> getVatCollectedBalance(VatTypeMaster vatTypeMaster) 
	{
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder(" SELECT '"+vatTypeMaster.getDate()+"' AS date, '"+vatTypeMaster.getTime()+"' AS time, vtm.vat_type AS vatType, vtm.vat_description AS vatDescription,");
			selectQuerySb.append("gltm.account_number AS glAccountNo, gltm.closing_balance AS glAccountBalance ");
			selectQuerySb.append("FROM vat_type_master vtm ");
			selectQuerySb.append("INNER JOIN gl_account_type_master gltm ");
			selectQuerySb.append("ON vtm.vat_type = gltm.account_type ");
			
			amsLogger.writeInfoLog("Inside getVatCollectedBalance Select Query is:: "+selectQuerySb.toString());
			List<VatTypeMaster> vatTypeCollectedList = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<VatTypeMaster>) new BeanPropertyRowMapper<VatTypeMaster>(VatTypeMaster.class), new Object[] {});
			if (vatTypeCollectedList!=null && vatTypeCollectedList.size() > 0) 
			{
				return vatTypeCollectedList;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<VatTypeMaster> getVatTypeList(VatTypeMaster vatTypeMaster) {
			try
			{
				Criteria criteria = createEntityCriteria();			
				if (vatTypeMaster.getVatType()!=null && vatTypeMaster.getVatType().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("vatType", vatTypeMaster.getVatType()));
				}			
				List<VatTypeMaster> vatTypeList = (List<VatTypeMaster>) criteria.list();
				return vatTypeList;
			}
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			return null;
		}


	@Override
	public Boolean validateVatType(VatTypeMaster vatTypeMaster) 
	{
		try {	
			String sql = "SELECT COUNT(*) FROM vat_type_master "
					+ "where vat_type = ? ";

			String validateCount = this.jdbcTemplate.queryForObject(sql, String.class,
					new Object[]
					{
						vatTypeMaster.getVatType()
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
	
	@Override
	public ProcessWebResponse getVatCollectedBalancePagination(VatTypeMaster vatTypeMaster,String pageNo, int offSet) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder("SELECT (SELECT COUNT(*) FROM vat_type_master vtm INNER JOIN gl_account_type_master gltm ON vtm.vat_type = gltm.account_type) AS strTotalCount, '"+vatTypeMaster.getDate()+"' AS date, '"+vatTypeMaster.getTime()+"' AS time, vtm.vat_type AS vatType, vtm.vat_description AS vatDescription,");
			selectQuerySb.append("gltm.account_number AS glAccountNo, gltm.closing_balance AS glAccountBalance ");
			selectQuerySb.append("FROM vat_type_master vtm ");
			selectQuerySb.append("INNER JOIN gl_account_type_master gltm ");
			selectQuerySb.append("ON vtm.vat_type = gltm.account_type ");
			selectQuerySb.append("LIMIT "+pageNo+" OFFSET "+offSet+" ");
			amsLogger.writeInfoLog("Inside getVatCollectedBalance Select Query is:: "+selectQuerySb.toString());
			List<VatTypeMaster> vatTypeCollectedList = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<VatTypeMaster>) new BeanPropertyRowMapper<VatTypeMaster>(VatTypeMaster.class), new Object[] {});
			if (vatTypeCollectedList.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
			}
			else {
				processResponse.setCode("S0000");
				processResponse.setVatCollectedList(vatTypeCollectedList);
				processResponse.setTotalElementsSize(vatTypeCollectedList.get(0).getStrTotalCount());
				return processResponse;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public ProcessWebResponse getVatCollectedSearch(String keyword, String pageno, int offset) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT (SELECT COUNT(*) FROM vat_type_master vtm");
			sqlQuery.append(" INNER JOIN gl_account_type_master gltm ON vtm.vat_type = gltm.account_type ");
			sqlQuery.append("WHERE vtm.vat_type LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.vat_description LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR gltm.account_number LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR gltm.closing_balance LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.status LIKE '%").append(keyword).append("%') AS strTotalCount, ");
			sqlQuery.append("vtm.vat_type AS vatType , vtm.vat_description AS vatDescription ,  gltm.account_number AS glAccountNo , gltm.closing_balance AS glAccountBalance  ");
			sqlQuery.append("FROM vat_type_master vtm  ");
			sqlQuery.append("INNER JOIN gl_account_type_master gltm ON vtm.vat_type = gltm.account_type ");
			sqlQuery.append("WHERE vtm.vat_type LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR vtm.vat_description LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("OR gltm.account_number LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR gltm.closing_balance LIKE '%").append(keyword).append("%' " );
			sqlQuery.append("OR vtm.status LIKE '%").append(keyword).append("%' ");
			sqlQuery.append("order by vtm.created_date desc LIMIT "+pageno+" OFFSET "+offset+" ");
		    System.out.println(sqlQuery.toString());
		    List<VatTypeMaster> vatTypeMasterList = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<VatTypeMaster>(VatTypeMaster.class),
			new Object[] {});
		    if (vatTypeMasterList.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setVatTypeMasterList(vatTypeMasterList);
					processResponse.setTotalElementsSize(vatTypeMasterList.get(0).getStrTotalCount());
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
