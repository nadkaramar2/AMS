package ams.cms.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.dao.AccountTypeMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountTypeMaster;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@Repository
public class AccountTypeMasterDaoImpl extends AbstractGenericDao<AccountTypeMaster> implements AccountTypeMasterDao
{	
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountTypeMasterDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@SuppressWarnings("unchecked")
	@Override
	public AccountTypeMaster getAccountTypeObject(AccountTypeMaster accountTypeMster)
	{
		try
		{
			Criteria criteria = createEntityCriteria();
			
			if (accountTypeMster.getStrParticipantId()!=null && accountTypeMster.getStrParticipantId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantId", accountTypeMster.getStrParticipantId()));
			}
			if (accountTypeMster.getStrAccountType()!=null && accountTypeMster.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", accountTypeMster.getStrAccountType()));
			}
			
			//criteria.add(Restrictions.eq("strParticipantId", accountTypeMster.getStrParticipantId()));
			//criteria.add(Restrictions.eq("strAccountType", accountTypeMster.getStrAccountType()));
			System.out.println(criteria);
			List<AccountTypeMaster> accountTypelist = (List<AccountTypeMaster>) criteria.list();
			if (accountTypelist !=null && accountTypelist.size() > 0) 
			{
				return accountTypelist.get(0);
			}
		}
		catch (Exception e) 
		{
			System.out.println("Exception in getAccountInformationListByTypes::"+e);
			e.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("deprecation")
	@Override
	public List<AccountTypeMaster> getNonCreditAccounTypeObject(AccountTypeMaster accountTypeMster) 
	{
		try 
		{
			String sql = "SELECT account_type AS strAccountType, description AS strDescription "
					+ "FROM account_type_master "
					+ "WHERE is_credit_type = 'N'";
			List<AccountTypeMaster> accountTypeMasterList = this.jdbcTemplate.query(sql,
					new Object[] {},
					(RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class));
			System.out.println("getNonCreditAccounTypeObject::::" + accountTypeMasterList);
			
			return accountTypeMasterList;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public int updateLastAccountNumber(AccountTypeMaster accountTypeMster)
	{
		try 
		{
			int count = 0;
			count = this.jdbcTemplate.update("UPDATE account_type_master "
					+ "SET last_account_number = ? " + "WHERE participant_id = ? and account_type = ?",
					new Object[] { accountTypeMster.getStrLastAccNumber(), 
							accountTypeMster.getStrParticipantId(), 
							accountTypeMster.getStrAccountType() });
			
			System.out.println("count::[" + count + "]");
			return count;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}	       
		return 0;
	}
	
	@Override
	@SuppressWarnings("deprecation")
	public String getLastAccounNumberBasedOnAccountType(String accountType) {
		try {

			String lastAccNumber = this.jdbcTemplate.queryForObject("select last_account_number from account_type_master"
					+ " where account_type = ?",
					new Object[] { accountType }, String.class);
			System.out.println("ConfigurationDaoImpl.getAccounNumberBasedOnAccountType()" + lastAccNumber);
			System.out.println("lastAccNumber::" + lastAccNumber);
			return lastAccNumber;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return accountType;

	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<AccountTypeMaster> getAccountTypeMastersByParticipantWise(AccountTypeMaster accountTypeMster) 
	{
		try
		{
			Criteria criteria = createEntityCriteria();
			criteria.add(Restrictions.eq("strParticipantId", accountTypeMster.getStrParticipantId()));
			
			List<AccountTypeMaster> accountTypelist = (List<AccountTypeMaster>) criteria.list();
			if (accountTypelist !=null && accountTypelist.size() > 0) 
			{
				return accountTypelist;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public boolean isAccounTypeAlreadyExist(AccountTypeMaster accountTypeMster)
	{
		try
		{
			String sql = "SELECT count(*) FROM account_type_master WHERE account_type = ?";
			int count = jdbcTemplate.queryForObject(sql, Integer.class, new Object[] { accountTypeMster.getStrAccountType() });
			if(count > 0)
			{
				return true;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	//Abhishek T-Start
	@Override
	public List<AccountTypeMaster> getYCreditAccounTypeObject(AccountTypeMaster accountTypeMaster) {
		try 
		{
			String sql = "SELECT account_type AS strAccountType, description AS strDescription FROM account_type_master WHERE is_credit_type = 'Y'";
			List<AccountTypeMaster> accountTypeMasterList = this.jdbcTemplate.query(sql, (RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class), new Object[] {});
			System.out.println("getYCreditAccounTypeObject::::" + accountTypeMasterList);
			
			return accountTypeMasterList;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	//Abhishek T-End
	
	@SuppressWarnings("deprecation")
	@Override
	public List<AccountTypeMaster> getCreditAccounTypeObject(AccountTypeMaster accountTypeMaster) {
		try 
		{
			String sql = "SELECT account_type AS strAccountType, description AS strDescription "
					+ "FROM account_type_master "
					+ "WHERE is_credit_type = ? ";
			List<AccountTypeMaster> accountTypeMasterList = this.jdbcTemplate.query(sql,
					new Object[] {accountTypeMaster.getStrIsCreditType()},
					(RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class));
			System.out.println("getCreditAccounTypeObject::::" + accountTypeMasterList);
			
			return accountTypeMasterList;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public int updateIsRevolvingCreditFromMcc(AccountTypeMaster accountTypeMaster) {
		try 
		{
			int count = this.jdbcTemplate.update(
					"UPDATE account_type_master SET is_revolving_credit = 'N' "
					+ "WHERE " + "account_type = ?",
					new Object[] 
					{ 
						accountTypeMaster.getStrAccountType()
							
					});
			return count;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public int updateIsRevolvingCredit(AccountTypeMaster accountTypeMaster) {
		try 
		{
			int count = this.jdbcTemplate.update(
					"UPDATE account_type_master SET is_revolving_credit = 'Y' "
					+ "WHERE " + "account_type = ?",
					new Object[] 
					{ 
						accountTypeMaster.getStrAccountType()
							
					});
			return count;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	
	@SuppressWarnings("deprecation")
	@Override
	public String getisRevolingCredit(String accountType) {
		try {

			String is_revolving_credit = this.jdbcTemplate.queryForObject("select is_revolving_credit from account_type_master where account_type = ?",
					new Object[] { accountType }, String.class);
			System.out.println("is_revolving_credit::" + is_revolving_credit);
			return is_revolving_credit;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	//created by ankit
	@Override
	public List<AccountTypeMaster> getAccountDescription(AccountTypeMaster accountTypeMaster) {
		try {

			List<AccountTypeMaster> query = this.jdbcTemplate.query("select description as strDescription from account_type_master where account_type = ?",
					(RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class),
					new Object[] { accountTypeMaster.getStrAccountType() });
			
			return query;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	//created by ankit
	//created by ankit on 18-04-2023
	@Override
	public List<AccountTypeMaster> getOnlyAccountStatus(AccountTypeMaster accountTypeMaster) {
		try {

			List<AccountTypeMaster> query = this.jdbcTemplate.query("select status as strStatus from account_type_master"
					+ " where account_type = ?",
					(RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class),
					new Object[] { accountTypeMaster.getStrAccountType() });
			
			return query;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	//created by ankit on 18-04-2023

	
	//created by ankit on 19-04-2023
	@Override
	public List<AccountTypeMaster> getGLAccountNoAndType(AccountTypeMaster accountTypeMaster) {
		try {

			List<AccountTypeMaster> query = this.jdbcTemplate.query(
					"select gl_account_type as strGLAccountType,"
					+ " gl_account_no as strGLAccountNumber"
					+ " from account_type_master"
					+ " where account_type = ?",
					(RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class),
					new Object[] { accountTypeMaster.getStrAccountType() });
			return query;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	//created by ankit on 19-04-2023

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public AccountTypeMaster getGLAccTypeAccNoOnAccType(AccountTypeMaster accountTypeMaster) {
		try
		{
	        List<AccountTypeMaster> accountTypeMasters = this.jdbcTemplate.query(
					"SELECT gl_account_type AS strGLAccountType , gl_account_no AS strGLAccountNumber "
					+ "FROM account_type_master "
					+ "WHERE account_type = ? ",
					(RowMapper) new BeanPropertyRowMapper(AccountTypeMaster.class),
					new Object[] 
					{
						accountTypeMaster.getStrAccountType()
					}
					);
					
	        if(accountTypeMasters!=null && accountTypeMasters.size() > 0)
	        {
	        	accountTypeMaster = accountTypeMasters.get(0);
	        }
	        return accountTypeMaster;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
     return null;
  }
	
	@Override
	public boolean isGLAccountTypeAlreadyExist(AccountTypeMaster accountTypeMaster) {
		try
		{
			String sql = "SELECT COUNT(gl_account_no) AS strGLAccountNumber FROM account_type_master atm "
					+" WHERE atm.gl_account_type = ? AND atm.gl_account_no = ? ";
			int count = jdbcTemplate.queryForObject(sql, Integer.class, new Object[] {accountTypeMaster.getStrGLAccountType(), accountTypeMaster.getStrGLAccountNumber() });
		  if(count > 0)
		  {
			  return true;
		  }
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AccountTypeMaster> getAccountTypeMasterDetailsBasedOnAccountType(AccountTypeMaster accountTypeMaster) {
		try 
		{
			String accountType = accountTypeMaster.getStrAccountType();
			String accNoc = accountTypeMaster.getStrLastAccNumber();
			
			Criteria criteria = createEntityCriteria();
			if (accountTypeMaster.getStrAccountType() != null && accountTypeMaster.getStrAccountType().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("strAccountType", accountTypeMaster.getStrAccountType()));
			}
			if (accountTypeMaster.getStrLastAccNumber() != null && accountTypeMaster.getStrLastAccNumber().trim().length() > 0) 
			{
				criteria.add(Restrictions.eq("strLastAccNumber", accountTypeMaster.getStrLastAccNumber()));
			}
			List<AccountTypeMaster> listData = (List<AccountTypeMaster>) criteria.list();
			
			if (listData !=null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) 
		{
			System.out.println("AccountTypeMasterDaoImpl.getAccountTypeMasterDetailsBasedOnAccountType()"+e);
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public int updateAccountTypeDetails(AccountTypeMaster accountTypeMaster) {
		try {
			int count = this.jdbcTemplate.update("UPDATE account_type_master "
											+ "SET "
											+ "status = ? , "
											+ "tax_type = ? , "
											+ "tax_value = ? "
											+ "WHERE "
											+ "participant_id = ? and "
											+ "account_type = ? ",
											new Object[] {
													accountTypeMaster.getStrStatus(),
													accountTypeMaster.getStrTaxType(),
													accountTypeMaster.getStrTaxVal(),
													accountTypeMaster.getStrParticipantId(),
													accountTypeMaster.getStrAccountType()
											});
					System.out.println("AccountTypeMasterDaoImpl.updateAccountTypeDetails()"+accountTypeMaster);
					return count;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	
	@Override
	public void updateNubanSerialNumberByAccountType(AccountTypeMaster accountTypeMaster) 
	{
		try 
		{
			String sql = "UPDATE account_type_master SET nuban_serial_number = ? WHERE account_type = ?";
			int update = jdbcTemplate.update(sql, 
					new Object[] {accountTypeMaster.getStrNubanSerialNumber(),
							accountTypeMaster.getStrAccountType()}
			);
			//return update;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	//added by ankit
	@Override
	public ResponseEntity<Object> getAccountTypePaginationDataRepo(long pageno, long rwcount) {
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{	
			long pagn = 1;
			if (rwcount == 0) {
				rwcount = 10;
			}	
			pagn = (pageno * rwcount) - rwcount;	
			StringBuilder selectQuerySb = new StringBuilder("SELECT atm.id AS strID, atm.participant_id AS strParticipantId, atm.account_type AS strAccountType, atm.description AS strDescription,");
			selectQuerySb.append("atm.account_number_length AS strAccNumLength, atm.account_number_start_digit AS strAccNumStartDigit,atm.status AS strStatus");
			selectQuerySb.append(" FROM account_type_master atm order by atm.id desc LIMIT "+pagn+", "+rwcount+"");
			List<AccountTypeMaster> accountTypeMasters = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class), 
					new Object[] {}
			);
			if (accountTypeMasters.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(processResponse);
			}
			else {
				processResponse.setCode("S0000");
				return ResponseEntity.status(HttpStatus.OK).body(accountTypeMasters);
			}
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			processResponse.setMessage("Internal Server Error");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(processResponse);
		}
		
	}

	@Override
	public List<AccountTypeMaster> getAccountTypeMastersByParticipantWisePaginationData(
			AccountTypeMaster accountTypeMaster, long pageno, long rwcount) {
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{	
			long pagn = 1;
			if (rwcount == 0) {
				rwcount = 10;
			}	
			pagn = (pageno * rwcount) - rwcount;	
			StringBuilder selectQuerySb = new StringBuilder("SELECT atm.id AS strID, atm.participant_id AS strParticipantId, atm.account_type AS strAccountType, atm.description AS strDescription,");
			selectQuerySb.append("atm.creation_date AS creationDate, atm.is_allow_wallet AS strIsAllowWallet, atm.dormancy_periods_in_days AS strDormancyPeriodsInDays,");
			selectQuerySb.append("atm.gl_account_type AS strGLAccountType, atm.tax_type AS strTaxType, atm.tax_value AS strTaxVal,");
			selectQuerySb.append("atm.status AS strStatus, atm.account_type_code AS strAccountTypeCode");
			selectQuerySb.append(" FROM account_type_master atm  WHERE atm.participant_id = ? order by atm.id desc LIMIT "+pagn+", "+rwcount+"");
			List<AccountTypeMaster> accountTypeMasters = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class), 
					new Object[] {
							accountTypeMaster.getStrParticipantId()
					}
			);
			if (!accountTypeMasters.isEmpty()) {
				return accountTypeMasters;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean isCreditAccounType(AccountTypeMaster accountTypeMster) 
	{
		try
		{
			String sql = "SELECT COUNT(*) AS cnt FROM account_type_master atm WHERE atm.account_type = ? AND atm.account_type_category = 'C'";
			int count = jdbcTemplate.queryForObject(sql, Integer.class, 
			new Object[] 
			{ 
				accountTypeMster.getStrAccountType()
			});
			return count > 0;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return false;
	}
	
	@Override
	public ProcessWebResponse getAccountTypeMastersByParticipantWisePaginationData(AccountTypeMaster accountTypeMaster,String pageno,int rwcount) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			 StringBuilder statementQuery=new StringBuilder(" SELECT (SELECT COUNT(*) from account_type_master  ) AS strTotalCount,");
			 statementQuery.append("atm.id AS strID, atm.participant_id AS strParticipantId, atm.account_type AS strAccountType, atm.description AS strDescription,");
			 statementQuery.append("atm.creation_date AS creationDate, atm.is_allow_wallet AS strIsAllowWallet, atm.dormancy_periods_in_days AS strDormancyPeriodsInDays,");
			 statementQuery.append("atm.gl_account_type AS strGLAccountType, atm.tax_type AS strTaxType, atm.tax_value AS strTaxVal,");
			 statementQuery.append("atm.status AS strStatus, atm.account_type_code AS strAccountTypeCode");
			 statementQuery.append(" FROM account_type_master atm  WHERE atm.participant_id = ? ");
			 statementQuery.append("order by atm.id  desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			 
			 System.out.println("statmentquery......."+statementQuery);
			List<AccountTypeMaster> accountTypeMasters = this.jdbcTemplate.query(statementQuery.toString(), 
					(RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class), 
					new Object[] {
							accountTypeMaster.getStrParticipantId()
					}
			);
			 if (accountTypeMasters.isEmpty()) {
				 processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
				}
				else {
					processResponse.setCode("S0000");
					processResponse.setAccountTypeMasters(accountTypeMasters);
					processResponse.setTotalElementsSize(accountTypeMasters.get(0).getStrTotalCount());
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
	public ProcessWebResponse getAccountTypePaginationDataRepo(String pageno, int rwcount) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			StringBuilder selectQuerySb=new StringBuilder(" SELECT (SELECT COUNT(*) from account_type_master ) AS strTotalCount,");	
			selectQuerySb.append("atm.id AS strID, atm.participant_id AS strParticipantId, atm.account_type AS strAccountType, atm.description AS strDescription,");
			selectQuerySb.append("atm.account_number_length AS strAccNumLength, atm.account_number_start_digit AS strAccNumStartDigit,atm.status AS strStatus");
			selectQuerySb.append(" FROM account_type_master atm order by atm.id desc LIMIT "+pageno+" OFFSET "+rwcount+"");
			List<AccountTypeMaster> accountTypeMasters = this.jdbcTemplate.query(selectQuerySb.toString(), (RowMapper<AccountTypeMaster>) new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class), 
					new Object[] {}
			);
			System.out.println("........."+selectQuerySb);
			if (accountTypeMasters.isEmpty()) {
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
			}
			else {
				processResponse.setAccountTypeMaster2(accountTypeMasters);
				processResponse.setTotalElementsSize(accountTypeMasters.get(0).getStrTotalCount());
				processResponse.setCode("S0000");
				return processResponse;
			}
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			processResponse.setMessage("Internal Server Error");
			
		}
		return processResponse;
	}

	@Override
	public ProcessWebResponse getAccountTypeSearchList(String keyword, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try
		  {
			StringBuilder sb = new StringBuilder();
			sb.append("SELECT ");
			sb.append("(SELECT COUNT(*) FROM account_type_master atm ");
			sb.append("WHERE atm.account_type LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.description LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.account_number_length LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.account_number_start_digit LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.status LIKE '%");
			sb.append(keyword);
			sb.append("%' )AS strTotalCount,");
			sb.append("atm.account_type AS strAccountType,");
			sb.append("atm.description AS strDescription,");
			sb.append("atm.account_number_length AS strAccNumLength,");
			sb.append("atm.account_number_start_digit AS strAccNumStartDigit,");
			sb.append("atm.status AS strStatus");
			sb.append(" FROM account_type_master atm ");
			sb.append("WHERE atm.account_type LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.description LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.account_number_length LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.account_number_start_digit LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("OR atm.status LIKE '%");
			sb.append(keyword);
			sb.append("%' ");
			sb.append("ORDER BY atm.account_type desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
		    System.out.println(sb.toString());
		    List<AccountTypeMaster> viewAccountTypeSearch = this.jdbcTemplate.query(sb.toString(),
		    new BeanPropertyRowMapper<AccountTypeMaster>(AccountTypeMaster.class),
			new Object[] {});
		    if (viewAccountTypeSearch.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
					processResponse.setViewAccountTypeSearch(viewAccountTypeSearch);
					processResponse.setTotalElementsSize(viewAccountTypeSearch.get(0).getStrTotalCount());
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
