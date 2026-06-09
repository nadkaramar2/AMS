package ams.cms.api.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.UpgradeTierReqResDao;
import ams.cms.api.model.UpgradeTierReqRes;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.TierAccountMaster;

//created by ankit on 12-05-2023
@Repository
public class UpgradeTierReqResDaoImpl extends AbstractGenericDao<UpgradeTierReqRes> implements UpgradeTierReqResDao 
{
	private AMSLogger amsLogger = AMSLogger.getInstance(UpgradeTierReqResDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<UpgradeTierReqRes> getDetails(UpgradeTierReqRes upgradeTierReqRes) 
	{
		try 
		{
			String sql = "SELECT id AS strId , cust_id AS strCustId, tier_type AS strTierType ,req_status AS strReqStatus,"
					+ "req_date_time AS strReqDateTime, res_date_time AS strResDateTime FROM upgrade_tier_req_res "
					+ "WHERE cust_id = ? AND tier_type = ?";
					List<UpgradeTierReqRes> upgradeTierReqResData = jdbcTemplate.query(sql,
							new BeanPropertyRowMapper<UpgradeTierReqRes>(UpgradeTierReqRes.class),
							new Object[] 
							{
								upgradeTierReqRes.getStrCustId(), 
								upgradeTierReqRes.getStrTierType()
							}
					);
					return upgradeTierReqResData;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	
	@Override
	public int addEntryInUpgradeTierReqRes(UpgradeTierReqRes upgradeTierReqRes)
	{
		String sql = "INSERT INTO upgrade_tier_req_res (cust_id, tier_type, req_status, req_date_time) " +
	               "VALUES (?, ?, ?, ?)";
		int count =	jdbcTemplate.update(sql,new Object[] {
			upgradeTierReqRes.getStrCustId(),
			upgradeTierReqRes.getStrTierType(),
			upgradeTierReqRes.getStrReqStatus(),
			upgradeTierReqRes.getStrReqDateTime()
		});	
		return count;
	}
	
	public int updateUpgradeRequest(UpgradeTierReqRes upgradeTierReqRes) 
	{
		int count = 0;
		try
		{
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE upgrade_tier_req_res SET ");
			
			if (upgradeTierReqRes.getStrReqStatus() != null && upgradeTierReqRes.getStrReqStatus().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("req_status = ").append("?");
				objectList.add(upgradeTierReqRes.getStrReqStatus());
			}
			if (upgradeTierReqRes.getStrRejectedReason() != null )
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("rejetcted_reason = ").append("?");
				objectList.add(upgradeTierReqRes.getStrRejectedReason());
			}
			if (upgradeTierReqRes.getStrResDateTime()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("res_date_time = ").append("?");
				objectList.add(upgradeTierReqRes.getStrResDateTime());
			}
			
			queryBuilder.append(" WHERE cust_id = ").append("?");
			objectList.add(upgradeTierReqRes.getStrCustId());
			
			queryBuilder.append(" AND tier_type = ").append("?");
			objectList.add(upgradeTierReqRes.getStrTierType());
			
			Object[] object = objectList.toArray();
			
			amsLogger.writeInfoLog("Update Request for Tier Upgrade::"+queryBuilder);
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}


	@Override
	public List<TierAccountMaster> getLimitTierAccountMaster(TierAccountMaster tierAccountMaster) 
	{
	  try 
	  {
		  
	/*	StringBuilder queryBuilder = new StringBuilder("SELECT cm.active_tier as strActiveTier,tam.tier1_daily_cum_limit as strTier1DailyCumlimit,tam.tier2_daily_cum_limit as strTier2DailyCumlimit, ");
		queryBuilder.append(" cm.cust_id AS strCustId ,CONCAT_WS(' ', cm.first_name, cm.middle_name, cm.last_name) AS strAccountHolderName,cm.email AS strEmailID,cm.dob AS birthDate, ");
		queryBuilder.append("cm.mobile_no AS strMobileNo,cm.address AS strAddress1,cm.tier1_status AS strTier1Status,cm.tier2_status AS strTier2Status,cm.tier3_status AS strTier3Status,");
		queryBuilder.append("tam.tier3_daily_cum_limit as strTier3DailyCumlimit,tam.available_tier1_daily_cum_limit as strAvailableTier1DailyCumlimit,tam.available_tier2_daily_cum_limit as strAvailableTier2DailyCumlimit, ");
		queryBuilder.append("tam.available_tier1_daily_cum_limit,tam.available_tier2_daily_cum_limit,tam.available_tier3_daily_cum_limit, ");
		queryBuilder.append("tam.available_tier3_daily_cum_limit as strAvailableTier3DailyCumlimit,");
		queryBuilder.append("tam.tier1_cummulative_balance as tier1CummBalance ,tam.tier2_cummulative_balance as tier2CummBalance,tam.tier3_cummulative_balance as tier3CummBalance ");
		queryBuilder.append("FROM tier_account_master AS tam  inner join customer_master AS cm ");
		queryBuilder.append("ON tam.cust_id= cm.cust_id WHERE  tam.account_no ='"+tierAccountMaster.getStrAccountNo()+ "' AND tam.cust_id ='"+tierAccountMaster.getStrCustId()+ "' ");
	*/
		  StringBuilder statementQuery = new StringBuilder("SELECT ");
		  statementQuery.append("cm.active_tier as strActiveTier, ");
		  statementQuery.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.tier1_daily_cum_limit ");
		  statementQuery.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_daily_cum_limit ");
		  statementQuery.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_daily_cum_limit ");
		  statementQuery.append("ELSE NULL END AS dailyAssignCummulativelimit, ");
		  statementQuery.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.available_tier1_daily_cum_limit ");
		  statementQuery.append("WHEN cm.active_tier = 'tier2' THEN tam.available_tier2_daily_cum_limit ");
		  statementQuery.append("WHEN cm.active_tier = 'tier3' THEN tam.available_tier3_daily_cum_limit ");
		  statementQuery.append("ELSE NULL END AS availabledailyCummulativelimit, ");
		  statementQuery.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.tier1_cummulative_balance ");
		  statementQuery.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_cummulative_balance ");
		  statementQuery.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_cummulative_balance ");
		  statementQuery.append("ELSE NULL END AS assignCummulativeBalance ");
		  statementQuery.append("FROM tier_account_master AS tam ");
		  statementQuery.append("INNER JOIN customer_master AS cm ON tam.cust_id = cm.cust_id ");
		  statementQuery.append("INNER JOIN account_master AS am ON am.account_number = tam.account_no ");
		  statementQuery.append("WHERE tam.account_no ='"+tierAccountMaster.getStrAccountNo()+ "'");


		amsLogger.writeInfoLog("Inside getLimitTierAccountMaster Query---->>>"+statementQuery.toString());
		
		List<TierAccountMaster> tierlimitData = jdbcTemplate.query(statementQuery.toString(),
		new BeanPropertyRowMapper<TierAccountMaster>(TierAccountMaster.class), new Object[] {});
		if(tierlimitData != null && tierlimitData.size() > 0)
		{
			  return tierlimitData;
		}
	}
	catch (Exception e) 
	{
		amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
	}
	return null;
  }

}


	/*
	@Override
	public int updateUpgradeRequest(UpgradeTierReqRes upgradeTierReqRes) 
	{
		try 
		{
			StringBuilder updateQuery = new StringBuilder();
			
			
			String sql = "UPDATE upgrade_tier_req_res SET req_status = ? where cust_id = ? AND tier_type = ?";
			
			
			int update = this.jdbcTemplate.update(sql,
			new Object[] 
			{ 
				upgradeTierReqRes.getStrReqStatus(),
				upgradeTierReqRes.getStrCustId(),
				upgradeTierReqRes.getStrTierType()
			});
			return update;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return 0;
	}
	*/
