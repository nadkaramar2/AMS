package ams.cms.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.response.PreviousTierLimitResponse;
import ams.cms.dao.CustomerIDCreationDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdTable;
import ams.cms.util.ProcessWebResponse;

@Repository
public class CustomerIDCreationImpl extends AbstractGenericDao<CustomerIdCreation> implements CustomerIDCreationDao 
{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	private AMSLogger amsLogger = AMSLogger.getInstance(CustomerIDCreationImpl.class);
	
	@Override
	public CustomerIdCreation getSingleAccountKycDetail(CustomerIdCreation customerIdCreation) {
		return null;
	}

	@Override
	public String getCustomerId() {
		
		String customerID = null;
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try 
		{
			
			String year = String.valueOf((LocalDateTime.now().getYear()) % 100);//23
			String dayOfCurrentYearinStr = String.valueOf(LocalDateTime.now().getDayOfYear());//37
			
			StringBuilder julianDayFormatSb = new StringBuilder("");
			
			if (dayOfCurrentYearinStr.length() == 1) {
				julianDayFormatSb.append("00").append(dayOfCurrentYearinStr);
			}
			else if (dayOfCurrentYearinStr.length() == 2) {
				julianDayFormatSb.append("0").append(dayOfCurrentYearinStr);
			}
			else
			{
				julianDayFormatSb.append(dayOfCurrentYearinStr);
			}
			String julianDayFormat = julianDayFormatSb.toString();
			
			String Date = dateFormat.format(new Date());
			   
			return customerID;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return null;
	}

	
	public String getCustid(String year, String julianDate)
	{
		try 
		{
			String sql = "SELECT last_txn_serial_no AS custId "
				+ "from customer_id_table "
				+ "where year = '"+year+"'"
				+ "AND julian_date = '"+julianDate+"'";
			
			List<String> strLst = this.jdbcTemplate.query(sql, new RowMapper<String>() 
			{
			    public String mapRow(ResultSet rs, int rowNum) throws SQLException
			    {
			        return rs.getString(1);
			    }
			});
			
			if (strLst.isEmpty()) 
			{
			    return "";
			} 
			else if (strLst.size() == 1) 
			{ 
			    return strLst.get(0);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int updateCustid(CustomerIdCreation customerIdCreation) {
		
		int count = this.jdbcTemplate.update(
				"INSERT INTO customer_master (cust_id,first_name,last_name,address,country,city,pincode) VALUES (?,?,?,?,?,?,?)",
				new Object[] { 
						customerIdCreation.getStrCustId(), 
						customerIdCreation.getStrFirstName(),
						customerIdCreation.getStrLastName(),
						customerIdCreation.getStrAddress1(),
						customerIdCreation.getStrCountry(),
						customerIdCreation.getStrCity(),
						customerIdCreation.getStrPinCode()
						});
		return count;
	}

	@Override
	public int updateCustIdTable(CustomerIdTable customerIdTable) {
		// TODO Auto-generated method stub
		return 0;
	}

	@SuppressWarnings("unchecked")
	@Override
	public  List<CustomerIdCreation>  getcustomerdetailsbyId(CustomerIdCreation customerIdCreation) {
		String custID = null;
		try {
			try 
			{
				String id = customerIdCreation.getStrCustId();
				
				Criteria criteria = createEntityCriteria();
				criteria.add(Restrictions.eq("strCustId", id));
				
				List<CustomerIdCreation> listData = (List<CustomerIdCreation>) criteria.list();
				if (listData !=null && listData.size() > 0) 
				{
					return listData;
				}
			}
			catch (Exception e) 
			{
				System.out.println("Exception in getAccountInformationListById::"+e);
				e.printStackTrace();
			}
			return null;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public CustomerIdCreation getCustomerIdInfo(CustomerIdCreation customerIdCreation)
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			
			if (customerIdCreation.getStrCustId()!=null && customerIdCreation.getStrCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCustId", customerIdCreation.getStrCustId()));
			}
			if (customerIdCreation.getStrMobileNo()!=null && customerIdCreation.getStrMobileNo().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strMobileNo", customerIdCreation.getStrMobileNo()));
			}
			
			List<CustomerIdCreation> listData = (List<CustomerIdCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData.get(0);
			}
		}
		catch (Exception e) 
		{
			System.out.println("Exception in getCustomerIdInfo::"+e);
			e.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public CustomerIdCreation getCustomerIdInfoByMobile(String mobileNumber) {
		try {
			Criteria criteria = createEntityCriteria();
			criteria.add(Restrictions.eq("strMobileNo", mobileNumber));

			List<CustomerIdCreation> listData = (List<CustomerIdCreation>) criteria.list();
			if (listData != null && listData.size() > 0) {
				return listData.get(0);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CustomerIdCreation> getCustomerAccountInfo(CustomerIdCreation customerIdCreation) {
		try 
		{
			Criteria criteria = createEntityCriteria();
			if (customerIdCreation.getStrCustId()!=null && customerIdCreation.getStrCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCustId", customerIdCreation.getStrCustId()));
			}
			List<CustomerIdCreation> listData = (List<CustomerIdCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) 
		{
			System.out.println("CustomerIDCreationImpl.getCustomerAccountInfo()"+e);
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<CustomerIdCreation> getCustomerAccountDetailsBasedOnCustId(CustomerIdCreation customerIdCreation) 
	{
		try 
		{
			String id = customerIdCreation.getStrCustId();
			
			Criteria criteria = createEntityCriteria();
			if (customerIdCreation.getStrCustId() != null && customerIdCreation.getStrCustId().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("strCustId", customerIdCreation.getStrCustId()));
			}
			if (customerIdCreation.getStrMobileNo() != null && customerIdCreation.getStrMobileNo().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("strMobileNo", customerIdCreation.getStrMobileNo()));
			}
			List<CustomerIdCreation> listData = (List<CustomerIdCreation>) criteria.list();
			
			if (listData !=null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) 
		{
			System.out.println("Exception in getCustomerAccountDetailsBasedOnCustId::"+e);
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int updateCustomerAccountDetails(CustomerIdCreation customerIdCreation) 
	{
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE customer_master "
					+ "SET "
					+ "title = ? ,  "
					+ "first_name = ? , "
					+ "middle_name = ? , "
					+ "last_name = ? , "
					
					+ "gender = ? , "
					+ "dob = ? , "
					+ "email = ? , "
					+ "country_code = ? , "
					+ "mobile_no = ? , " 
					
					+ "phone_no = ? , "
					+ "address = ? , "
					+ "pincode = ? , "
					+ "country = ? , "
					+ "state = ? ,  "
					+ "city = ? "
				
					
					+ "WHERE "
					+ "participant_id = ? and "
					+ "cust_id = ? ",
					new Object[] { 	customerIdCreation.getStrTitle(), 
							        customerIdCreation.getStrFirstName(), 
							        customerIdCreation.getStrMiddleName(), 
							        customerIdCreation.getStrLastName(),
							        
							        customerIdCreation.getStrGender(),
							        customerIdCreation.getStrDOB(),
							        customerIdCreation.getStrEmailID(),
							        customerIdCreation.getStrPhoneCode(),
							        
							        customerIdCreation.getStrMobileNo(),
							        customerIdCreation.getStrPhoneNo(),
							        customerIdCreation.getStrAddress1(),
							        
							        customerIdCreation.getStrPinCode(),
							        
							        customerIdCreation.getStrCountry(),
							        customerIdCreation.getStrState(),
							        customerIdCreation.getStrCity(),									
							        
									customerIdCreation.getStrParticipantID(), 
									customerIdCreation.getStrCustId() 
					                });
				System.out.println("CustomerIDCreationImpl.updateCustomerAccountDetails()"+customerIdCreation); 
			return count;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public String getActiveTier(String strMobileNo) {
		try 
		{
			String activeTier = this.jdbcTemplate.queryForObject("select active_tier from customer_master where mobile_no = ?",String.class,
					new Object[] { strMobileNo });
			amsLogger.writeInfoLog("activeTier::" + activeTier);
			return activeTier;
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateCustomerAccountDetailsBasedOnParameter(CustomerIdCreation customerIdCreation) 
	{
		int count = 0;
		try
		{
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE customer_master SET ");
			
			if (customerIdCreation.getStrActiveTier() != null && customerIdCreation.getStrActiveTier().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("active_tier = ").append("?");
				objectList.add(customerIdCreation.getStrActiveTier());
			}
			if (customerIdCreation.getStrActiveTierDate()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("active_tier_date = ").append("?");
				objectList.add(customerIdCreation.getStrActiveTierDate());
			}
			if (customerIdCreation.getStrTier1Status() != null && customerIdCreation.getStrTier1Status().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier1_status = ").append("?");
				objectList.add(customerIdCreation.getStrTier1Status());
			}
			if (customerIdCreation.getStrTier2Status() != null && customerIdCreation.getStrTier2Status().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier2_status = ").append("?");
				objectList.add(customerIdCreation.getStrTier2Status());
			}
			if (customerIdCreation.getStrTier3Status() != null && customerIdCreation.getStrTier3Status().trim().length() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier3_status = ").append("?");
				objectList.add(customerIdCreation.getStrTier3Status());
			}
			if (customerIdCreation.getStrTier1Date()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier1_date = ").append("?");
				objectList.add(customerIdCreation.getStrTier1Date());
			}
			if (customerIdCreation.getStrTier2Date()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier2_date = ").append("?");
				objectList.add(customerIdCreation.getStrTier2Date());
			}
			if (customerIdCreation.getStrTier3Date()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier3_date = ").append("?");
				objectList.add(customerIdCreation.getStrTier3Date());
			}
			if (customerIdCreation.getStrTier1Time()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier1_time = ").append("?");
				objectList.add(customerIdCreation.getStrTier1Time());
			}
			if (customerIdCreation.getStrTier2Time()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier2_time = ").append("?");
				objectList.add(customerIdCreation.getStrTier2Time());
			}
			if (customerIdCreation.getStrTier3Time()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("tier3_time = ").append("?");
				objectList.add(customerIdCreation.getStrTier3Time());
			}
			
			queryBuilder.append(" WHERE cust_id = ").append("?");
			objectList.add(customerIdCreation.getStrCustId());
			
			Object[] object = objectList.toArray();
			
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}

	//added for pagination
	@Override
	public ProcessWebResponse getCustomerAccountInfoPaginationData(CustomerIdCreation customerIdCreation,
			long pageno, long rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String sql = "SELECT id AS strID, participant_id AS strParticipantID, cust_id AS strCustId, title AS strTitle,"+
						 "first_name AS strFirstName, middle_name AS strMiddleName, last_name AS strLastName, gender AS strGender,"+
						 "dob AS birthDate , email AS strEmailID, mobile_no AS strMobileNo , address AS strAddress1,"+
						 "address2 AS address2, pincode AS strPinCode, city AS strCity, state AS strState, country AS strCountry,"+
						 "country_code AS strPhoneCode, active_tier AS strActiveTier, active_tier_date AS strActiveTierDate,"+
						 "active_tier_time AS strActiveTierTime, tier1_date AS strTier1Date, tier1_time AS strTier1Time, tier1_status AS strTier1Status,"+
						 "tier2_date AS strTier2Date, tier2_time AS strTier2Time, tier2_status AS strTier2Status, tier3_date AS strTier3Date,"+
						 "tier3_time AS strTier3Time , tier3_status AS strTier3Status FROM customer_master order by id desc LIMIT "+pageno+" OFFSET "+rwcount+"";
			

			List<CustomerIdCreation> customerIdCreationList = this.jdbcTemplate.query(sql,
			(RowMapper) new BeanPropertyRowMapper(CustomerIdCreation.class),
	        new Object[] {});
			
			if(customerIdCreationList.size() > 0)
			{
				processWebResponse.setCustomerIdCreationlist(customerIdCreationList);
				processWebResponse.setTotalElementsSize(Double.valueOf(customerIdCreationList.size()));
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("success");
			}
			else
			{
				processWebResponse.setMessage("Data not found");
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("failed");
			}
			return processWebResponse;
		}
		catch (Exception e) 
		{
			System.out.println("CustomerIDCreationImpl.getCustomerAccountInfo()"+e);
			e.printStackTrace();
		}
		return processWebResponse;
	}

		
	@Override
	public List<CustomerIdCreation> getCustomerAccountDetailsBasedAccountNo(CustomerIdCreation customerIdCreation) 
	{
		try 
		{
		/*	StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT tam.account_type AS strAccountType, tam.account_no AS strAccountNo, tam.cust_id AS strCustId, ");
			queryBuilder.append("cm.email AS strEmailID, cm.dob AS birthDate, cm.mobile_no AS strMobileNo, ");
			queryBuilder.append("am.cid AS strCid, am.bid AS strBid, CONCAT_WS(' ', cm.first_name, cm.middle_name, cm.last_name) AS strAccountHolderName, ");
			queryBuilder.append("cm.gender AS strGender, cm.active_tier as strActiveTier, ");
			queryBuilder.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.tier1_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_daily_cum_limit ");
			queryBuilder.append("ELSE NULL END AS dailyAssignCummulativelimit, ");
			queryBuilder.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.available_tier1_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier2' THEN tam.available_tier2_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier3' THEN tam.available_tier3_daily_cum_limit ");
			queryBuilder.append("ELSE NULL END AS availabledailyCummulativelimit, ");
			queryBuilder.append("CASE WHEN cm.active_tier = 'tier1' THEN tam.tier1_cummulative_balance ");
			queryBuilder.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_cummulative_balance ");
			queryBuilder.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_cummulative_balance ");
			queryBuilder.append("ELSE NULL END AS assignCummulativeBalance, ");
			queryBuilder.append("cm.tier1_status AS strTier1Status, cm.tier2_status AS strTier2Status, cm.tier3_status AS strTier3Status, ");
			queryBuilder.append("CONCAT_WS(' ', cm.address, cm.address2, cm.address3) AS address,am.is_instant_account AS strIsInstantAccount, ");
			queryBuilder.append("cm.country_code AS strCountry, cm.city AS strCity, cm.state AS strState, ");
			queryBuilder.append("cm.created_date AS strAccountCreationDate, am.total_outstanding_balance AS strTotalOutstandingBal,");
			queryBuilder.append("am.closing_balance AS strClosingBalance, am.load_count AS strLoadCount, am.Is_linked_with_card AS strIsLinkedwithCard, ");
			queryBuilder.append("am.daily_txn_limit AS strDailyTxnLimit, am.ear_mark_amount AS strEarMarkAmount, ");
			queryBuilder.append("am.pre_cred_amount AS strPreCredAmount FROM tier_account_master AS tam ");
			queryBuilder.append("INNER JOIN customer_master AS cm ON tam.cust_id = cm.cust_id ");
			queryBuilder.append("INNER JOIN account_master AS am ON am.account_number = tam.account_no WHERE am.account_number = '"+customerIdCreation.getStrAccountNumber()+ "'");
			System.out.println(queryBuilder);
		*/	
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ");
			queryBuilder.append("tam.account_type AS strAccountType, ");
			queryBuilder.append("tam.account_no AS strAccountNo, ");
			queryBuilder.append("tam.cust_id AS strCustId, ");
			queryBuilder.append("cm.email AS strEmailID, ");
			queryBuilder.append("cm.dob AS birthDate, ");
			queryBuilder.append("cm.mobile_no AS strMobileNo, ");
			queryBuilder.append("am.cid AS strCid, ");
			queryBuilder.append("am.bid AS strBid, ");
			queryBuilder.append("CONCAT_WS(' ', cm.first_name, cm.middle_name, cm.last_name) AS strAccountHolderName, ");
			queryBuilder.append("cm.gender AS strGender, ");
			queryBuilder.append("cm.active_tier as strActiveTier, ");
			queryBuilder.append("CASE ");
			queryBuilder.append("WHEN cm.active_tier = 'tier1' THEN tam.tier1_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_daily_cum_limit ");
			queryBuilder.append("ELSE NULL ");
			queryBuilder.append("END AS dailyAssignCummulativelimit, ");
			queryBuilder.append("CASE ");
			queryBuilder.append("WHEN cm.active_tier = 'tier1' THEN tam.available_tier1_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier2' THEN tam.available_tier2_daily_cum_limit ");
			queryBuilder.append("WHEN cm.active_tier = 'tier3' THEN tam.available_tier3_daily_cum_limit ");
			queryBuilder.append("ELSE NULL ");
			queryBuilder.append("END AS availabledailyCummulativelimit, ");
			queryBuilder.append("CASE ");
			queryBuilder.append("WHEN cm.active_tier = 'tier1' THEN tam.tier1_cummulative_balance ");
			queryBuilder.append("WHEN cm.active_tier = 'tier2' THEN tam.tier2_cummulative_balance ");
			queryBuilder.append("WHEN cm.active_tier = 'tier3' THEN tam.tier3_cummulative_balance ");
			queryBuilder.append("ELSE NULL ");
			queryBuilder.append("END AS assignCummulativeBalance, ");
			queryBuilder.append("cm.tier1_status AS strTier1Status, ");
			queryBuilder.append("cm.tier2_status AS strTier2Status, ");
			queryBuilder.append("cm.tier3_status AS strTier3Status, ");
			queryBuilder.append("CONCAT_WS(' ', cm.address, cm.address2, cm.address3) AS address, ");
			queryBuilder.append("am.is_instant_account AS strIsInstantAccount, ");
			queryBuilder.append("cm.country_code AS strCountry, ");
			queryBuilder.append("cm.city AS strCity, ");
			queryBuilder.append("cm.state AS strState, ");
			queryBuilder.append("cm.created_date AS strAccountCreationDate, ");
			queryBuilder.append("am.total_outstanding_balance AS strTotalOutstandingBal, ");
			queryBuilder.append("am.closing_balance AS strClosingBalance, ");
			queryBuilder.append("am.load_count AS strLoadCount, ");
			queryBuilder.append("am.Is_linked_with_card AS strIsLinkedwithCard, ");
			queryBuilder.append("am.daily_txn_limit AS strDailyTxnLimit, ");
			queryBuilder.append("am.ear_mark_amount AS strEarMarkAmount, ");
			queryBuilder.append("am.pre_cred_amount AS strPreCredAmount, ");
			queryBuilder.append("CASE cm.active_tier ");
			queryBuilder.append("WHEN 'tier1' THEN CONCAT(DATE_FORMAT(cm.tier1_date, '%Y-%m-%d'), ' ', cm.tier1_time) ");
			queryBuilder.append("WHEN 'tier2' THEN CONCAT(DATE_FORMAT(cm.tier2_date, '%Y-%m-%d'), ' ', cm.tier2_time) ");
			queryBuilder.append("WHEN 'tier3' THEN CONCAT(DATE_FORMAT(cm.tier3_date, '%Y-%m-%d'), ' ', cm.tier3_time) ");
			queryBuilder.append("ELSE cm.created_date ");
			queryBuilder.append("END AS tier_date, ");
			queryBuilder.append("(SELECT JSON_ARRAYAGG(JSON_OBJECT( ");
			queryBuilder.append("'tier_type', attbl.tier_type, ");
			queryBuilder.append("'AssignedDailyLimit', attbl.daily_cumulative_txn_limit, ");
			queryBuilder.append("'AssignedCumulativeBalance', attbl.cumulative_balance_limit, ");
			queryBuilder.append("'created_date', CASE attbl.tier_type ");
			queryBuilder.append("WHEN 'tier1' THEN CONCAT(DATE_FORMAT(cm.tier1_date, '%Y-%m-%d'), ' ', cm.tier1_time) ");
			queryBuilder.append("WHEN 'tier2' THEN CONCAT(DATE_FORMAT(cm.tier2_date, '%Y-%m-%d'), ' ', cm.tier2_time) ");
			queryBuilder.append("WHEN 'tier3' THEN CONCAT(DATE_FORMAT(cm.tier3_date, '%Y-%m-%d'), ' ', cm.tier3_time) ");
			queryBuilder.append("ELSE cm.created_date ");
			queryBuilder.append("END ");
			queryBuilder.append(")) ");
			queryBuilder.append("FROM account_type_tier_based_limit AS attbl ");
			queryBuilder.append("WHERE tam.account_type = attbl.account_type ");
			queryBuilder.append("AND ((cm.active_tier = 'tier3' AND (attbl.tier_type = 'tier2' OR attbl.tier_type = 'tier1')) ");
			queryBuilder.append("OR (cm.active_tier = 'tier2' AND attbl.tier_type = 'tier1') ");
			queryBuilder.append("OR (cm.active_tier = 'tier1' AND attbl.tier_type = 'tier1'))) AS tierDetails ");
			queryBuilder.append("FROM tier_account_master AS tam ");
			queryBuilder.append("INNER JOIN customer_master AS cm ON tam.cust_id = cm.cust_id ");
			queryBuilder.append("INNER JOIN account_master AS am ON am.account_number = tam.account_no "); 
			queryBuilder.append("WHERE am.account_number = '"+customerIdCreation.getStrAccountNumber()+"' ");
			 System.out.println(queryBuilder);
			
		List<CustomerIdCreation> viewAccountDetails =jdbcTemplate.query(queryBuilder.toString(), 
			new BeanPropertyRowMapper<CustomerIdCreation>(CustomerIdCreation.class), new Object[] {});		
			return viewAccountDetails;  				
		} 
		catch (Exception e) 
		{
		e.printStackTrace();
		}
		return null;
	}

	//[For Testing View Previous Tier Limits]
	@Override
	public List<CustomerIdCreation> getViewPreviousTierLimits(CustomerIdCreation customerIdCreation) 
	{
	  try 
	   {
		  StringBuilder queryBuilder = new StringBuilder();
		  queryBuilder.append("SELECT COALESCE( ")
		      .append("(CASE ")
		      .append("WHEN cm.active_tier = 'tier3' THEN ")
		      .append("JSON_ARRAYAGG( ")
		      .append("JSON_OBJECT( ")
		      .append("'tier_type', CASE ")
		      .append("WHEN attbl.tier_type = 'tier1' THEN 'Tier1' ")
		      .append("WHEN attbl.tier_type = 'tier2' THEN 'Tier2' ")
		      .append("ELSE NULL ")
		      .append("END, ")
		      .append("'created_date', CASE ")
		      .append("WHEN attbl.tier_type = 'tier1' THEN CONCAT(DATE_FORMAT(cm.tier1_date, '%Y-%m-%d'), ' ', cm.tier1_time) ")
		      .append("WHEN attbl.tier_type = 'tier2' THEN CONCAT(DATE_FORMAT(cm.tier2_date, '%Y-%m-%d'), ' ', cm.tier2_time) ")
		      .append("ELSE NULL ")
		      .append("END, ")
		      .append("'AssignedDailyLimit', CASE ")
		      .append("WHEN attbl.tier_type = 'tier1' THEN tam.tier1_daily_cum_limit ")
		      .append("WHEN attbl.tier_type = 'tier2' THEN tam.tier2_daily_cum_limit ")
		      .append("ELSE NULL ")
		      .append("END, ")
		      .append("'AssignedCumulativeBalance', CASE ")
		      .append("WHEN attbl.tier_type = 'tier1' THEN tam.tier1_cummulative_balance ")
		      .append("WHEN attbl.tier_type = 'tier2' THEN tam.tier2_cummulative_balance ")
		      .append("ELSE NULL ")
		      .append("END ")
		      .append(") ")
		      .append(") ")
		      .append("WHEN cm.active_tier = 'tier2' THEN ")
		      .append("JSON_ARRAYAGG( ")
		      .append("JSON_OBJECT( ")
		      .append("'tier_type', 'Tier1', ")
		      .append("'created_date', CONCAT(DATE_FORMAT(cm.tier1_date, '%Y-%m-%d'), ' ', cm.tier1_time), ")
		      .append("'AssignedDailyLimit', tam.tier1_daily_cum_limit, ")
		      .append("'AssignedCumulativeBalance', tam.tier1_cummulative_balance ")
		      .append(") ")
		      .append(") ")
		      .append("ELSE NULL ")
		      .append("END), ")
		      .append("JSON_ARRAY() ")
		      .append(") AS tierDetails ")
		      .append("FROM tier_account_master AS tam ")
		      .append("INNER JOIN customer_master AS cm ON tam.cust_id = cm.cust_id ")
		      .append("INNER JOIN account_type_tier_based_limit AS attbl ON tam.account_type = attbl.account_type ")
		      .append("WHERE tam.account_no = '"+customerIdCreation.getStrAccountNumber()+"' ")
		      .append("AND ( ")
		      .append("(cm.active_tier = 'tier3' AND (attbl.tier_type = 'tier2' OR attbl.tier_type = 'tier1')) ")
		      .append("OR (cm.active_tier = 'tier2' AND attbl.tier_type = 'tier1') ")
		      .append(") ")
		      .append("LIMIT 1;");

		  String sqlQuery = queryBuilder.toString();
		
		  List<CustomerIdCreation> previousTierLimits  = jdbcTemplate.query(queryBuilder.toString(),
		  new BeanPropertyRowMapper<CustomerIdCreation>(CustomerIdCreation.class),
		  new Object[]  {});
			
				return previousTierLimits;	
	  }
	catch (Exception e) 
	{
		System.out.println("Exception in getAccountCreditCardTxnWise::"+e);
		e.printStackTrace();
	}
	return null;
   }  
}
