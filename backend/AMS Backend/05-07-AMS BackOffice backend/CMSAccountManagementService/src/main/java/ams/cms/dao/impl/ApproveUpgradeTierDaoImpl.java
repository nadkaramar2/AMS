package ams.cms.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.ApproveUpgradeTierDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountTypeTierBasedLimit;
import ams.cms.model.ApproveUpgradeTier;
import ams.cms.util.ProcessWebResponse;

@Repository
public class ApproveUpgradeTierDaoImpl extends AbstractGenericDao<ApproveUpgradeTier> implements ApproveUpgradeTierDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(ApproveUpgradeTierDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;

//	@Override
//	public List<ApproveUpgradeTier> getUpgradeTierType(ApproveUpgradeTier approveUpgradeTier) 
//	{
//		try {
//		String approveUpgradeTiers = " "
//				+ "SELECT utrr.cust_id AS strCustId, "
//				+ "(SELECT CONCAT_WS(' ', cm.first_name, cm.middle_name, cm.last_name ) AS strCustName from customer_master cm WHERE cm.cust_id = utrr.cust_id) AS strCustName, "
//				+ "utrr.tier_type AS strTierType FROM " 
//				+ "upgrade_tier_req_res utrr "
//				+ "INNER JOIN customer_master cm " 
//				+ "ON cm.cust_id = utrr.cust_id "
//				+ "WHERE utrr.req_status = 'pending' ";
//				if (!"all".equalsIgnoreCase(approveUpgradeTier.getStrTierType()))
//				{
//					approveUpgradeTiers = approveUpgradeTiers +"AND utrr.tier_type = '"+approveUpgradeTier.getStrTierType()+"' ";
//					
//				}
//				System.out.println("ApproveUpgradeTierDaoImpl.getUpgradeTierType()"+approveUpgradeTiers);
//				List<ApproveUpgradeTier> getApproveUpgradeTier = jdbcTemplate.query(approveUpgradeTiers,
//				new BeanPropertyRowMapper<ApproveUpgradeTier>(ApproveUpgradeTier.class),
//				new Object[] {});
//		return getApproveUpgradeTier;
//		}
//		catch (Exception e) {
//			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
//		}
//		return null;	
//	}

	@Override
	public List<AccountTypeTierBasedLimit> getAccountTypeTierBasedLimit(AccountTypeTierBasedLimit accountTypeTierBasedLimit) 
	{
		try
		{
		String acctountTypeTierLimit = " "
        		+"SELECT  attbl.daily_cumulative_txn_limit as strDailyCumulativeTxnLimit, "
			    +"attbl.cumulative_balance_limit AS strCumulativeBalanceLimit, "
			 	+"tam.tier1_daily_cum_limit AS strMaxAssignDailyCumulativeLimit, " 
				+"tam.available_tier1_daily_cum_limit AS strAvailableDailyCumulativeLimit "
				+"FROM customer_master cm INNER JOIN tier_account_master tam ON tam.cust_id = cm.cust_id "
				+"INNER JOIN account_type_tier_based_limit attbl ON attbl.account_type = tam.account_type  "
				+"WHERE tam.account_no = '"+accountTypeTierBasedLimit.getStrAccountNo()+"' AND attbl.tier_type = '"+accountTypeTierBasedLimit.getStrTierType()+"'"
                +"AND tam.cust_id='"+accountTypeTierBasedLimit.getStrCustId()+"'";
		List<AccountTypeTierBasedLimit> getTierType = jdbcTemplate.query(acctountTypeTierLimit,
				new BeanPropertyRowMapper<AccountTypeTierBasedLimit>(AccountTypeTierBasedLimit.class),
				new Object[] 
				{ });
		return getTierType;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public List<ApproveUpgradeTier> getUpgradeTierType(ApproveUpgradeTier approveUpgradeTier) 
	{
		try {
		String approveUpgradeTiers = " "
				+ "SELECT utrr.cust_id AS strCustId, "
				+ " CONCAT_WS(' ', cm.first_name, cm.middle_name, cm.last_name) AS strCustName, "
				+ "utrr.tier_type AS strTierType FROM " 
				+ "upgrade_tier_req_res utrr "
				+ "INNER JOIN customer_master cm " 
				+ "ON cm.cust_id = utrr.cust_id "
				+ "WHERE utrr.req_status = 'pending' ";
				if (!"all".equalsIgnoreCase(approveUpgradeTier.getStrTierType()))
				{
					approveUpgradeTiers = approveUpgradeTiers +"AND utrr.tier_type = '"+approveUpgradeTier.getStrTierType()+"' ";
					
				}
				System.out.println("ApproveUpgradeTierDaoImpl.getUpgradeTierType()"+approveUpgradeTiers);
				List<ApproveUpgradeTier> getApproveUpgradeTier = jdbcTemplate.query(approveUpgradeTiers,
				new BeanPropertyRowMapper<ApproveUpgradeTier>(ApproveUpgradeTier.class),
				new Object[] {});
		return getApproveUpgradeTier;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;	
	}

	@Override
	public ProcessWebResponse getUpgradeTierTypePaginationData(ApproveUpgradeTier approveUpgradeTier, long pageno,long rwcount) 
	{
			
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			StringBuilder approveUpgradeTiers =new StringBuilder("SELECT utrr.cust_id AS strCustId, ");
			approveUpgradeTiers.append("CONCAT_WS(' ', cm.first_name, cm.middle_name, cm.last_name) AS strCustName, ");
			approveUpgradeTiers.append("utrr.tier_type AS strTierType FROM ");	
			approveUpgradeTiers.append("upgrade_tier_req_res utrr ");
			approveUpgradeTiers.append("INNER JOIN customer_master cm " );
			approveUpgradeTiers.append ("ON cm.cust_id = utrr.cust_id ");
			approveUpgradeTiers.append("WHERE utrr.req_status = 'pending'  order by utrr.id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
			List<ApproveUpgradeTier> ApproveUpgradeTierData = this.jdbcTemplate.query(approveUpgradeTiers.toString(),
			(RowMapper<ApproveUpgradeTier>) new BeanPropertyRowMapper<ApproveUpgradeTier>(ApproveUpgradeTier.class), 
					new Object[] {}
			);
			if (ApproveUpgradeTierData.isEmpty()) {
				processResponse.setMessage("Data Not Found");
			}
			else {
				 processResponse.setApproveUpgradeList(ApproveUpgradeTierData);
				 processResponse.setTotalElementsSize(Double.valueOf(ApproveUpgradeTierData.size()));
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
	


