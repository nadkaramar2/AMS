package ams.cms.dao.impl;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.DormantMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.DormantAccountMaster;
import ams.cms.services.impl.DormantAccountResponse;
import ams.cms.util.ProcessWebResponse;

@Repository
public class DormantMasterDaoImpl extends AbstractGenericDao<DormantAccountMaster> implements DormantMasterDao  {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
/*	public DormantAccountMaster getAccountInformantion(DormantAccountMaster dormantAccountMaster) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName  , atm.account_type , atm.description AS description , am.creation_date AS creationDate , am.last_txn_date AS lastTxnDate , ");
			queryBuilder.append("am.closing_balance AS closingBalance , am.dormant_marked_date AS dormantMarkedDate ,am.status FROM account_type_master atm INNER JOIN account_master am ");
			queryBuilder.append("ON atm.account_type = am.account_type WHERE am.account_number =   '"+dormantAccountMaster.getAccountNumber()+"'");
			
			
			
			List<DormantAccountMaster> dormantAccountMasters  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<DormantAccountMaster>(DormantAccountMaster.class), new Object[]  {});
			if (dormantAccountMasters!=null && dormantAccountMasters.size() > 0) 
			{
				return dormantAccountMasters.get(0);
			}	
		} 
		catch (Exception e) {
			
		}
		return null;
	} */
	public DormantAccountMaster getAccountInformantion(DormantAccountMaster dormantAccountMaster) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName , am.account_number AS accountNumber , atm.account_type , atm.description AS description , am.creation_date AS creationDate , am.last_successfull_txn_date AS lastTxnDate , ");
			queryBuilder.append("am.closing_balance AS closingBalance , am.dormant_marked_date AS dormantMarkedDate ,am.status FROM account_type_master atm INNER JOIN account_master am ");
			queryBuilder.append("ON atm.account_type = am.account_type WHERE am.account_number =   '"+dormantAccountMaster.getAccountNumber()+"'");
			List<DormantAccountMaster> dormantAccountMasters  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<DormantAccountMaster>(DormantAccountMaster.class), new Object[]  {});
			if (dormantAccountMasters!=null && dormantAccountMasters.size() > 0)
			{
				return dormantAccountMasters.get(0);
			}	
		}
		catch (Exception e) {
			e.printStackTrace();
	}
		return null;
	}

	@Override
	public int updateDormantAccountMasterByAccountNo(DormantAccountMaster dormantAccountMasterObj) {
		String sqlUpdateQuery = "UPDATE dormant_account_master SET account_dormant_released_date = ? , dormant_released_reason = ? , released_by = ?  "
				+ " WHERE account_number = ? ";
		try {
			
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] 
					{
						
						dormantAccountMasterObj.getAccountDormantReleasedDate(),
						dormantAccountMasterObj.getDormantReleasedReason(), 
						dormantAccountMasterObj.getReleasedBy(),
						dormantAccountMasterObj.getAccountNumber()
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
	public DormantAccountMaster getDormantAccountInformantion(DormantAccountMaster dormantAccountMasterObj) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT dam.id AS id , dam.account_number AS accountNumber ,dam.account_opened_date AS accountOpenedDate ,  dam.account_balance AS accountBalance , dam.account_dormant_released_date ");
			queryBuilder.append("AS accountDormantReleasedDate, dam.dormant_released_reason AS dormantReleasedReason,dam.released_by AS releasedBy");
			queryBuilder.append(" FROM dormant_account_master dam WHERE dam.account_number =   '"+dormantAccountMasterObj.getAccountNumber()+"'");
			
			
			
			List<DormantAccountMaster> dormantAccountMasters  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<DormantAccountMaster>(DormantAccountMaster.class), new Object[]  {});
			if (dormantAccountMasters!=null && dormantAccountMasters.size() > 0) 
			{
				return dormantAccountMasters.get(0);
			}	
		} 
		catch (Exception e) {
			
		}
		return null;
	}

	@Override
	public List<DormantAccountMaster> getDormantStatusByAccountNumber(DormantAccountMaster dormantAccountMaster) {
		List<DormantAccountMaster> dormantAccountMasters = new ArrayList<>();
		try {
			
			StringBuilder queryBuilder = new StringBuilder("SELECT dam.id AS id , dam.account_number AS accountNumber ,dam.account_opened_date AS accountOpenedDate ,  dam.account_balance AS accountBalance , dam.account_dormant_released_date  ");
			queryBuilder.append("AS accountDormantReleasedDate , dam.account_dormant_date AS accountDormantDate , dam.dormant_released_reason AS dormantReleasedReason , dam.released_by AS releasedBy");
			queryBuilder.append(" FROM dormant_account_master dam WHERE dam.account_number =   '"+dormantAccountMaster.getAccountNumber()+"'");
			
			
			
			 dormantAccountMasters  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<DormantAccountMaster>(DormantAccountMaster.class), new Object[]  {});
			if (dormantAccountMasters!=null && dormantAccountMasters.size() > 0) 
			{
				return dormantAccountMasters;
			}	
		} catch (Exception e) {
			
		}
		return dormantAccountMasters;
	}

	@Override
	public ProcessWebResponse getListOfDormanyAccount(String pageno, int offset) {
		List<DormantAccountResponse> dormantAccountList = new ArrayList<>();
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try {
			
			StringBuilder queryBuilder = new StringBuilder("SELECT (SELECT COUNT(*) FROM account_master am   WHERE am.`status`='Dormant' ) AS strTotalCount , am.account_number AS accountNumber , am.creation_date AS accountOpenedDate ,am.dormant_marked_date AS accountDormantDate , ");
			queryBuilder.append("am.cust_id AS custId , am.account_type AS accountType , am.closing_balance AS closingBalance , CONCAT_WS(' ', am.first_name,");
			queryBuilder.append("am.middle_name, am.last_name) AS accountHolderName  FROM account_master am WHERE am.`status`='Dormant'");
			queryBuilder.append("LIMIT "+pageno+" OFFSET "+offset+" ");
			
			
			
			dormantAccountList  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<DormantAccountResponse>(DormantAccountResponse.class), new Object[]  {});
			 if (dormantAccountList.isEmpty()) {
					processResponse.setMessage("Data Not Found");
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
				}
				else {
					processResponse.setCode("S0000");
					processResponse.setMessage("Data successfully Fetch");
					processResponse.setStatus("Success");
					processResponse.setDormantAccountResponses(dormantAccountList);
					processResponse.setTotalElementsSize(dormantAccountList.get(0).getStrTotalCount());
					return processResponse;
				}
		} catch (Exception e) {
			
		}
		return processResponse;
	}

}
