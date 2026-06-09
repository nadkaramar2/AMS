package ams.cms.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.DormantToActiveDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.DormantToActiveMaster;
import ams.cms.utility.Data;

@Repository
public class DormantToActiveDaoImpl extends AbstractGenericDao<DormantToActiveMaster> implements DormantToActiveDao
{

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<DormantToActiveMaster> getPendingCheckerUserList(DormantToActiveMaster dormantToActiveMaster) 
	{
		List<DormantToActiveMaster> checkerPendingList = new ArrayList<>();
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT request_date AS requestDate ,request_time AS requestTime, ");
			queryBuilder.append("account_number AS accountNumber , account_type AS accountType , ");
			queryBuilder.append("dormant_marked_date AS dormantMarkedDate , request_raised_by AS requestRaisedBy , ");
			queryBuilder.append("reason_for_active AS reasonForActive FROM dormant_to_active ");
			queryBuilder.append("WHERE status = 'Pending' ");
			 checkerPendingList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<DormantToActiveMaster>(DormantToActiveMaster.class),
			     new Object[]  { 
			    		});
			if (checkerPendingList!=null && checkerPendingList.size() > 0) 
			{
				return checkerPendingList;
			}	
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return checkerPendingList;
	}

	@Override
	public DormantToActiveMaster findDormantToActiveRequest(DormantToActiveMaster dormantToActiveMaster) {
		try {
			Criteria criteria = createEntityCriteria();
			if (dormantToActiveMaster.getAccountNumber()!= null
					&& dormantToActiveMaster.getAccountNumber().trim().length() > 0) {
				criteria.add(Restrictions.eq("accountNumber", dormantToActiveMaster.getAccountNumber()));
			}
			

			List<DormantToActiveMaster> dormantToActiveMasters = (List<DormantToActiveMaster>) criteria.list();
			if (dormantToActiveMasters != null && dormantToActiveMasters.size() > 0) {
				return dormantToActiveMasters.get(0);
			}
		} catch (Exception e) {
		
		}

		return null;
	}

	@Override
	public int updateDormantToActiveByAccountNumber(DormantToActiveMaster dormantToActiveMaster) {
		String sqlUpdateQuery = "UPDATE dormant_to_active SET request_authorised_by = ? , request_authorised_date = ? , request_authorised_time = ? , request_authorised_reason = ? , status = ? "
				+ " WHERE account_number = ? ";
		try {
			
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] 
					{
						dormantToActiveMaster.getRequestAuthorisedBy(),
						dormantToActiveMaster.getRequestAuthorisedDate(),
						dormantToActiveMaster.getRequestAuthorisedTime(), 
						dormantToActiveMaster.getRequestAuthorisedReason(),
						dormantToActiveMaster.getStatus(),
						dormantToActiveMaster.getAccountNumber()
					});
			
			System.out.println(sqlUpdateQuery);
			return count;

		} catch (Exception e) {
			e.printStackTrace();
		System.out.println(e.getMessage().toString());	
		}
		return 0;

	}

	@Override
	public int updateDormantToActiveByAccountNumberForReject(DormantToActiveMaster dormantToActiveMaster) {
		String sqlUpdateQuery = "UPDATE dormant_to_active SET request_rejected_by = ? , request_rejected_date = ? , request_rejected_time = ? , request_rejected_reason = ? , status = ?  "
				+ " WHERE account_number = ? ";
		try {
			
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] 
					{
						dormantToActiveMaster.getRequestRejectedBy(),
						dormantToActiveMaster.getRequestRejectedDate(),
						dormantToActiveMaster.getRequestRejectedTime(),
						dormantToActiveMaster.getRequestAuthorisedReason(),
						dormantToActiveMaster.getStatus(),
						dormantToActiveMaster.getAccountNumber()
					});
			
			System.out.println(sqlUpdateQuery);
			return count;

		} catch (Exception e) {
			e.printStackTrace();
		System.out.println(e.getMessage().toString());	
		}
		return 0;

	}

	

	@Override
	public List<DormantToActiveMaster> getDormantAuthorizedList(DormantToActiveMaster dormantToActiveMaster) {
		List<DormantToActiveMaster> checkerPendingList = new ArrayList<>();
		try 
		
		{
			
			StringBuilder queryBuilder = new StringBuilder("SELECT dta.account_number AS accountNumber , dta.request_date AS requestDate , dta.request_time AS requestTime");
			queryBuilder.append(", dta.account_type AS accountType , dta.dormant_marked_date AS dormantMarkedDate , dta.request_raised_by AS requestRaisedBy ,");
			queryBuilder.append("dta.reason_for_active AS reasonForActive , dta.request_authorised_by AS requestAuthorisedBy ,");
			queryBuilder.append("dta.request_authorised_date AS requestAuthorisedDate , dta.request_authorised_time AS requestAuthorisedTime , ");
			queryBuilder.append("dta.request_authorised_reason AS requestAuthorisedReason , dta.`status` AS status ");
			queryBuilder.append("FROM dormant_to_active dta WHERE dta.`status` = 'Authorized'");
			queryBuilder.append("And dta.request_authorised_date BETWEEN '"+dormantToActiveMaster.getFromDate()+" 00:00:00'    ");
			queryBuilder.append("And '"+dormantToActiveMaster.getToDate()+" 23:59:59' ORDER BY dta.request_authorised_date DESC    ");
			
			 checkerPendingList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<DormantToActiveMaster>(DormantToActiveMaster.class),
			     new Object[]  { 
			    		});
			if (checkerPendingList!=null && checkerPendingList.size() > 0) 
			{
				return checkerPendingList;
			}	
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return checkerPendingList;
	}

	@Override
	public List<DormantToActiveMaster> getDormantRejectedList(DormantToActiveMaster dormantToActiveMaster) {
		List<DormantToActiveMaster> checkerPendingList = new ArrayList<>();
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT dta.account_number AS accountNumber , dta.request_date AS requestDate , dta.request_time AS requestTime");
			queryBuilder.append(", dta.account_type AS accountType , dta.dormant_marked_date AS dormantMarkedDate , dta.request_raised_by AS requestRaisedBy ,");
			queryBuilder.append("dta.reason_for_active AS reasonForActive , dta.request_rejected_by AS requestRejectedBy,");
			queryBuilder.append("dta.request_rejected_date AS requestRejectedDate , dta.request_rejected_time AS requestRejectedTime , ");
			queryBuilder.append("dta.request_rejected_reason AS requestAuthorisedReason , dta.`status` AS status ");
			queryBuilder.append("FROM dormant_to_active dta WHERE dta.`status` = 'Reject'");
			queryBuilder.append("And dta.request_rejected_date BETWEEN '"+dormantToActiveMaster.getFromDate()+" 00:00:00'    ");
			queryBuilder.append("And '"+dormantToActiveMaster.getToDate()+" 23:59:59' ORDER BY dta.request_rejected_date DESC    ");
			
			 checkerPendingList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<DormantToActiveMaster>(DormantToActiveMaster.class),
			     new Object[]  { 
			    		});
			if (checkerPendingList!=null && checkerPendingList.size() > 0) 
			{
				return checkerPendingList;
			}	
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return checkerPendingList;
	}

	

}
