package ams.cms.api.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.api.dao.PreSubAccountMasterDao;
import ams.cms.api.model.PreSubAccountMaster;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.util.ProcessWebResponse;

@Repository
public class PreSubAccountMasterDaoImpl extends AbstractGenericDao<PreSubAccountMaster> implements PreSubAccountMasterDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public String getAccountTypeExist(PreSubAccountMaster preSubAccMaster) {
		try
		{
			String sql = "SELECT account_type FROM pre_sub_account_master WHERE mobile_no  = ? AND account_type = ?";
			String accTypeExist = jdbcTemplate.queryForObject(sql, String.class, 
					new Object[] 
					{ 
						preSubAccMaster.getStrMobileNo(), 
						preSubAccMaster.getStrAccountType() 
					});
			return accTypeExist;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int updateIsAccountNoCreatedField(PreSubAccountMaster preSubAccountMaster)
	{
		try
		{
			StringBuilder updateQuerySb = new StringBuilder("UPDATE pre_sub_account_master ");
			updateQuerySb.append("SET is_account_no_created = ? ");
			updateQuerySb.append("WHERE mobile_no = ? ");
			updateQuerySb.append("AND account_type = ? ");			
			
			return this.jdbcTemplate.update(updateQuerySb.toString(),
					new Object[] 
					{
						preSubAccountMaster.getStrIsAccountNoCreated(),
						preSubAccountMaster.getStrMobileNo(), 
						preSubAccountMaster.getStrAccountType()
					});
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return 0;
	}
	
	
	@Override
	public List<PreSubAccountMaster> getPendingRegCustWithLinkAccount(PreSubAccountMaster preSubAccountMaster) {
		{
			String regPendingCustWithLinkedAcc = ""
					+"SELECT cm.cust_id AS strCustId, pasm.created_date AS strDateOfRegistration, pasm.account_type AS strAccountType, "
					+ "atm.description AS strDescription, DATEDIFF(CURDATE(),created_date) AS ageing "
					+ "From pre_sub_account_master pasm "
					+ "INNER JOIN account_type_master atm "
					+ "INNER JOIN customer_master cm "
					+ "ON atm.account_type = pasm.account_type "
					+ "WHERE created_date BETWEEN ? AND ? AND pasm.is_account_no_created = 'N' ";
			
			List<PreSubAccountMaster> getRegCustWithLinkAccount = jdbcTemplate.query(regPendingCustWithLinkedAcc,
					new BeanPropertyRowMapper<PreSubAccountMaster>(PreSubAccountMaster.class),
					new Object[] { 
							preSubAccountMaster.getFromDate(),
							preSubAccountMaster.getToDate()
							//preSubAccountMaster.getStrIsAccountNoCreated() 
							 
							}
					);
			return getRegCustWithLinkAccount;
		}
	}
	
	@Override
	public ProcessWebResponse getPendingRegCustWithLinkAccountPagination(PreSubAccountMaster preSubAccountMaster,String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			StringBuilder queryBuilder=new StringBuilder(" SELECT (SELECT COUNT(*) from pre_account_master pasm INNER JOIN account_type_master atm ");
			queryBuilder.append("WHERE created_date BETWEEN ? AND ? AND pasm.is_account_no_created = 'N' ");
			queryBuilder.append(") AS strTotalCount,");
			queryBuilder.append(" cm.cust_id AS strCustId, pasm.created_date AS strDateOfRegistration, pasm.account_type AS strAccountType, ");
			queryBuilder.append( "atm.description AS strDescription, DATEDIFF(CURDATE(),created_date) AS ageing ");
			queryBuilder.append("From pre_sub_account_master pasm INNER JOIN account_type_master atm  ");
			queryBuilder.append("INNER JOIN customer_master cm ON atm.account_type = pasm.account_type ");
			queryBuilder.append("WHERE created_date BETWEEN ? AND ? AND pasm.is_account_no_created = 'N' ");
			queryBuilder.append("order by cm.cust_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");

			List<PreSubAccountMaster> getRegCustWithLinkAccount  = jdbcTemplate.query(queryBuilder.toString(),
					new BeanPropertyRowMapper<PreSubAccountMaster>(PreSubAccountMaster.class),
					     new Object[] 
					      {
					    	preSubAccountMaster.getFromDate(),
							preSubAccountMaster.getToDate()
					    		 
					     });
					if (getRegCustWithLinkAccount.isEmpty()) {
						processResponse.setMessage("Data Not Found");
						processResponse.setCode("E0000");
					}
				  else {
					  processResponse.setCode("S0000");
					  processResponse.setPreSubAccountMaster(getRegCustWithLinkAccount);
						processResponse.setTotalElementsSize(getRegCustWithLinkAccount.get(0).getStrTotalCount());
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

	@Override
	public ProcessWebResponse getRegisterLinkedSearchList(String keyword, String fromDate, String toDate, String pageno,int rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sqlQuery = new StringBuilder();
			sqlQuery.append("SELECT ");
			sqlQuery.append("(SELECT COUNT(*) FROM pre_account_master pasm ");
			sqlQuery.append("INNER JOIN account_type_master atm ");
			sqlQuery.append("WHERE cm.cust_id LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR pasm.account_type LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR atm.description LIKE '").append(keyword).append("%' AND pasm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"') AS strTotalCount, ");
			sqlQuery.append("cm.cust_id AS strCustId, ");
			sqlQuery.append("pasm.created_date AS strDateOfRegistration, ");
			sqlQuery.append("pasm.account_type AS strAccountType, ");
			sqlQuery.append("atm.description AS strDescription, ");
			sqlQuery.append("DATEDIFF(CURDATE(), created_date) AS ageing ");
			sqlQuery.append("FROM pre_sub_account_master pasm ");
			sqlQuery.append("INNER JOIN account_type_master atm ");
			sqlQuery.append("INNER JOIN customer_master cm ON atm.account_type = pasm.account_type ");
			sqlQuery.append("WHERE cm.cust_id LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR pasm.account_type LIKE '").append(keyword).append("%' ");
			sqlQuery.append("OR atm.description LIKE '").append(keyword).append("%' AND pasm.created_date BETWEEN '"+fromDate+"' AND '"+toDate+"' ");
			sqlQuery.append("order by atm.txn_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sqlQuery.toString());
		    List<PreSubAccountMaster> registerLinkedSearchlist = this.jdbcTemplate.query(sqlQuery.toString(),
		    new BeanPropertyRowMapper<PreSubAccountMaster>(PreSubAccountMaster.class),
			new Object[] {});
		    if (registerLinkedSearchlist.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setRegisterLinkedSearchlist(registerLinkedSearchlist);
					processResponse.setTotalElementsSize(registerLinkedSearchlist.get(0).getStrTotalCount());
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


