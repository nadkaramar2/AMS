package ams.cms.dao.impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.api.model.AccountMaster;
import ams.cms.api.model.AccountTxnBalanceRequest;
import ams.cms.api.model.UserTransactionModel;
import ams.cms.api.response.CustomerByAccountResponse;
import ams.cms.dao.AccountMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.AccountCreation;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.AccountMasterResponse;
import ams.cms.utility.Utils;

@Repository
public class AccountMasterDaoImpl extends AbstractGenericDao<AccountCreation> implements AccountMasterDao
{
	private AMSLogger amsLogger = AMSLogger.getInstance(AccountMasterDaoImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@SuppressWarnings("unchecked")
	@Override
	public AccountCreation getAccountInformation(AccountCreation accountCreation) 
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			if (accountCreation.getStrParticipantID()!=null && accountCreation.getStrParticipantID().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantID", accountCreation.getStrParticipantID()));
			}
			if (accountCreation.getStrAccountType()!=null && accountCreation.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
			}
			if (accountCreation.getStrAccountNumber()!=null && accountCreation.getStrAccountNumber().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountNumber", accountCreation.getStrAccountNumber()));
			}
			if (accountCreation.getStrMobileNo()!=null && accountCreation.getStrMobileNo().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strMobileNo", accountCreation.getStrMobileNo()));
			}
			if (accountCreation.getStrCustId()!=null && accountCreation.getStrCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCustId", accountCreation.getStrCustId()));
			}
			
			List<AccountCreation> listData = (List<AccountCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData.get(0);
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<AccountCreation> getAccountInformationList(AccountCreation accountCreation) 
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			if (accountCreation.getStrParticipantID()!=null && accountCreation.getStrParticipantID().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantID", accountCreation.getStrParticipantID()));
			}
			if (accountCreation.getStrAccountType()!=null && accountCreation.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
			}
			if (accountCreation.getStrAccountNumber()!=null && accountCreation.getStrAccountNumber().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountNumber", accountCreation.getStrAccountNumber()));
			}
			if (accountCreation.getStrCustId()!=null && accountCreation.getStrCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCustId", accountCreation.getStrCustId()));
			}
			
			List<AccountCreation> listData = (List<AccountCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<AccountCreation> getAccountInformationListById(String id)
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			criteria.add(Restrictions.eq("strID", id));
			
			List<AccountCreation> listData = (List<AccountCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<AccountCreation> getAccountInformationListByTypes(AccountCreation accountCreation)
	{
		try
		{
			Criteria criteria = createEntityCriteria();
			
			if (accountCreation.getStrParticipantID()!=null && accountCreation.getStrParticipantID().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantID", accountCreation.getStrParticipantID()));
			}
			if (accountCreation.getStrIsInstantAccount()!=null && accountCreation.getStrIsInstantAccount().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strIsInstantAccount", accountCreation.getStrIsInstantAccount()));
			}
			if (accountCreation.getStrAccountType()!=null && accountCreation.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
			}
			if (accountCreation.getStrMobileNo()!=null && accountCreation.getStrMobileNo().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strMobileNo", accountCreation.getStrMobileNo()));
			}
			if (accountCreation.getStrCustId()!=null && accountCreation.getStrCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCustId", accountCreation.getStrCustId()));
			}
			if (accountCreation.getStrAccountType() !=null && accountCreation.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
			}
			if (accountCreation.getStrAccountNumber()!=null && accountCreation.getStrAccountNumber().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountNumber", accountCreation.getStrAccountNumber()));
			}
			
			List<AccountCreation> listData = (List<AccountCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData;
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public int updateAccountCreationFromInstanceAccount(AccountCreation accountCreation) 
	{
		try
		{
			long mobileNo = Long.parseLong( ((accountCreation.getStrMobileNo() != null && accountCreation.getStrMobileNo().length() > 0) ? accountCreation.getStrMobileNo() :  "0") );
			long phoneNo = Long.parseLong( ((accountCreation.getStrPhoneNo() != null && accountCreation.getStrPhoneNo().length() > 0 ) ?  accountCreation.getStrPhoneNo() : "0") );
			
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "title = ?, "
					+ "first_name = ?, "
					+ "middle_name = ?, "
					+ "last_name = ?, "
					+ "gender = ? , "
					+ "dob = ? , "
					
					+ "email = ?, "
					+ "mobile_no = ?, "
					+ "address1 = ?,  "
					+ "address2 = ?,  "
					+ "address3 = ?,  "
					+ "pincode = ?,  "
					
					+ "phone_no = ?,  "
					+ "is_instant_account = ?, "					
					+ "city = ?, "
					+ "state = ?, "
					+ "country = ?, "
					+ "opening_balance = ?, "
					
					+ "credit_limit_category = ?, "
					+ "available_credit_limit = ?, "
					+ "closing_balance = ?, "
					+ "load_count = ?, "
					+ "available_daily_limit = ?, "
					+ "available_monthly_limit = ?, "
					
					+ "available_yearly_limit = ?, "					
					+ "status = ?, "
					+ "created_by = ?"
					+ "	WHERE "
					/* + "id = ? and " */
					+ "account_type = ? and "
					+ "account_number = ?",
					new Object[] { accountCreation.getStrTitle(), 
									accountCreation.getStrFirstName(), 
									accountCreation.getStrMiddleName(),
									accountCreation.getStrLastName(), 
									accountCreation.getStrGender(), 
									
									accountCreation.getStrDOB(), 
									accountCreation.getStrEmailID(), 
									mobileNo, 
									accountCreation.getStrAddress1(), 
									accountCreation.getStrAddress2(),
									
									accountCreation.getStrAddress3(), 
									accountCreation.getStrPinCode(), 
									phoneNo, 
									"N", 
									accountCreation.getStrCity(),
									
									accountCreation.getStrState(),
									accountCreation.getStrCountry(),
									accountCreation.getStrOpeningBalance(),
									accountCreation.getStrCreditLimitCategory(),
									accountCreation.getStrAvailableCreditLimit(),
									
									accountCreation.getStrClosingBalance(),
									accountCreation.getStrLoadCount(),
									accountCreation.getStrAvailableDailyLimit(),
									accountCreation.getStrAvailableMonthlyLimit(),
									accountCreation.getStrAvailableYearlyLimit(),
									
									"Active", 
									accountCreation.getStrCreatedBy(),
									/* accountCreation.getStrID(), */
									accountCreation.getStrAccountType(), 
									accountCreation.getStrAccountNumber()
									});
			amsLogger.writeInfoLog("count" + count);
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public int updateAccountCreation(AccountCreation accountCreation)
	{
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "address1 = ?,  "
					+ "address2 = ?, "
					+ "address3 = ?, "
					+ "pincode = ?, "
					
					+ "city = ?, "
					+ "state = ?, "
					+ "country = ?, "					
					+ "status = ?, "
					
					+ "created_by = ? "					
					+ "WHERE "
					+ "id = ? and "
					+ "participant_id = ? and "
					+ "account_type = ? and "
					+ "account_number = ?",
					new Object[] { 	accountCreation.getStrAddress1(), 
									accountCreation.getStrAddress2(), 
									accountCreation.getStrAddress3(), 
									accountCreation.getStrPinCode(),
									
									accountCreation.getStrCity(),									
									accountCreation.getStrState(),
									accountCreation.getStrCountry(),									
									"Active", 
									
									accountCreation.getStrCreatedBy(),
									accountCreation.getStrID(), 
									accountCreation.getStrParticipantID(), 
									accountCreation.getStrAccountType(), 
									accountCreation.getStrAccountNumber() });
			amsLogger.writeInfoLog("ConfigurationDaoImpl.updateAccountCreation()" + accountCreation);
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public int[] batchEntryOfInstanAccount(List<AccountCreation> accountCreationlist)
	{
		int[] batchResponse = null;
		try
		{
			return this.jdbcTemplate.batchUpdate("INSERT INTO account_master "
					+ "(participant_id, account_type, account_number, first_name, is_instant_account, "
					//+ "opening_balance, credit_limit_category, credit_limit_amount, available_credit_limit, tax_type) "
					//+ "opening_balance, credit_limit_category, available_credit_limit, tax_type) "
					+ "opening_balance, credit_limit_category, available_credit_limit) "
					//+ "values(?,?,?,?,?,?,?,?,?)", new BatchPreparedStatementSetter()
					+ "values(?,?,?,?,?,?,?,?)", new BatchPreparedStatementSetter() 
					{
						@Override
						public void setValues(PreparedStatement psmt, int i) throws SQLException 
						{
							psmt.setString(1, accountCreationlist.get(i).getStrParticipantID());
							psmt.setString(2, accountCreationlist.get(i).getStrAccountType());
							psmt.setString(3, accountCreationlist.get(i).getStrAccountNumber());
							psmt.setString(4, accountCreationlist.get(i).getStrFirstName());
							psmt.setString(5, "Y");
							psmt.setBigDecimal(6, accountCreationlist.get(i).getStrOpeningBalance());
							psmt.setString(7, accountCreationlist.get(i).getStrCreditLimitCategory());
							//psmt.setBi(8, accountCreationlist.get(i).getStrCreditLimitAmount());
							psmt.setBigDecimal(8, accountCreationlist.get(i).getStrAvailableCreditLimit());
							//psmt.setString(9, accountCreationlist.get(i).getStrTaxType());
						}
						
						@Override
						public int getBatchSize() {
							return accountCreationlist.size();
						}
					});
		}
		catch (Exception e) {
			amsLogger.writeInfoLog("Exception in batchEntryOfInstanAccount::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}
	
	@Override
	public String getAvailableBalanceBasedOnAccountTypeAndNumber(AccountCreation accountCreation) 
	{
		try 
		{
			String sql = "SELECT closing_balance as strClosingBalance FROM account_master where account_type = ? AND account_number = ?";
			String closingBalance = this.jdbcTemplate.queryForObject(
					sql,
					String.class,
					new Object[]
					{
						accountCreation.getStrAccountType(), 
						accountCreation.getStrAccountNumber() 
					}
					);
			return closingBalance;
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public int updateBalanceRelatedData(AccountCreation accountCreation)
	{
		String sqlUpdateQuery = "UPDATE account_master "
				+ "SET opening_balance = ?, "
				+ "closing_balance = ?, "
				+ "load_count = ? "
				+ "where account_type = ? AND account_number = ?";
		try {
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[]
				{ 
					accountCreation.getStrOpeningBalance(), 
					accountCreation.getStrClosingBalance(),
					accountCreation.getStrLoadCount(), 
					accountCreation.getStrAccountType(), 
					accountCreation.getStrAccountNumber() 
				}
			);
			return count;
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public List<AccountCreation> getAccountIssueData(AccountCreation accountCreation) 
	{
		String cardLinkedAccountIssueSearch = ""
				+ "SELECT id AS strID, account_type AS strAccountType, account_number AS strAccountNumber, "
				+ "title AS strTitle, first_name AS strFirstName, middle_name AS strMiddleName, "
				+ "last_name AS strLastName, gender AS strGender, dob AS strDOB, "
				+ "address1 AS strAddress1, address2 AS strAddress2, address3 AS strAddress3, pincode AS strPinCode, "
				+ "mobile_no AS strMobileNo, phone_no AS strPhoneNo, email AS strEmailID, "
				+ "city AS strCity, state AS strState, country AS strCountry, created_by AS strCreatedBy, "
				+ "status AS strStatus, is_instant_account As strIsInstantAccount "
				+ "from account_master WHERE Is_linked_with_card = ? ";
		List<AccountCreation> getAccountIssueData = jdbcTemplate.query(
				cardLinkedAccountIssueSearch,
				new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
				new Object[] { accountCreation.getStrIsLinkedwithCard()}
				//new Object[] { accountCreation.getStrIslinkedWithCard()}
				);

		return getAccountIssueData;
	}

	@SuppressWarnings("unchecked")
	@Override
	public AccountCreation getOutstandingAccount(AccountCreation accountCreation)
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			
			if (accountCreation.getStrAccountNumber()!=null && accountCreation.getStrAccountNumber().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountNumber", accountCreation.getStrAccountNumber()));
			}
			if (accountCreation.getStrCreditLimitCategory()!=null && accountCreation.getStrCreditLimitCategory().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCreditLimitCategory", accountCreation.getStrCreditLimitCategory()));
			}
			
			List<AccountCreation> listData = (List<AccountCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData.get(0);
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
    
	@Override
	public List<AccountCreation> getAccountProfilelist(AccountCreation accountCreation) 
	{
		try {
			  String statementQuery = "SELECT ams.participant_id AS strParticipantID,ams.account_type AS strAccountType,"
					+ "ams.account_number AS strAccountNumber,ams.title AS strTitle,ams.first_name AS strFirstName, "
					+ "ams.middle_name AS strMiddleName,ams.last_name AS strLastName,ams.email AS strEmailID, "
					+ "ams.mobile_no AS strMobileNo,ams.address1 AS strAddress1,ams.address2 AS strAddress2, "
					+ "ams.address3 AS strAddress3,ams.pincode AS strPinCode,ams.city AS strCity,ams.state AS strState, "
					+ "ams.creation_date AS strDateOfCreation,pams.account_issue_date AS strAccountIssueDate, "
					+ "pams.last_login_date AS strLastloginDate FROM account_master AS ams "
					+ "INNER JOIN pre_account_master AS pams ON ams.mobile_no=pams.mobile_no "
			        + "WHERE ams.account_number= ? AND ams.account_type = ? ";
			  List<AccountCreation> getAccountProfileData = jdbcTemplate.query( statementQuery,
						new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
						new Object[] { 
								
								
								accountCreation.getStrAccountNumber(),
								accountCreation.getStrAccountType(), 
						}
						);
		
		       return getAccountProfileData;
	   }
	catch (Exception e) 
	{
		amsLogger.writeInfoLog("Exception in updateAccountStatementlist::"+e);
		amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
	}
	return null;
	}
	
	@SuppressWarnings({ "unchecked"})
	@Override
	public List<AccountCreation> getCreditCardBalancelist(AccountCreation accountCreation) 
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			if(accountCreation.getStrAccountNumber() != null && accountCreation.getStrAccountNumber().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("strAccountNumber",accountCreation.getStrAccountNumber()));
			}
			if(accountCreation.getStrAccountType() != null && accountCreation.getStrAccountType().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("strAccountType",accountCreation.getStrAccountType()));
			}
				
		
			List<AccountCreation>creditcardBalanceData= (List<AccountCreation>) criteria.list();
			if (creditcardBalanceData !=null && creditcardBalanceData.size() > 0) 
			{
				return creditcardBalanceData;
			}
		} 
		catch (Exception e) 
		{
			amsLogger.writeInfoLog("Exception in getAccountCreditcardBalance::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}

		return null;
}
	@SuppressWarnings({ "unchecked"})
	@Override
	public List<AccountCreation> getCreditCardInterestlist(AccountCreation accountCreation) {
		try 
		{
			Criteria criteria = createEntityCriteria();
			if(accountCreation.getStrAccountNumber() != null && accountCreation.getStrAccountNumber().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("strAccountNumber",accountCreation.getStrAccountNumber()));
			}
			if(accountCreation.getStrAccountType() != null && accountCreation.getStrAccountType().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("strAccountType",accountCreation.getStrAccountType()));
			}
				
		
			List<AccountCreation>creditcardInterestData= (List<AccountCreation>) criteria.list();
			if (creditcardInterestData !=null && creditcardInterestData.size() > 0) 
			{
				return creditcardInterestData;
			}
		} 
		catch (Exception e) 
		{
			amsLogger.writeInfoLog("Exception in getAccountCreditcardBalance::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<AccountCreation> getAccountBalanceView(AccountCreation accountCreation) {
		try 
		{
			Criteria criteria = createEntityCriteria();
			if(accountCreation.getStrAccountNumber() != null && accountCreation.getStrAccountNumber().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("strAccountNumber",accountCreation.getStrAccountNumber()));
			}
			if(accountCreation.getStrAccountType() != null && accountCreation.getStrAccountType().trim().length() > 0) 
			{
			   criteria.add(Restrictions.eq("strAccountType",accountCreation.getStrAccountType()));
			}
			
			List<AccountCreation> accountBalancelist= (List<AccountCreation>) criteria.list();
			if (accountBalancelist !=null && accountBalancelist.size() > 0) 
			{
				return accountBalancelist;
			}
		} 
		catch (Exception e) 
		{
			amsLogger.writeInfoLog("Exception in getAccountCreditcardBalance::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}

		return null;	
	}

	@Override
	public List<AccountCreation> getAccountClosingBalance(AccountTxnBalanceRequest accountTxnBalanceRequest) {
		
		try 
		{
		   String statementQuery = "SELECT closing_balance AS strClosingBalance " 
		   		+"FROM account_master where account_number =? ";
            
			
			List<AccountCreation> accountTxnlist  = jdbcTemplate.query(statementQuery,
					new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[] 
			{ 
					accountTxnBalanceRequest.getStrAccountNumber()
			});
			return accountTxnlist;
		}
	catch (Exception e) 
	{
		amsLogger.writeInfoLog("Exception in AccountTransactionlist::"+e);
		amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
	}
	return null;
	}

	@Override
	public int updateAccountAfterLinkedCard(AccountCreation accountCreation) 
	{
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "Is_linked_with_card = ? "										
					+ "WHERE "
					+ "account_type = ? and "
					+ "account_number = ?",
					new Object[] 
					{ 	
						//accountCreation.getStrIslinkedWithCard(),
						accountCreation.getStrIsLinkedwithCard(),
						accountCreation.getStrAccountType(), 
						accountCreation.getStrAccountNumber() 
					});
			amsLogger.writeInfoLog("Count updateAccountAfterLinkedCard()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;	
	}
	
	@Override
	public int updateLastLoginDate(AccountCreation accountCreation) 
	{
		
		String statementQuery="UPDATE pre_account_master SET last_login_date = ? WHERE mobile_no = ?";
		try 
		{
			int count = this.jdbcTemplate.update(statementQuery,
					new Object[] { 	 new Timestamp(System.currentTimeMillis()), accountCreation.getStrMobileNo() });
			amsLogger.writeInfoLog("ConfigurationDaoImpl.updateAccountCreation()" + accountCreation);
			return count;
			
		} catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public boolean isAccountAlreadyExist(AccountCreation accountCreation) 
	{
		try
		{
			String sql = "SELECT count(*) FROM account_master WHERE account_type = ? and account_number = ?";
			int count = jdbcTemplate.queryForObject(sql, Integer.class, 
					new Object[] 
					{ 
						accountCreation.getStrAccountType(), 
						accountCreation.getStrAccountNumber() 
					});
			return count > 0;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return false;
	}
	@Override
	public List<ams.cms.scheduler.model.AccountWiseInterestMaster> getCreditAccountWiseInterestList(ams.cms.scheduler.model.AccountWiseInterestMaster accountWiseInterestMaster) 
	{
		try {
			String statementQuery = "SELECT mcc_code AS strMcc,transaction_amount AS strTransactionAmount,"
					+"calculated_interest AS strCalculatInterest,interest_calculated_date AS strInterestCalculateDate " 
					+"FROM interest_account_wise WHERE account_type = '"+accountWiseInterestMaster.getStrAccountType()+"' "  
					+"AND account_number = '"+accountWiseInterestMaster.getStrAccountNumber()+"' " ;

			List<ams.cms.scheduler.model.AccountWiseInterestMaster> carditcardInterestWise = jdbcTemplate.query(statementQuery,
					new BeanPropertyRowMapper<ams.cms.scheduler.model.AccountWiseInterestMaster>(ams.cms.scheduler.model.AccountWiseInterestMaster.class),
					new Object[] { 
							   //accountWiseInterestMaster.getStrAccountNumber(),
							   //accountWiseInterestMaster.getStrAccountType()
							
			                 });
			return carditcardInterestWise;
		} catch (Exception e) {
			amsLogger.writeInfoLog("Exception in AccountTransactionlist::" + e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public boolean isCustomerAccountAlreadyConfigured(AccountCreation accountCreation) 
	{
		try 
		{
			String sql = "SELECT account_number AS strAccountNumber from account_master where cust_id = '"+accountCreation.getStrCustId()+"'"
				+ "AND account_type = '"+accountCreation.getStrAccountType()+"'";
			
			List<String> strLst = this.jdbcTemplate.query(sql, new RowMapper<String>() 
			{
			    public String mapRow(ResultSet rs, int rowNum) throws SQLException
			    {
			        return rs.getString(1);
			    }
			});
			
			if (strLst.size() > 0) 
			{ 
			    return true;
			}
		}
		catch(Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return false;
	}
	
	@Override
	public AccountMaster getAccountDetails(AccountMaster accountMaster) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT am.id AS strID, CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, am.status AS strStatus, am.account_number AS strAccountNumber, atym.account_type_category AS strAccountTypeCategory, am.first_name AS strFirstName, ");
			queryBuilder.append("email AS strEmailID, am.middle_name AS strMiddleName, am.last_name AS strLastName, atym.allow_load_cash AS strAllowLoadCash, am.load_count AS strLoadCount, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount, am.account_type AS strAccountType,");
			queryBuilder.append("am.closing_balance AS strClosingBalance, atym.category_type AS strAccountCategory, atym.gl_account_type AS strGLAccountType from account_master am INNER JOIN account_type_master atym ");
			queryBuilder.append("ON am.account_type = atym.account_type ");
			queryBuilder.append("WHERE am.account_number = '"+accountMaster.getStrAccountNumber()+"'");
			
			if (accountMaster.getStrAccountType()!=null && accountMaster.getStrAccountType().trim().length() > 0)
			{
				queryBuilder.append("  and am.account_type = '"+accountMaster.getStrAccountType()+"'");
			}
			
			List<AccountMaster> accountMasters  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class),
			     new Object[]  {});
			
			if (accountMasters!=null && accountMasters.size() > 0) 
			{
				return accountMasters.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateAccountMasterFields(AccountMaster accountMaster) 
	{
		int count = 0;
		try
		{
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE account_master SET ");
			
			if (accountMaster.getStrClosingBalance() != null && accountMaster.getStrClosingBalance().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("closing_balance = ").append("?");
				objectList.add(accountMaster.getStrClosingBalance());
			}
			if (accountMaster.getStrAvailableCreditLimit() != null && accountMaster.getStrAvailableCreditLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_credit_limit = ").append("?");
				objectList.add(accountMaster.getStrAvailableCreditLimit());
			}
			if (accountMaster.getStrTotalOutstandingBal() != null && accountMaster.getStrTotalOutstandingBal().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_outstanding_balance = ").append("?");
				objectList.add(accountMaster.getStrTotalOutstandingBal());
			}
			if (accountMaster.getStrAvailableGracePeriod() != null && accountMaster.getStrAvailableGracePeriod().intValue() > 0 )
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_available_grace_period = ").append("?");
				objectList.add(accountMaster.getStrAvailableGracePeriod());
			}
			if(accountMaster.getPayementDueDate()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("payement_due_date = ").append("?");
				objectList.add(accountMaster.getPayementDueDate());
			}
			if (accountMaster.getGracePeriodStartDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("grace_period_start_date = ").append("?");
				objectList.add(accountMaster.getGracePeriodStartDate());
			}
			
			if (accountMaster.getStrAvailableDailyLimit()!=null && accountMaster.getStrAvailableDailyLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_daily_limit = ").append("?");
				objectList.add(accountMaster.getStrAvailableDailyLimit());
			}
			if (accountMaster.getStrAvailableMonthlyLimit()!=null && accountMaster.getStrAvailableMonthlyLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_monthly_limit = ").append("?");
				objectList.add(accountMaster.getStrAvailableMonthlyLimit());
			}
			if (accountMaster.getStrAvailableYearlyLimit()!=null && accountMaster.getStrAvailableYearlyLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_yearly_limit = ").append("?");
				objectList.add(accountMaster.getStrAvailableYearlyLimit());
			}
			
			queryBuilder.append(" WHERE account_number = ").append("?");
			
			//queryBuilder.append(" AND  cust_id = ").append("?");
			
			objectList.add(accountMaster.getStrAccountNumber());
			
			//objectList.add(accountMaster.getStrCustId());
			
			Object[] object = objectList.toArray();
			
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}

	@Override
	public AccountCreation viewAccountMasterDetails(AccountCreation accountCreation) 
	{
		try 
		{
		   StringBuilder statementQuery = new StringBuilder("SELECT am.status as strStatus, atm.status AS strAccounTypeStatus, atm.account_type_category AS accountCategoryType,");
		   statementQuery.append("closing_balance as strClosingBalance, credit_limit_amount as strCreditLimitAmount, ");
		   statementQuery.append("atm.is_revolving_credit AS strRevolvingCredit,am.account_number As strAccountNumber,am.account_type AS strAccountType, ");
		   statementQuery.append("credit_limit_category as strCreditLimitCategory, available_credit_limit as strAvailableCreditLimit, ");
		   statementQuery.append("available_daily_limit as strAvailableDailyLimit, available_monthly_limit as strAvailableMonthlyLimit, ");
		   statementQuery.append("available_yearly_limit as strAvailableYearlyLimit, total_outstanding_balance as strTotalOutstandingBal ");
		   statementQuery.append("from account_master am inner JOIN account_type_master atm ON am.account_type = atm.account_type ");
		   statementQuery.append("where account_number = ? ");
		   
		   
			List<AccountCreation> accountTxnlist  = jdbcTemplate.query(statementQuery.toString(),
					new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[] 
			{ 
				accountCreation.getStrAccountNumber()
			});
			if(accountTxnlist != null && accountTxnlist.size() > 0)
			{
				return accountTxnlist.get(0);
			}
			
		}
		catch (Exception e) 
		{
			amsLogger.writeInfoLog("Exception in AccountTransactionlist::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateBalnceLimitValues(AccountCreation accountCreation) {
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "closing_balance = ? "
					+ "WHERE account_number = ? ",
					new Object[] 
					{ 	
						accountCreation.getStrClosingBalance(),
						accountCreation.getStrAccountNumber() 
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;	
	}

	@Override
	public AccountCreation getSenderAccountInformation(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT am.id AS strID, am.account_number AS strAccountNumber, am.status as strStatus, atm.status AS strAccounTypeStatus, ");
			queryBuilder.append("am.account_type AS strAccountType, am.closing_balance AS strClosingBalance, email AS strEmailID, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("atm.account_type_category AS accountCategoryType, atm.is_revolving_credit AS strIsRevolvingCredit, ");
			queryBuilder.append("rccm.grace_period_in_days AS revolvingGracePeriodInDays, CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,");
			queryBuilder.append("am.available_credit_limit AS strAvailableCreditLimit, am.available_daily_limit AS strAvailableDailyLimit, ");
			queryBuilder.append("am.available_monthly_limit AS strAvailableMonthlyLimit, am.available_yearly_limit AS strAvailableYearlyLimit, ");
			queryBuilder.append("am.total_outstanding_balance AS strTotalOutstandingBal, rccm.billing_cycle_date AS strBillingCycleDate, atm.gl_account_type AS strGLAccountType ");
			queryBuilder.append("FROM account_master AS am ");
			queryBuilder.append("INNER JOIN account_type_master atm ON am.account_type = atm.account_type ");
			queryBuilder.append("LEFT JOIN revolving_credit_card_master rccm ON rccm.account_type = am.account_type ");
			queryBuilder.append("WHERE am.account_number = '"+accountCreation.getStrAccountNumber()+"' AND am.cust_id = '"+accountCreation.getStrCustId()+"'");
			
			amsLogger.writeInfoLog("getSenderAccountInformation:: query=["+queryBuilder.toString()+"]");
			
			List<AccountCreation> accountCreations  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[]  {});
			
			if (accountCreations!=null && accountCreations.size() > 0) 
			{
				return accountCreations.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	/*
	@SuppressWarnings("unchecked")
	@Override
	public AccountCreation getRecipientAccountInformation(AccountCreation accountCreation) 
	{
		try 
		{
			Criteria criteria = createEntityCriteria();
			if (accountCreation.getStrParticipantID()!=null && accountCreation.getStrParticipantID().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantID", accountCreation.getStrParticipantID()));
			}
			if (accountCreation.getStrAccountType()!=null && accountCreation.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
			}
			if (accountCreation.getStrAccountNumber()!=null && accountCreation.getStrAccountNumber().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountNumber", accountCreation.getStrAccountNumber()));
			}
			if (accountCreation.getStrMobileNo()!=null && accountCreation.getStrMobileNo().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strMobileNo", accountCreation.getStrMobileNo()));
			}
			if (accountCreation.getStrCustId()!=null && accountCreation.getStrCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCustId", accountCreation.getStrCustId()));
			}
			
			List<AccountCreation> listData = (List<AccountCreation>) criteria.list();
			if (listData !=null && listData.size() > 0) 
			{
				return listData.get(0);
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeInfoLog("Exception in getAccountInformation::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	*/
	
	public AccountCreation getRecipientAccountInformation(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT am.id AS strID, am.account_number AS strAccountNumber, am.status as strStatus, atm.status AS strAccounTypeStatus, ");
			queryBuilder.append("am.cust_id AS strCustId, am.account_type AS strAccountType, am.closing_balance AS strClosingBalance, ");
			queryBuilder.append("atm.account_type_category AS accountCategoryType, atm.is_revolving_credit AS strIsRevolvingCredit, ");
			queryBuilder.append("rccm.grace_period_in_days AS revolvingGracePeriodInDays, email AS strEmailID, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("am.available_credit_limit AS strAvailableCreditLimit, am.available_daily_limit AS strAvailableDailyLimit, ");
			queryBuilder.append("am.available_monthly_limit AS strAvailableMonthlyLimit, am.available_yearly_limit AS strAvailableYearlyLimit, ");
			queryBuilder.append("am.total_outstanding_balance AS strTotalOutstandingBal, rccm.billing_cycle_date AS strBillingCycleDate, ");
			queryBuilder.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, atm.gl_account_type AS strGLAccountType ");
			queryBuilder.append("FROM account_master AS am ");
			queryBuilder.append("INNER JOIN account_type_master atm ON am.account_type = atm.account_type ");
			queryBuilder.append("LEFT JOIN revolving_credit_card_master rccm ON rccm.account_type = am.account_type ");
			queryBuilder.append("WHERE am.account_number = '"+accountCreation.getStrAccountNumber()+"' AND am.cust_id = (SELECT cust_id FROM account_master sbam WHERE sbam.account_number = '"+accountCreation.getStrAccountNumber()+"')");
			
			amsLogger.writeInfoLog("getSenderAccountInformationWithoutCustId:: query=["+queryBuilder.toString()+"]");
			
			List<AccountCreation> accountCreations  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[]  {});
			
			if (accountCreations!=null && accountCreations.size() > 0) 
			{
				return accountCreations.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	

	@Override
	public List<AccountCreation> getSignInDataFromApp(AccountCreation accountCreation)
	{
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder("SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,");
			selectQuerySb.append("am.cust_id AS strCustId, am.mobile_no AS strMobileNo,am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			selectQuerySb.append("am.account_number AS strAccountNumber, am.account_type AS strAccountType,");
			selectQuerySb.append("am.qr_code_image_url AS qrCodeImageUrl, atm.account_type_category AS accountCategoryType,");
			selectQuerySb.append("am.closing_balance AS availableBalance, am.qr_code_file_path AS qrCodeImagePath ");
			selectQuerySb.append("FROM account_master am INNER JOIN account_type_master atm ");
			selectQuerySb.append("ON am.account_type = atm.account_type WHERE am.mobile_no = ?");
			selectQuerySb.append(" AND am.cust_id = ?");
			
			List<AccountCreation> signInDatalist = jdbcTemplate.query(selectQuerySb.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[] 
			{
				accountCreation.getStrMobileNo(), accountCreation.getStrCustId()
			}
			);
			return signInDatalist;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public List<AccountCreation> getUpdatedAccountsListForApp(AccountCreation accountCreation)
	{
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder("SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,");
			selectQuerySb.append("am.cust_id AS strCustId, am.mobile_no AS strMobileNo,am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			selectQuerySb.append("am.account_number AS strAccountNumber, am.account_type AS strAccountType,");
			selectQuerySb.append("am.qr_code_image_url AS qrCodeImageUrl, atm.account_type_category AS accountCategoryType,");
			selectQuerySb.append("am.closing_balance AS availableBalance, am.qr_code_file_path AS qrCodeImagePath ");
			selectQuerySb.append("FROM account_master am INNER JOIN account_type_master atm ");
			selectQuerySb.append("ON am.account_type = atm.account_type WHERE am.cust_id = ?");
			
			List<AccountCreation> updatedAccountsList = jdbcTemplate.query(selectQuerySb.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[] 
			{
				accountCreation.getStrCustId()
			}
			);
			return updatedAccountsList;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public int updateAccountMasterFieldsBasedOnQuery(String updateQuery) 
	{
		try 
		{
			int count = this.jdbcTemplate.update(updateQuery, new Object[]{});
			amsLogger.writeInfoLog("Count of updateAccountMasterFieldsBasedOnQuery:::" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public int updateCreditLimitValues(AccountCreation accountCreation) {
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "available_credit_limit = ? "
					+ "WHERE account_number = ? ",
					new Object[] 
					{ 	
						accountCreation.getStrAvailableCreditLimit(),
						accountCreation.getStrAccountNumber() 
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;	
	}
	
	@Override
	public int updateLimitValues(AccountCreation accountCreation) {
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "available_daily_limit = ?, "
					+ "available_monthly_limit = ?, "
					+ "available_yearly_limit = ? "
					+ "WHERE account_number = ? ",
					new Object[] 
					{ 	
						accountCreation.getStrAvailableDailyLimit(),
						accountCreation.getStrAvailableMonthlyLimit(),
						accountCreation.getStrAvailableYearlyLimit(),
						accountCreation.getStrAccountNumber() 
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;	
	}

	@Override
	public AccountCreation updategracePeriodDate(AccountCreation accountCreation) {
		try 
		{
			amsLogger.writeInfoLog("accountCreation.getGracePeriodStartDate()"+accountCreation.getStrGracePeriodStartDate());
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "grace_period_start_date = ?, total_available_grace_period = ?,  payement_due_date = ? "
					+ "WHERE account_number = ? ",
					new Object[] 
					{ 	
						accountCreation.getStrGracePeriodStartDate(),
						accountCreation.getStrAvailableGracePeriod(),
						accountCreation.getPayementDueDate(),
						accountCreation.getStrAccountNumber() 
					});
			amsLogger.writeInfoLog("DAte::::::"+accountCreation.getStrGracePeriodStartDate());
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateTotalOutstanding(AccountCreation accountCreation) {
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "total_outstanding_balance = ? "
					+ "WHERE account_number = ? ",
					new Object[] 
					{ 	
						accountCreation.getStrTotalOutstandingBal(),
						accountCreation.getStrAccountNumber() 
					});
			amsLogger.writeInfoLog("Count updateTotalOutstanding()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public int updateAccountBalance(AccountCreation accountCreation)
	{
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "closing_balance = ?, load_count = ? "
					+ "WHERE account_number = ? AND account_type = ?",
					new Object[] 
					{ 	
						accountCreation.getStrClosingBalance(),
						accountCreation.getStrLoadCount(),
						accountCreation.getStrAccountNumber(),
						accountCreation.getStrAccountType()
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public int updateAccountCreationFields(AccountCreation accountCreation) 
	{
		int count = 0;
		try
		{
			List<Object> objectList = new ArrayList<Object>();
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE account_master SET ");
			
			if (accountCreation.getStrClosingBalance() != null && accountCreation.getStrClosingBalance().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("closing_balance = ").append("?");
				objectList.add(accountCreation.getStrClosingBalance());
			}
			if (accountCreation.getStrAvailableCreditLimit() != null && accountCreation.getStrAvailableCreditLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_credit_limit = ").append("?");
				objectList.add(accountCreation.getStrAvailableCreditLimit());
			}
			if (accountCreation.getStrTotalOutstandingBal() != null && accountCreation.getStrTotalOutstandingBal().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_outstanding_balance = ").append("?");
				objectList.add(accountCreation.getStrTotalOutstandingBal());
			}
			if (accountCreation.getStrAvailableGracePeriod() != null && accountCreation.getStrAvailableGracePeriod().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("total_available_grace_period = ").append("?");
				objectList.add(accountCreation.getStrAvailableGracePeriod());
			}
			if (accountCreation.getGracePeriodStartDate() != null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("grace_period_start_date = ").append("?");
				objectList.add(accountCreation.getGracePeriodStartDate());
			}			
			if (accountCreation.getStrAvailableDailyLimit()!=null && accountCreation.getStrAvailableDailyLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_daily_limit = ").append("?");
				objectList.add(accountCreation.getStrAvailableDailyLimit());
			}
			if (accountCreation.getStrAvailableMonthlyLimit()!=null && accountCreation.getStrAvailableMonthlyLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_monthly_limit = ").append("?");
				objectList.add(accountCreation.getStrAvailableMonthlyLimit());
			}
			if (accountCreation.getStrAvailableYearlyLimit()!=null && accountCreation.getStrAvailableYearlyLimit().doubleValue() > 0)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("available_yearly_limit = ").append("?");
				objectList.add(accountCreation.getStrAvailableYearlyLimit());
			}
			if (accountCreation.getStrEarMarkAmount()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("ear_mark_amount = ").append("?");
				objectList.add(accountCreation.getStrEarMarkAmount());
			}
			if (accountCreation.getStrPreCredAmount()!=null)
			{
				if (queryBuilder.toString().indexOf("?") != -1)
				{
					queryBuilder.append(",");
				}
				queryBuilder.append("pre_cred_amount = ").append("?");
				objectList.add(accountCreation.getStrPreCredAmount());
			}
			
			queryBuilder.append(" WHERE account_number = ").append("?");
			
			//queryBuilder.append(" AND  cust_id = ").append("?");
			
			objectList.add(accountCreation.getStrAccountNumber());
			
			//objectList.add(accountCreation.getStrCustId());
			
			Object[] object = objectList.toArray();
			
			count = this.jdbcTemplate.update(queryBuilder.toString(), object);
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}

	@Override
	public AccountCreation getSenderAccountInformationWithoutCustId(AccountCreation accountCreation)
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT am.id AS strID, am.account_number AS strAccountNumber, am.status as strStatus, atm.status AS strAccounTypeStatus, ");
			queryBuilder.append("am.cust_id AS strCustId, am.account_type AS strAccountType, am.closing_balance AS strClosingBalance, ");
			queryBuilder.append("atm.account_type_category AS accountCategoryType, atm.is_revolving_credit AS strIsRevolvingCredit, ");
			queryBuilder.append("rccm.grace_period_in_days AS revolvingGracePeriodInDays, email AS strEmailID, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("am.available_credit_limit AS strAvailableCreditLimit, am.available_daily_limit AS strAvailableDailyLimit, ");
			queryBuilder.append("am.available_monthly_limit AS strAvailableMonthlyLimit, am.available_yearly_limit AS strAvailableYearlyLimit, ");
			queryBuilder.append("am.total_outstanding_balance AS strTotalOutstandingBal, rccm.billing_cycle_date AS strBillingCycleDate, ");
			queryBuilder.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, atm.gl_account_type AS strGLAccountType ");
			queryBuilder.append("FROM account_master AS am ");
			queryBuilder.append("INNER JOIN account_type_master atm ON am.account_type = atm.account_type ");
			queryBuilder.append("LEFT JOIN revolving_credit_card_master rccm ON rccm.account_type = am.account_type ");
			queryBuilder.append("WHERE am.account_number = '"+accountCreation.getStrAccountNumber()+"' AND am.cust_id = (SELECT cust_id FROM account_master sbam WHERE sbam.account_number = '"+accountCreation.getStrAccountNumber()+"')");
			
			amsLogger.writeInfoLog("getSenderAccountInformationWithoutCustId:: query=["+queryBuilder.toString()+"]");
			
			List<AccountCreation> accountCreations  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[]  {});
			
			if (accountCreations!=null && accountCreations.size() > 0) 
			{
				return accountCreations.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public AccountCreation getRecipientAccountInformationWithoutCustId(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT DISTINCT am.id AS strID, am.account_number AS strAccountNumber, am.status as strStatus, atm.status AS strAccounTypeStatus, ");
			queryBuilder.append("am.cust_id AS strCustId, am.account_type AS strAccountType, am.closing_balance AS strClosingBalance, ");
			queryBuilder.append("atm.account_type_category AS accountCategoryType, atm.is_revolving_credit AS strIsRevolvingCredit, ");
			queryBuilder.append("rccm.grace_period_in_days AS revolvingGracePeriodInDays, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("am.available_credit_limit AS strAvailableCreditLimit, am.available_daily_limit AS strAvailableDailyLimit, ");
			queryBuilder.append("am.available_monthly_limit AS strAvailableMonthlyLimit, am.available_yearly_limit AS strAvailableYearlyLimit, ");
			queryBuilder.append("am.total_outstanding_balance AS strTotalOutstandingBal, rccm.billing_cycle_date AS strBillingCycleDate, ");
			queryBuilder.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, atm.gl_account_type AS strGLAccountType ");
			queryBuilder.append("FROM account_master AS am ");
			queryBuilder.append("INNER JOIN account_type_master atm ON am.account_type = atm.account_type ");
			queryBuilder.append("LEFT JOIN revolving_credit_card_master rccm ON rccm.account_type = am.account_type ");
			queryBuilder.append("WHERE am.account_number = '"+accountCreation.getStrAccountNumber()+"' AND am.cust_id = (SELECT cust_id FROM account_master sbam WHERE sbam.account_number = '"+accountCreation.getStrAccountNumber()+"')");
			
			amsLogger.writeInfoLog("getSenderAccountInformationWithoutCustId:: query=["+queryBuilder.toString()+"]");
			
			List<AccountCreation> accountCreations  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			new Object[]  {});
			
			if (accountCreations!=null && accountCreations.size() > 0) 
			{
				return accountCreations.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	//created by ankit
	@Override
	public List<AccountCreation> getAcountNameAndBalance(AccountCreation accountCreation) 
		{
			try 
			{
				StringBuilder querysb = new StringBuilder("select CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,");
				querysb.append("am.closing_balance as strClosingBalance, am.cust_id as strCustId, atm.account_type_category AS accountCategoryType,am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount, ");
				querysb.append("DATE_FORMAT(am.payement_due_date, '%d-%M-%Y') AS strPaymentDueDate, am.credit_limit_amount AS strCreditLimitAmount, ");
				querysb.append("am.available_credit_limit AS strAvailableCreditLimit, am.total_outstanding_balance AS strTotalOutstandingBal ");
				querysb.append("FROM account_master am ");
				querysb.append("INNER JOIN account_type_master atm  ON am.account_type = atm.account_type ");
				// Added by Pramod S
				//querysb.append("WHERE am.account_type = '"+accountCreation.getStrAccountType()+"' ");
				//querysb.append("AND am.account_number = '"+accountCreation.getStrAccountNumber()+"' ");
				querysb.append("WHERE am.account_number = '"+accountCreation.getStrAccountNumber()+"' ");
						
				 List<AccountCreation> accouontCreationList = this.jdbcTemplate.query(querysb.toString(), 
							(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
				 new Object[] 
						{ 	
						});
				System.err.println(querysb.toString());
				return accouontCreationList;
			}
			catch (Exception e) 
			{
				e.printStackTrace();
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
		return null;	
	}
	
	@Override
	public AccountMaster getAccountQRDetails(AccountMaster accountMaster ) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT qr_code_data as strQrCodeData, qr_code_file_path as strQrCodeFilePath, ");
			queryBuilder.append("qr_code_image_url as qrCodeImageUrl, account_type as strAccountType from account_master ");
			queryBuilder.append("WHERE account_number = '"+accountMaster.getStrAccountNumber()+"'");
			
			List<AccountMaster> accountMasters  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class),
			     new Object[]  {});
			
			if (accountMasters!=null && accountMasters.size() > 0) 
			{
				return accountMasters.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateTransactionLimit(AccountCreation accountCreation)
	{
		try
		{
			StringBuilder updateQuerySb = new StringBuilder("UPDATE account_master SET ");
			updateQuerySb.append("per_txn_limit = ? , daily_txn_limit = ? , ");
			updateQuerySb.append("monthly_txn_limit = ? ");
			updateQuerySb.append("WHERE account_number = ? AND cust_id = ? ");
					
			int count = this.jdbcTemplate.update(updateQuerySb.toString(),
					new Object[] 
					{
						accountCreation.getStrSingleTxnLimit(),
						accountCreation.getStrDailyTxnLimit(),
						accountCreation.getStrMonthlyTxnLimit(),
						accountCreation.getStrAccountNumber(),
						accountCreation.getStrCustId()
					});
			amsLogger.writeInfoLog("Count updateTransactionLimit()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public AccountCreation getTransactionLimits(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder selectQuerySb = new StringBuilder("SELECT atl.single_txn_limit AS strSingleTxnLimit, ");
			selectQuerySb.append("atl.daily_txn_limit AS strDailyTxnLimit , atl.monthly_txn_limit AS strMonthlyTxnLimit , ");
			selectQuerySb.append("am.account_type AS strAccountType , am.account_number AS strAccountNumber ");
			selectQuerySb.append("FROM account_master am INNER JOIN account_transaction_limit atl ON atl.account_type = am.account_type ");
			selectQuerySb.append("WHERE account_number = ? AND cust_id = ?");
			
			List<AccountCreation> existingTxnLimits = this.jdbcTemplate.query(selectQuerySb.toString(),
					(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
					new Object[] { accountCreation.getStrAccountNumber(), accountCreation.getStrCustId()}
			);
			
			if(existingTxnLimits!=null && existingTxnLimits.size() >0)
			{
					accountCreation = existingTxnLimits.get(0);
			}
			return accountCreation;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public AccountMaster getAccountNameByAccountNo(AccountMaster accountMaster ) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT am.id AS strID, am.cust_id AS strCustId,	am.mobile_no AS strMobileNo, am.status AS strStatus, ");
			queryBuilder.append("atm.account_type_category AS strAccountTypeCategory, am.account_type AS strAccountType, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, ");
			queryBuilder.append("atm.is_withdraw_allow_at_agent AS strIsWithdrawAllowAtAgent, atm.is_deposit_allow_at_agent AS strIsDepositAllowAtAgent, ");
			queryBuilder.append("am.closing_balance AS strClosingBalance from account_master am ");
			queryBuilder.append("inner join account_type_master atm on atm.account_type = am.account_type ");
			queryBuilder.append("WHERE am.account_number = ? ");
			//AND am.account_type = ?
			
			List<AccountMaster> accountMasters  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class),
			new Object[] 
			{
			    		 accountMaster.getStrAccountNumber()
			    		// accountMaster.getStrAccountType()
			});
			if (accountMasters != null && accountMasters.size() > 0) 
			{
				return accountMasters.get(0);
			}	
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	// created by ankit on 15-04-2023
	@Override
	public List<AccountCreation> isMerchantVerified(AccountCreation accountCreation) 
	{
		try 
		{
			String sql = "SELECT CONCAT_WS('', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,"
					+ " am.cust_id as strCustId, am.account_type as strAccountType, am.status as strStatus,"
					+ " am.account_number as strAccountNumber"
					+ " FROM account_master am"
					+ " WHERE cust_id = ?"
					+ " AND account_type = ? AND account_number = ?";
			
			 List<AccountCreation> accouontCreationList = 
			 this.jdbcTemplate.query(sql,(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class), 
			 new Object[]
			 {
				accountCreation.getStrCustId(), 
				accountCreation.getStrAccountType(),
				accountCreation.getStrAccountNumber() 
			 });
			 
			return accouontCreationList;

		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	// created by ankit on 15-04-2023

	// created by ankit on 16-04-2023
	/*
	 * fetching based on AccountNumber
	 */
	@Override
	public List<AccountCreation> getTransactionPayeeDetailsByAccountNumber(AccountCreation accountCreation) {
		try {
			String sql = "select CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,"
					+ " am.status as strStatus,am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,"
					+ " am.account_number as strAccountNumber,"
					+ " am.closing_balance as strClosingBalance, am.cust_id as strCustId,"
					+ " am.account_type as strAccountType,"
					+ " am.ear_mark_amount as strEarMarkAmount,"
					+ " am.pre_cred_amount as strPreCredAmount"
					+ " FROM account_master am"
					+ " WHERE am.account_number = ?";

			List<AccountCreation> accouontCreationList = this.jdbcTemplate.query(sql,
					(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
					new Object[] { accountCreation.getStrAccountNumber() });

			return accouontCreationList;
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	// created by ankit on 16-04-2023
	// fetching merchant details based on cust_id will need to change on account
	// Type and Account_

	@Override
	public List<AccountCreation> getAccountInfoAndStatus(AccountCreation accountCreation) {
		try {

			String sql = "SELECT cust_id as strCustId, account_type as strAccountType,"
					+ " account_number as strAccountNumber, first_name as strFirstName,am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,"
					+ " middle_name as strMiddleName, last_name as StrLastName,"
					+ "CONCAT_WS(' ', first_name, middle_name, last_name) AS strAccountHolderName,"
//					+ " gl_account_type as strGLAccountType,gl_account_no as strGLAccountNumber,"
					+ " status as strStatus, closing_balance as strClosingBalance" 
					+ " FROM account_master"
			        + " WHERE account_type = ? AND account_number = ?";

			List<AccountCreation> accountCreationList = this.jdbcTemplate.query(sql,
					(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
					new Object[] {
								accountCreation.getStrAccountType(),
								accountCreation.getStrAccountNumber()
							});

			return accountCreationList;

		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	// created by ankit on 16-04-2023
	@Override
	public int updateOnlyBalance(AccountCreation accountCreation)
	{
		String sqlUpdateQuery = "UPDATE account_master" 
							   +" SET"
							   +" closing_balance = ?"
							   +" WHERE account_type = ? AND account_number = ?";
		try 
		{
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] { accountCreation.getStrClosingBalance(),
					accountCreation.getStrAccountType(), accountCreation.getStrAccountNumber() });
			return count;
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	// created by ankit on 16-04-2023

	// created by ankit on 17-04-2023
	@Override
	public List<AccountCreation> getReceiverInformation(AccountCreation accountCreation)
	{
		try
		{
			String sql = "select first_name as strFirstName, status as strStatus,"
					+ " middle_name as strMiddleName , last_name as strLastName,"
					+ " closing_balance as strClosingBalance, cust_id as strCustId" + " account_type as strAccountType"
					+ " FROM account_master" + " WHERE account_type = ? AND account_number = ?";

			List<AccountCreation> accouontCreationList = this.jdbcTemplate.query(sql,
					(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
					new Object[] { accountCreation.getStrAccountType(), accountCreation.getStrAccountNumber() });

			return accouontCreationList;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	// created by ankit on 17-04-2023
	
	//Added by Pankaj Pawar Start
	@Override
	public AccountMaster getAccountInfo(AccountMaster accountMaster) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT id as strID,email as strEmailID, status as strStatus, cust_id as strCustId, ");
			queryBuilder.append("closing_balance as strClosingBalance, available_daily_limit as strAvailableDailyLimit, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("available_monthly_limit as strAvailableMonthlyLimit, available_yearly_limit as strAvailableYearlyLimit from account_master am");
			queryBuilder.append("WHERE account_number = ? AND account_type = ?");
			
			List<AccountMaster> accountMasters  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class),
			     new Object[]  {
			    		 accountMaster.getStrAccountNumber(),
			    		 accountMaster.getStrAccountType()
			     });
			
			if (accountMasters != null && accountMasters.size() > 0) 
			{
				amsLogger.writeInfoLog("Account MAster::::"+accountMasters.get(0));
				return accountMasters.get(0);
			}	
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public int updatePerformTxnValues(AccountCreation accountCreation)
	{
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "available_daily_limit = ?, "
					+ "available_monthly_limit = ?, "
					+ "available_yearly_limit = ?, "
					+ "closing_balance = ? "
					+ "WHERE account_number = ? ",
					new Object[] 
					{ 	
						accountCreation.getStrAvailableDailyLimit(),
						accountCreation.getStrAvailableMonthlyLimit(),
						accountCreation.getStrAvailableYearlyLimit(),
						accountCreation.getStrClosingBalance(),
						accountCreation.getStrAccountNumber() 
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;	
	}
	
	@Override
	public List<AccountMaster> getAccountInfoList(UserTransactionModel userTransactionModel)
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT am.id as strID, CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,");
			queryBuilder.append("am.account_number AS strAccountNumber, am.account_type AS strAccountType, am.email as strEmailID,am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("am.status as strStatus, am.cust_id as strCustId, ");
			queryBuilder.append("am.closing_balance as strClosingBalance, am.available_daily_limit as strAvailableDailyLimit, ");
			queryBuilder.append("am.available_monthly_limit as strAvailableMonthlyLimit, am.available_yearly_limit as strAvailableYearlyLimit, ");
			queryBuilder.append("atm.gl_account_type AS strGLAccountType, atm.gl_account_no AS strGLAccountNo ");
			queryBuilder.append("from account_master am INNER JOIN account_type_master atm ON atm.account_type = am.account_type ");
			queryBuilder.append("WHERE account_number IN('"+userTransactionModel.getFromAccountNo()+"','"+userTransactionModel.getToAccountNumber()+"')");
			
			List<AccountMaster> accountMasters  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class),
			     new Object[]  {
			    		 //userTransactionModel.getFromAccountNo(),
			    		 //userTransactionModel.getToAccountNumber()
			     });
			
			if (accountMasters != null && accountMasters.size() > 0) 
			{
				return accountMasters;
			}	
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	//Added by Pankaj Pawar End
	
	//Added by prashant
	@Override
	public AccountCreation getClosingBalanceonAccTypeAccNo(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT am.account_type AS strAccountType, am.account_number AS strAccountNumber, am.closing_balance AS strClosingBalance, atc.charge_type AS strChargeType, atc.amount AS strAmount, ");
			queryBuilder.append("am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount From account_master am ");
			queryBuilder.append("INNER JOIN  account_type_charges atc ");
			queryBuilder.append("ON atc.account_type = am.account_type ");
			queryBuilder.append("WHERE am.account_type = ? AND am.account_number = ? AND atc.charge_type = ? ");
			
			List<AccountCreation> accountCretion  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			     new Object[]  { accountCreation.getStrAccountType(), accountCreation.getStrAccountNumber(), accountCreation.getStrChargeType()});
			if (accountCretion!=null && accountCretion.size() > 0) 
			{
				return accountCretion.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateClosingBalance(AccountCreation accountCreation) {
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master "
					+ "SET "
					+ "closing_balance = ? "
					+ "WHERE account_number = ? AND account_type = ?",
					new Object[] 
					{ 	
						accountCreation.getStrClosingBalance(),
						accountCreation.getStrAccountNumber(),
						accountCreation.getStrAccountType()
					});
			amsLogger.writeInfoLog("AccountMasterDaoImpl.updateClosingBalance()"+count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
		 
	@Override
	public List<AccountCreation> getRegCustWithLinkAccount(AccountCreation accountCreation) {
		{
			String regCustWithLinkedAcc = ""
					+" SELECT am.cust_id AS strCustId,creation_date AS strDateOfRegistration , pam.fname AS strFirstName ,pam.mname AS strMiddleName,am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,"
					+" pam.lname AS strLastName,am.account_type AS strAccountType , am.account_number AS strAccountNumber, pam.account_issue_date AS strAccountIssueDate "
					+" FROM pre_account_master pam "
					+" INNER JOIN account_master am "
					+" WHERE account_issue_date BETWEEN ? AND ? AND am.status = ? ";
			
			List<AccountCreation> getRegCustWithLinkAccount = jdbcTemplate.query(regCustWithLinkedAcc,
					new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
					new Object[] { accountCreation.getFromDate(), 
							accountCreation.getToDate(), 
							accountCreation.getStrStatus()}
					);

			return getRegCustWithLinkAccount;
		}
	}
	//Added by Pankaj [start]
	@Override
	public AccountCreation getTierInfoByCustID(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT active_tier as strActiveTier, tier1_status as strTier1, tier2_status as strTier2, ");
			queryBuilder.append("tier3_status as strTier3 FROM customer_master WHERE cust_id = ? ");
			
			List<AccountCreation> accountCretion  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			     new Object[]  { accountCreation.getStrAccountType(), accountCreation.getStrAccountNumber(), accountCreation.getStrChargeType()});
			if (accountCretion!=null && accountCretion.size() > 0) 
			{
				return accountCretion.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	//Added by Pankaj [End]

	@Override
	public List<AccountMasterResponse> getAccountInformationForClosingAccount(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, ");
			queryBuilder.append("am.closing_balance AS strAvailableBalance, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("am.account_type AS strAccountType, am.account_number AS strAccountNo, am.`status` AS strAccountStatus, ");
			queryBuilder.append("cm.active_tier AS strCurrentrTier, kyc.address_proof_document_type AS strPOADocumentType, ");
			queryBuilder.append("kyc.address_proof_document_name AS strPOADocumentName, kyc.address_proof_document_value AS strPOADocumentValue,");
			queryBuilder.append("kyc.identity_proof_document_type AS strPOIDocumentType, kyc.identity_proof_document_name AS strPOIDocumentName,");
			queryBuilder.append("kyc.identity_proof_document_value AS strPOIDocumentValue, kyc.tier1_passport_photograph AS strTier1PassportPhotograph,");
			queryBuilder.append("kyc.tier2_passport_photograph AS strTier2PassportPhotograph, kyc.bvn_no AS strBvnNo ");
			queryBuilder.append("FROM account_master am LEFT JOIN customer_master cm ON am.cust_id = cm.cust_id ");
			queryBuilder.append("LEFT JOIN kyc_details kyc ON am.mobile_no = kyc.mobile_no ");
			queryBuilder.append("WHERE am.cust_id = ? AND am.`status` = 'Active'");
			
			List<AccountMasterResponse> accountMasterResponses  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountMasterResponse>(AccountMasterResponse.class),
			     new Object[] { accountCreation.getStrCustId()});
			if (accountMasterResponses!=null && accountMasterResponses.size() > 0) 
			{
				return accountMasterResponses;
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	//added  by sunil Y[start]
	@Override
	public int updateAccountStatus(AccountMaster accountMaster)
	{
		String sqlUpdateQuery = "UPDATE account_master SET status = ?, pre_closure_date = ? WHERE account_number = ? ";
		try {
			
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] { accountMaster.getStrStatus(),
					accountMaster.getStrPreClosureDate(), accountMaster.getStrAccountNumber() });
			amsLogger.writeInfoLog(sqlUpdateQuery);
			return count;
			

		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		amsLogger.writeInfoLog(e.getMessage().toString());	
		}
		return 0;

	}

	//added by Sunil Y,
	@Override
	public AccountMaster getAccountMasterByAccountNumber(AccountMaster accountMaster) {
		try {
			StringBuilder queryBuilder = new StringBuilder("SELECT account_number as strAccountNumber, status as strStatus, account_type as strAccountType ,closing_balance AS strClosingBalance ,");
			queryBuilder.append("pre_closure_date as strPreClosureDate , phone_no as strPhoneNo  from account_master ");
			queryBuilder.append("WHERE account_number = '" + accountMaster.getStrAccountNumber() + "'");

			List<AccountMaster> accountMasters = jdbcTemplate.query(queryBuilder.toString(),
					new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class), new Object[] {});
			amsLogger.writeInfoLog(queryBuilder.toString());
			if (accountMasters != null && accountMasters.size() > 0) {
				return accountMasters.get(0);
			}
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int updateAccountStatusAndBlance(AccountMaster accountMaster) 
	{
		String sqlUpdateQuery = "UPDATE account_master SET status = ?, closing_balance = ? WHERE account_number = ? ";
		try 
		{
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] { accountMaster.getStrStatus(),
					accountMaster.getStrClosingBalance(), accountMaster.getStrAccountNumber() });
			return count;

		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	//added by Sunil Y , [End]
	
	@Override
	public List<AccountCreation> getAccountHolderName(AccountCreation accountCreation) 
	{
		try 
		{
			 String sql = "select CONCAT_WS(' ', first_name, middle_name, last_name) AS strAccountHolderName,"
					+ " FROM account_master"
					+ " WHERE account_type = ? AND account_number = ?";
					
			 List<AccountCreation> accouontCreationList = this.jdbcTemplate.query(sql, 
						(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			 new Object[] 
					{ 	
						accountCreation.getStrAccountType(),
						accountCreation.getStrAccountNumber() 
					});
			
			return accouontCreationList;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;	
	}

	//created by ankit on 06-06-2023
	@Override
	public List<AccountCreation> findByAccountNumber(AccountCreation accountCreation) {
		try 
		{
			String sql = "select first_name as strFirstName, status as strStatus,"
					+ " middle_name as strMiddleName , last_name as strLastName,"
					+ " CONCAT_WS(' ', first_name, middle_name, last_name) AS strAccountHolderName,"
					+ " closing_balance as strClosingBalance, cust_id as strCustId,"
					+ " ear_mark_amount as strEarMarkAmount,"
					+ " pre_cred_amount as strPreCredAmount,"
					+ " account_type as strAccountType,"
					+ " account_number as strAccountNumber"
					+ " FROM account_master"
					+ " WHERE account_number = ?";			
			 List<AccountCreation> accouontCreationList = this.jdbcTemplate.query(sql, 
						(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			 new Object[] 
					{ 	
						accountCreation.getStrAccountNumber() 
					});
			
			return accouontCreationList;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}

		return null;
	}
	//created by ankit on 06-06-2023

	@Override
	public void updateEarMark(AccountCreation accountCreation) {
		String sqlUpdateQuery = "UPDATE account_master "
				+ "SET "
				+ "ear_mark_amount = ? "
				+ "where account_type = ? AND account_number = ?";
		try {
			this.jdbcTemplate.update(sqlUpdateQuery, new Object[]
				{
					accountCreation.getStrEarMarkAmount(),
					accountCreation.getStrAccountType(), 
					accountCreation.getStrAccountNumber() 
				}
			);
			/*return count;*/			
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
//		return 0;
}

	@Override
	public void reduceEarMarkAmount(AccountCreation accountCreation) {
		String sqlUpdateQuery = "UPDATE account_master "
				+ "SET "
				+ "closing_balance = ?,"
				+ "ear_mark_amount = ? "
				+ "where account_type = ? AND account_number = ?";
		try {
			int update = this.jdbcTemplate.update(sqlUpdateQuery, new Object[]
				{
					accountCreation.getStrClosingBalance(),
					accountCreation.getStrEarMarkAmount(),
					accountCreation.getStrAccountType(), 
					accountCreation.getStrAccountNumber() 
				}
			);
			amsLogger.writeInfoLog("Updated the values to "+update +"earMark "+accountCreation.getStrEarMarkAmount()+
					"clsoing balance to "+ accountCreation.getStrClosingBalance());
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
	}

	
	@Override
	public AccountCreation getEarMarkAndClosingBalance(AccountCreation accountCreation) {
		
		try 
		{
			String sql = "select first_name as strFirstName, status as strStatus,"
					+ " middle_name as strMiddleName , last_name as strLastName,"
					+ " CONCAT_WS(' ', first_name, middle_name, last_name) AS strAccountHolderName,"
					+ " closing_balance as strClosingBalance, cust_id as strCustId,"
					+ " ear_mark_amount as strEarMarkAmount,"
					+ " account_type as strAccountType"
					+ " FROM account_master"
					+ " WHERE account_number = ?";
					
			 List<AccountCreation> accouontCreationList = this.jdbcTemplate.query(sql, 
						(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			 new Object[] 
					{ 	
						accountCreation.getStrAccountNumber() 
					});
			
			return accouontCreationList.get(0);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}

		return null;
	}

	@Override
	public void preCredAccount(AccountCreation accountMaster) {
		
		String sqlUpdateQuery = "UPDATE account_master "
				+ "SET "
				+ "pre_cred_amount = ? "
				+ "where account_type = ? AND account_number = ?";
		try {
			int update = this.jdbcTemplate.update(sqlUpdateQuery, new Object[]
				{
					accountMaster.getStrPreCredAmount(),
					accountMaster.getStrAccountType(), 
					accountMaster.getStrAccountNumber() 
				}
			);
			amsLogger.writeInfoLog(update);
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
	}
	
	@Override
	public AccountCreation getPreCredAndClosingBalance(AccountCreation accountCreation) {
		
		try 
		{
			String sql = "select first_name as strFirstName, status as strStatus,"
					+ " middle_name as strMiddleName , last_name as strLastName,"
					+ " CONCAT_WS(' ', first_name, middle_name, last_name) AS strAccountHolderName,"
					+ " closing_balance as strClosingBalance, cust_id as strCustId,"
					+ " pre_cred_amount as strPreCredAmount,"
					+ " account_type as strAccountType"
					+ " FROM account_master"
					+ " WHERE account_number = ?";
					
			 List<AccountCreation> accouontCreationList = this.jdbcTemplate.query(sql, 
						(RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
			 new Object[] 
					{ 	
						accountCreation.getStrAccountNumber() 
					});
			
			return accouontCreationList.get(0);
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}

		return null;
	}
	
	
	@Override
	public int earMarkTransactionAmount(AccountCreation accountCreation) {
		String sqlUpdateQuery = "UPDATE account_master "
				+ "SET "
				+ "ear_mark_amount = ? "
				+ "where account_type = ? AND account_number = ?";
		try {
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[]
				{
					accountCreation.getStrEarMarkAmount(),
					accountCreation.getStrAccountType(), 
					accountCreation.getStrAccountNumber() 
				}
			);
			return count;			
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public int preCredTransactionAmount(AccountCreation accountCreation) {
		String sqlUpdateQuery = "UPDATE account_master "
				+ "SET "
				+ "pre_cred_amount = ? "
				+ "where account_type = ? AND account_number = ?";
		try {
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[]
				{
					accountCreation.getStrPreCredAmount(),
					accountCreation.getStrAccountType(), 
					accountCreation.getStrAccountNumber() 
				}
			);
			System.out.print("pre Cre Upadte "+ count);
			return count;
			
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}
	
	@Override
	public void addPreCredAmount(AccountCreation accountCreation) {
		String sqlUpdateQuery = "UPDATE account_master "
				+ "SET "
				+ "closing_balance = ?, "
				+ "pre_cred_amount = ? "
				+ "where account_type = ? AND account_number = ?";
		try {
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[]
				{
					accountCreation.getStrClosingBalance(),
					accountCreation.getStrPreCredAmount(),
					accountCreation.getStrAccountType(), 
					accountCreation.getStrAccountNumber() 
				}
			);
			System.out.print("pre Cre Upadte "+ count + "with closing balance "+accountCreation.getStrClosingBalance() 
			+" and preCredRemainingAmount " + accountCreation.getStrPreCredAmount());
			
		/* return count; */
			
		} catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
	/* return 0; */
	}

	@Override
	public CustomerByAccountResponse getCustomerAccountInfoByAccountNo(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder querySb = new StringBuilder("SELECT am.cust_id as strCustId, CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, am.account_number AS strAccountNumber, am.account_type AS strAccountType,am.ear_mark_amount AS strEarMarkAmount, ");  
			querySb.append("am.pre_cred_amount AS strPreCredAmount,am.closing_balance AS strClosingBalance,am.`status` AS strStatus, ");
			querySb.append("am.load_count AS strLoadCount,am.total_outstanding_balance AS strTotalOutstandingBal, ");
			querySb.append("am.total_available_grace_period AS strAvailableGracePeriod,am.available_credit_limit AS strAvailableCreditLimit, ");
			querySb.append("am.available_daily_limit AS strAvailableDailyLimit,am.available_monthly_limit AS strAvailableMonthlyLimit, ");
			querySb.append("am.available_yearly_limit AS strAvailableYearlyLimit,atym.account_type_category AS strAccountTypeCategory, ");
			querySb.append("atym.allow_load_cash AS strAllowLoadCash,atym.`status` AS strTStatus,atym.gl_account_type AS strGLAccountType, ");
			querySb.append("atym.gl_account_no AS strGLAccountNumber,atym.nuban_type AS strNubanType,atym.account_type_code AS strAccountTypeCode, ");
			querySb.append("cm.active_tier AS strActiveTier,tam.tier1_cummulative_balance AS tier1CummBalance,tam.tier2_cummulative_balance AS tier2CummBalance, ");
			querySb.append("tam.tier3_cummulative_balance AS tier3CummBalance,tam.available_tier1_daily_cum_limit AS strAvailableTier1DailyCumlimit, ");
			querySb.append("tam.available_tier2_daily_cum_limit AS strAvailableTier2DailyCumlimit,tam.available_tier3_daily_cum_limit AS strAvailableTier3DailyCumlimit, ");
			querySb.append("glatm.account_type AS glAccountType, glatm.account_number AS glAccountNo, glatm.closing_balance AS glAccountBalance, glatm.account_description AS glAccountDescr ");
			
			querySb.append("FROM account_master AS am ");
			querySb.append("INNER JOIN customer_master AS cm ON TRIM(am.cust_id) = TRIM(cm.cust_id) ");
			querySb.append("INNER JOIN account_type_master AS atym ON TRIM(atym.account_type) = TRIM(am.account_type) ");
			querySb.append("INNER JOIN tier_account_master AS tam ON TRIM(tam.account_no) = TRIM(am.account_number) ");
			querySb.append("INNER JOIN gl_account_type_master AS glatm ON TRIM(glatm.account_number) = TRIM(atym.gl_account_no)");
			
			querySb.append("WHERE am.account_number='"+accountCreation.getStrAccountNumber()+"' ");


			List<CustomerByAccountResponse> customerAccountByNo = jdbcTemplate.query(querySb.toString(), new BeanPropertyRowMapper<CustomerByAccountResponse>(CustomerByAccountResponse.class), new Object[] {});
			if (customerAccountByNo!=null && customerAccountByNo.size() > 0) 
			{
				return customerAccountByNo.get(0);
			}
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public CustomerByAccountResponse getCustomerAccountInfoByAccountNoForNonNigeria(AccountCreation accountCreation)
	{
		try 
		{
			StringBuilder querySb = new StringBuilder();
			querySb.append("SELECT am.cust_id as strCustId, CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, am.account_number AS strAccountNumber,am.account_type AS strAccountType,am.ear_mark_amount AS strEarMarkAmount,");
			querySb.append("am.pre_cred_amount AS strPreCredAmount,am.closing_balance AS strClosingBalance,am.`status` AS strStatus, ");
			querySb.append("am.load_count AS strLoadCount,am.total_outstanding_balance AS strTotalOutstandingBal, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			querySb.append("am.total_available_grace_period AS strAvailableGracePeriod,am.available_credit_limit AS strAvailableCreditLimit, ");
			querySb.append("am.available_daily_limit AS strAvailableDailyLimit,am.available_monthly_limit AS strAvailableMonthlyLimit, ");
			querySb.append("am.available_yearly_limit AS strAvailableYearlyLimit,atym.account_type_category AS strAccountTypeCategory, ");
			querySb.append("atym.allow_load_cash AS strAllowLoadCash,atym.`status` AS strTStatus,");
			querySb.append("glatm.account_type AS glAccountType, glatm.account_number AS glAccountNo, glatm.closing_balance AS glAccountBalance, glatm.account_description AS glAccountDescr ");
			
			querySb.append("FROM account_master AS am ");
			querySb.append("INNER JOIN customer_master AS cm ON TRIM(am.cust_id) = TRIM(cm.cust_id) ");
			querySb.append("INNER JOIN account_type_master AS atym ON TRIM(atym.account_type) = TRIM(am.account_type) ");
			querySb.append("INNER JOIN gl_account_type_master AS glatm ON TRIM(glatm.account_number) = TRIM(atym.gl_account_no)");
			
			querySb.append("WHERE am.account_number = '"+accountCreation.getStrAccountNumber()+"'");
			
			List<CustomerByAccountResponse> customerAccountByNo = jdbcTemplate.query(querySb.toString(),
					new BeanPropertyRowMapper<CustomerByAccountResponse>(CustomerByAccountResponse.class), new Object[] {});
			if (customerAccountByNo!=null && customerAccountByNo.size() > 0) 
			{
				return customerAccountByNo.get(0);
			}
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	@Override
	public int[] batchEntryOfEarMarkUpdates(List<AccountCreation> accountCreationlist) throws Exception 
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE account_master am SET am.ear_mark_amount = ?");
			updateQueryBuilder.append(" WHERE am.account_number = ? AND am.account_type = ?");
			
			return this.jdbcTemplate.batchUpdate(updateQueryBuilder.toString(), new BatchPreparedStatementSetter() 
			{
				@Override
				public void setValues(PreparedStatement psmt, int i) throws SQLException 
				{
					psmt.setString(1, Utils.decimalFormat.format(accountCreationlist.get(i).getStrEarMarkAmount()));
					psmt.setString(2, accountCreationlist.get(i).getStrAccountNumber());
					psmt.setString(3, accountCreationlist.get(i).getStrAccountType());
				}
				
				@Override
				public int getBatchSize() 
				{
					return accountCreationlist.size();
				}
			});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}

	@Override
	public int[] batchEntryOfPredCredUpdates(List<AccountCreation> accountCreationlist) throws Exception 
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE account_master am SET am.pre_cred_amount = ?");
			updateQueryBuilder.append(" WHERE am.account_number = ? AND am.account_type = ?");
			
			return this.jdbcTemplate.batchUpdate(updateQueryBuilder.toString(), new BatchPreparedStatementSetter() 
			{
				@Override
				public void setValues(PreparedStatement psmt, int i) throws SQLException 
				{
					psmt.setString(1, Utils.decimalFormat.format(accountCreationlist.get(i).getStrPreCredAmount()));
					psmt.setString(2, accountCreationlist.get(i).getStrAccountNumber());
					psmt.setString(3, accountCreationlist.get(i).getStrAccountType());
				}
				
				@Override
				public int getBatchSize() 
				{
					return accountCreationlist.size();
				}
			});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}

	@Override
	public int updatePreCredAmountOfCustomerAccount(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE account_master am SET am.pre_cred_amount = ? ");
			updateQueryBuilder.append("WHERE am.account_number = ? AND am.account_type = ?");
			
			int count = this.jdbcTemplate.update(updateQueryBuilder.toString(),
					new Object[] 
					{ 	
						Utils.decimalFormat.format(accountCreation.getStrPreCredAmount()),
						accountCreation.getStrAccountNumber(),
						accountCreation.getStrAccountType()
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public int updateEarMarkAmountOfCustomerAccount(AccountCreation accountCreation)
	{
		try 
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE account_master am SET am.ear_mark_amount = ? ");
			updateQueryBuilder.append("WHERE am.account_number = ? AND am.account_type = ?");
			
			int count = this.jdbcTemplate.update(updateQueryBuilder.toString(),
					new Object[] 
					{ 	
						Utils.decimalFormat.format(accountCreation.getStrEarMarkAmount()),
						accountCreation.getStrAccountNumber(),
						accountCreation.getStrAccountType()
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	@Override
	public int[] updatesBatchEntryOfToAccount(List<AccountCreation> accountCreationlist) 
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE account_master am SET am.closing_balance = ?, am.pre_cred_amount = ? ");
			updateQueryBuilder.append("WHERE am.account_number = ? AND am.account_type = ?");
			
			return this.jdbcTemplate.batchUpdate(updateQueryBuilder.toString(), new BatchPreparedStatementSetter() 
			{
				@Override
				public void setValues(PreparedStatement psmt, int i) throws SQLException 
				{
					psmt.setBigDecimal(1, accountCreationlist.get(i).getStrClosingBalance());
					psmt.setString(2, Utils.decimalFormat.format(accountCreationlist.get(i).getStrPreCredAmount()));
					psmt.setString(3, accountCreationlist.get(i).getStrAccountNumber());
					psmt.setString(4, accountCreationlist.get(i).getStrAccountType());
				}
				
				@Override
				public int getBatchSize() 
				{
					return accountCreationlist.size();
				}
			});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}

	@Override
	public int[] updatesBatchEntryOfFromAccount(List<AccountCreation> accountCreationlist)
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE account_master am SET am.closing_balance = ?, am.ear_mark_amount = ? ");
			updateQueryBuilder.append("WHERE am.account_number = ? AND am.account_type = ?");
			
			return this.jdbcTemplate.batchUpdate(updateQueryBuilder.toString(), new BatchPreparedStatementSetter() 
			{
				@Override
				public void setValues(PreparedStatement psmt, int i) throws SQLException 
				{
					psmt.setBigDecimal(1, accountCreationlist.get(i).getStrClosingBalance());
					psmt.setString(2, Utils.decimalFormat.format(accountCreationlist.get(i).getStrEarMarkAmount()));
					psmt.setString(3, accountCreationlist.get(i).getStrAccountNumber());
					psmt.setString(4, accountCreationlist.get(i).getStrAccountType());
				}
				
				@Override
				public int getBatchSize() 
				{
					return accountCreationlist.size();
				}
			});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;	
	}

	@Override
	public int[] updatesBatchEntryOfLimitsAccountMasterFields(List<AccountCreation> accountCreationlist) 
	{
		int[] batchResponse = null;
		try
		{
			StringBuilder updateQueryBuilder = new StringBuilder("UPDATE account_master am SET am.available_daily_limit = ?, am.available_monthly_limit = ?, am.available_yearly_limit = ? ");
			updateQueryBuilder.append("WHERE am.account_number = ? AND am.account_type = ?");
			
			return this.jdbcTemplate.batchUpdate(updateQueryBuilder.toString(), new BatchPreparedStatementSetter() 
			{
				@Override
				public void setValues(PreparedStatement psmt, int i) throws SQLException 
				{
					psmt.setBigDecimal(1, accountCreationlist.get(i).getStrAvailableDailyLimit());
					psmt.setBigDecimal(2, accountCreationlist.get(i).getStrAvailableMonthlyLimit());
					psmt.setBigDecimal(3, accountCreationlist.get(i).getStrAvailableYearlyLimit());
					psmt.setString(4, accountCreationlist.get(i).getStrAccountNumber());
					psmt.setString(5, accountCreationlist.get(i).getStrAccountType());
				}
				
				@Override
				public int getBatchSize() 
				{
					return accountCreationlist.size();
				}
			});
		}
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return batchResponse;
	}
	
	@SuppressWarnings("unused")
	@Override
	public AccountCreation getAccountLimitInfoToCompareTransferAmount(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT am.account_number AS strAccountNumber, ");
			queryBuilder.append("am.account_type AS strAccountType,am.ear_mark_amount AS strEarMarkAmount, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount,");
			queryBuilder.append("am.pre_cred_amount AS strPreCredAmount,am.closing_balance AS strClosingBalance,am.`status` AS strStatus, ");
			queryBuilder.append("am.load_count AS strLoadCount,am.total_outstanding_balance AS strTotalOutstandingBal,am.cust_id as strCustId, ");
			queryBuilder.append("am.total_available_grace_period AS strAvailableGracePeriod,am.available_credit_limit AS strAvailableCreditLimit, ");
			queryBuilder.append("am.available_daily_limit AS strAvailableDailyLimit,am.available_monthly_limit AS strAvailableMonthlyLimit, ");
			queryBuilder.append("am.available_yearly_limit AS strAvailableYearlyLimit,atym.account_type_category AS strAccountTypeCategory, ");
			queryBuilder.append("atym.allow_load_cash AS strAllowLoadCash,atym.`status` AS strTStatus,atym.gl_account_type AS strGLAccountType, ");
			queryBuilder.append("atym.gl_account_no AS strGLAccountNumber,atym.nuban_type AS strNubanType,atym.account_type_code AS strAccountTypeCode, ");
			queryBuilder.append("cm.active_tier AS strActiveTier,tam.tier1_cummulative_balance AS tier1CummBalance,tam.tier2_cummulative_balance AS tier2CummBalance, ");
			queryBuilder.append("tam.tier3_cummulative_balance AS tier3CummBalance,tam.available_tier1_daily_cum_limit AS strAvailableTier1DailyCumlimit, ");
			queryBuilder.append("tam.available_tier2_daily_cum_limit AS strAvailableTier2DailyCumlimit,tam.available_tier3_daily_cum_limit AS strAvailableTier3DailyCumlimit ");
			queryBuilder.append("FROM account_master AS am INNER JOIN customer_master AS cm ON am.cust_id = cm.cust_id ");
			queryBuilder.append("INNER JOIN account_type_master AS atym ON atym.account_type = am.account_type INNER JOIN tier_account_master AS tam ON tam.account_no = am.account_number ");
			queryBuilder.append("WHERE am.account_number = ? AND am.account_type = ? ");
			
			List<AccountCreation> accCreationList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
				 new Object[]  { 
						 accountCreation.getStrAccountNumber(),
						 accountCreation.getStrAccountType()
						});
			return accCreationList.get(0);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountCreation;		
	}

	@Override
	public AccountCreation getCumlativeBalanceCompareTransAmt(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT am.account_number AS strAccountNumber, ");
			queryBuilder.append("am.account_type AS strAccountType,am.ear_mark_amount AS strEarMarkAmount, ");
			queryBuilder.append("am.pre_cred_amount AS strPreCredAmount,am.closing_balance AS strClosingBalance,am.`status` AS strStatus, ");
			queryBuilder.append("am.load_count AS strLoadCount,am.total_outstanding_balance AS strTotalOutstandingBal,am.cust_id as strCustId, ");
			queryBuilder.append("am.total_available_grace_period AS strAvailableGracePeriod,am.available_credit_limit AS strAvailableCreditLimit, ");
			queryBuilder.append("am.available_daily_limit AS strAvailableDailyLimit,am.available_monthly_limit AS strAvailableMonthlyLimit, ");
			queryBuilder.append("am.available_yearly_limit AS strAvailableYearlyLimit,atym.account_type_category AS strAccountTypeCategory, ");
			queryBuilder.append("atym.allow_load_cash AS strAllowLoadCash,atym.`status` AS strTStatus,atym.gl_account_type AS strGLAccountType, ");
			queryBuilder.append("atym.gl_account_no AS strGLAccountNumber,atym.nuban_type AS strNubanType,atym.account_type_code AS strAccountTypeCode, ");
			queryBuilder.append("atym.gl_account_no AS strGLAccountNumber,atym.nuban_type AS strNubanType,atym.account_type_code AS strAccountTypeCode,");
			queryBuilder.append("cm.active_tier AS strActiveTier,tam.tier1_cummulative_balance AS strTier1CummulativeBalance,tam.tier2_cummulative_balance AS strTier2CummulativeBalance, ");
			queryBuilder.append("tam.tier3_cummulative_balance AS strTier3CummulativeBalance,tam.available_tier1_daily_cum_limit AS strAvailableTier1DailyCumlimit, ");
			queryBuilder.append("tam.available_tier2_daily_cum_limit AS strAvailableTier2DailyCumlimit,tam.available_tier3_daily_cum_limit AS strAvailableTier3DailyCumlimit, ");
			queryBuilder.append("tier1_daily_cum_limit AS strTier1DailyCumlimit, tier2_daily_cum_limit AS strTier2DailyCumlimit, tier3_daily_cum_limit AS strTier3DailyCumlimit ");
			queryBuilder.append("FROM account_master AS am INNER JOIN customer_master AS cm ON am.cust_id = cm.cust_id INNER JOIN account_type_master AS atym ");
			queryBuilder.append("ON atym.account_type = am.account_type INNER JOIN tier_account_master AS tam ON tam.account_no = am.account_number ");
			queryBuilder.append("WHERE am.account_number = ? AND am.account_type = ? ");
			
			List<AccountCreation> accCreationList  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
				 new Object[]  { 
						 accountCreation.getStrAccountNumber(),
						 accountCreation.getStrAccountType()
						});
			return accCreationList.get(0);
		} 
		catch (Exception e) 
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountCreation;		
	}
	@Override
	public int updateAccountBalanceWithoutAccountType(AccountCreation accountCreation)
	{
		try 
		{
			int count = this.jdbcTemplate.update("UPDATE account_master SET closing_balance = ?,load_count = ? WHERE account_number = ? ",
					new Object[] 
					{ 	
						accountCreation.getStrClosingBalance(),
						accountCreation.getStrLoadCount(),
						accountCreation.getStrAccountNumber()
					});
			amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
			return count;
		}
		catch (Exception e) 
		{
			amsLogger.writeInfoLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return 0;
	}

	//added by sunil Y , 2023-07-10 started
	@Override
	public AccountMaster getAccountTypeIsExist(AccountMaster accountMaster) {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT am.account_type as strAccountType , am.`status` as strStatus From account_master AS am  WHERE am.cust_id = ?  And  am.account_type = ? ");
			
			List<AccountMaster> accountCretion  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountMaster>(AccountMaster.class), new Object[]  
			{ 
			    		 accountMaster.getStrCustId(),
			    		 accountMaster.getStrAccountType()
			});
			amsLogger.writeInfoLog(queryBuilder.toString());
			if (accountCretion!=null && accountCretion.size() > 0) 
			{
				return accountCretion.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public CustomerByAccountResponse getGLAccountInfoByAccountNoForNonNigeria(GLAccountTypeMaster glAccountTypeMaster) {
		
		try {	
			String sql = "SELECT account_description as strGLAccountDescription ,closing_balance as strClosingBalance,status as strStatus, "
					+ "account_type AS strGLAccountType, account_number as strGLAccountNumber "
					+ "FROM gl_account_type_master where account_type = ? AND account_number = ?";

			List<CustomerByAccountResponse> query = this.jdbcTemplate.query(sql, 
						(RowMapper<CustomerByAccountResponse>) new BeanPropertyRowMapper<CustomerByAccountResponse>(CustomerByAccountResponse.class),
					new Object[]
					{
							glAccountTypeMaster.getStrGLAccountType(),
							glAccountTypeMaster.getStrAccountNumber()
					}
			);
			return query.get(0);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public CustomerByAccountResponse getGLAccountInfoByAccountNo(GLAccountTypeMaster glAccountTypeMaster) {
		try {	
			String sql = "SELECT account_description as strGLAccountDescription ,closing_balance as strClosingBalance,status as strStatus, "
					+ "account_type AS strGLAccountType, account_number as strGLAccountNumber, "
					+ "account_type AS glAccountType, account_number as glAccountNo, "
					+ "account_description as glAccountDescr "
					+ "FROM gl_account_type_master where account_type = ? AND account_number = ?";

			List<CustomerByAccountResponse> query = this.jdbcTemplate.query(sql, 
						(RowMapper<CustomerByAccountResponse>) new BeanPropertyRowMapper<CustomerByAccountResponse>(CustomerByAccountResponse.class),
					new Object[]
					{
							glAccountTypeMaster.getStrGLAccountType(),
							glAccountTypeMaster.getStrAccountNumber()
					}
			);
			
			CustomerByAccountResponse customerByAccountResponse = query.get(0);
			return customerByAccountResponse;
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public List<AccountCreation> getAccoutBalanceList(AccountCreation accountCreation) 
	{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT '"+accountCreation.getDate()+"' AS date, '"+accountCreation.getTime()+"' AS time, ");
					queryBuilder.append("am.account_type AS strAccountType, am.account_number AS strAccountNumber,");
					queryBuilder.append(" am.cust_id AS strCustId, am.closing_balance AS strClosingBalance,");
					queryBuilder.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, ");
					queryBuilder.append("am.cid AS strCid, am.bid AS strBid ");
					queryBuilder.append("FROM account_master am ");
//					queryBuilder.append("INNER JOIN montra_account_master mam ");
//					queryBuilder.append("ON am.account_type = mam.account_type ");
//					queryBuilder.append("Where am.cust_id = mam.cust_id ");
			  
			  List<AccountCreation> getAccountBalanceList = jdbcTemplate.query(queryBuilder.toString(),
						new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
						new Object[] { });
		
		       return getAccountBalanceList;
	   }
	catch (Exception e) 
	{
		e.printStackTrace();
		System.out.println("AccountMasterDaoImpl.getAccoutBalanceList()"+e);
		amsLogger.writeInfoLog("Exception in getAccoutBalanceList::"+e);
		amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
	}
		return null;
	}

	@Override
	public void updateAccountMasterBlance(AccountMaster recpAccountMasterData) 
	{
		String sqlUpdateQuery = "UPDATE account_master SET closing_balance=? "
				+ " WHERE account_number = ? AND account_type = ?";
		try 
		{
			int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] 
		{
					recpAccountMasterData.getStrClosingBalance(),
					recpAccountMasterData.getStrAccountNumber(),
					recpAccountMasterData.getStrAccountType()
		});
		} 
		catch (Exception e) 
		{
			System.out.println(ExceptionUtils.getStackTrace(e));
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
			}
	
	@Override
	public ProcessWebResponse getIssuedAccuntBasedOnCardLinkedPaginationData(AccountCreation accountCreation,long pageno, long rwcount)
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			StringBuilder cardLinkedAccountIssueSearch = new StringBuilder("SELECT id AS strID, account_type AS strAccountType, account_number AS strAccountNumber, ");
			cardLinkedAccountIssueSearch.append("title AS strTitle, first_name AS strFirstName, middle_name AS strMiddleName, ");
			cardLinkedAccountIssueSearch.append("last_name AS strLastName, gender AS strGender, dob AS strDOB, ");
			cardLinkedAccountIssueSearch.append("address1 AS strAddress1, address2 AS strAddress2, address3 AS strAddress3, pincode AS strPinCode, ");
			cardLinkedAccountIssueSearch.append("mobile_no AS strMobileNo, phone_no AS strPhoneNo, email AS strEmailID, "); 
			cardLinkedAccountIssueSearch.append( "city AS strCity, state AS strState, country AS strCountry, created_by AS strCreatedBy, ");
			cardLinkedAccountIssueSearch.append("status AS strStatus, is_instant_account As strIsInstantAccount ");
			cardLinkedAccountIssueSearch.append( "from account_master WHERE Is_linked_with_card = ?  order by id desc LIMIT "+pageno+" OFFSET "+rwcount+"");
			
			System.out.println(cardLinkedAccountIssueSearch);
			List<AccountCreation> AccountCreationData = this.jdbcTemplate.query(cardLinkedAccountIssueSearch.toString(), (RowMapper<AccountCreation>) new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class), 
					new Object[] 
				   {
					 accountCreation.getStrIsLinkedwithCard()			
					});
			if (AccountCreationData.isEmpty())
			{
				processResponse.setMessage("Data Not Found");
				processResponse.setCode("E0000");
				processResponse.setStatus("failed");
			}
			else 
			{
				processResponse.setAccountCreationList(AccountCreationData);
				processResponse.setTotalElementsSize(Double.valueOf(AccountCreationData.size()));
				processResponse.setCode("S0000");
				processResponse.setStatus("success");
				return processResponse;
			}
		}
		catch (Exception e) 
		{
			processResponse.setMessage("Internal Server Error");
			processResponse.setCode("E0000");
			processResponse.setStatus("failed");
			e.printStackTrace();
		}
		return processResponse;
	}
	
	@Override
	public ProcessWebResponse getAccountInformationListPaginationData(AccountCreation accountCreation, long pageno,long rwcount) 
	{	
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{	
			Criteria criteria = createEntityCriteria();
			if (accountCreation.getStrParticipantID()!=null && accountCreation.getStrParticipantID().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strParticipantID", accountCreation.getStrParticipantID()));
			}
			if (accountCreation.getStrAccountType()!=null && accountCreation.getStrAccountType().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
			}
			if (accountCreation.getStrAccountNumber()!=null && accountCreation.getStrAccountNumber().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strAccountNumber", accountCreation.getStrAccountNumber()));
			}
			if (accountCreation.getStrCustId()!=null && accountCreation.getStrCustId().trim().length() > 0)
			{
				criteria.add(Restrictions.eq("strCustId", accountCreation.getStrCustId()));
		
			}
			List<AccountCreation> listData = (List<AccountCreation>) criteria.list();
			if (listData.isEmpty()) {
				processResponse.setMessage("Data Not Found");
			}
			else {
				processResponse.setAccountCreationList(listData);
				processResponse.setTotalElementsSize(Double.valueOf(listData.size()));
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
	
	// Added by Sunil Y , For Dormancy Process , Start
		@Override
		public List<AccountCreation> getActiveAccountList(AccountCreation accountCreation)
		{
			try 
			{
				Criteria criteria = createEntityCriteria();
				if(accountCreation.getStrStatus() != null && accountCreation.getStrStatus().trim().length() > 0) 
				{
				   criteria.add(Restrictions.eq("strStatus",accountCreation.getStrStatus()));
				}
				if (accountCreation.getLastTxnDate()!=null)
				{
					criteria.add(Restrictions.eq("lastTxnDate", accountCreation.getLastTxnDate()));
				}
				
					
			
				List<AccountCreation>creditcardInterestData= (List<AccountCreation>) criteria.list();
				if (creditcardInterestData !=null && creditcardInterestData.size() > 0) 
				{
					return creditcardInterestData;
				}
			} 
			catch (Exception e) 
			{
				amsLogger.writeInfoLog("Exception in getAccountCreditcardBalance::"+e);
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}

			return null;
		}
		// Added by Sunil Y , For Dormancy Process , End

		@Override

		public int updateAccountMasterForDormancy(AccountCreation accountCreation)
		{
			try
			{
				int count = this.jdbcTemplate.update("UPDATE account_master SET status = ?,dormant_marked_date = ? WHERE account_number = ? ",
						new Object[]
						{ 	
							accountCreation.getStrStatus(),
							accountCreation.getDormantMarkedDate(),
							accountCreation.getStrAccountNumber()
						});
				amsLogger.writeInfoLog("Count updateBalnceLimitValues()" + count);
				return count;
			}
			catch (Exception e)

			{

				amsLogger.writeInfoLog("Exception occured::"+ExceptionUtils.getStackTrace(e));

			}

			return 0;

		}

		@Override
		public int updateAccountMasterForDormant(AccountCreation accountCreation) 
		{
			String sqlUpdateQuery = "UPDATE account_master SET dormant_marked_date = ? , dormant_released_date = ? , status = ?  "
					+ " WHERE account_number = ? ";
			try 
			{
				int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] 
						{
							accountCreation.getDormantMarkedDate(),
							accountCreation.getDormantReleasedDate(),
							accountCreation.getStrStatus(),
							accountCreation.getStrAccountNumber()
						});
				
				System.out.println(sqlUpdateQuery);
				return count;

			} 
			catch (Exception e) 
			{
				e.printStackTrace();
			System.out.println(e.getMessage().toString());	
			}
			return 0;

		}

		@Override
		public void updateLastTxnDate(AccountCreation accountCreation)
		{
			String sqlUpdateQuery = "UPDATE account_master SET last_txn_date = ? "
					+ " WHERE account_number = ? ";
			try 
			{	
				int count = this.jdbcTemplate.update(sqlUpdateQuery, new Object[] 
						{
							accountCreation.getLastTxnDate(),
							accountCreation.getStrAccountNumber()
						});
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
			System.out.println(e.getMessage().toString());	
			}
		}

		@Override
		public ProcessWebResponse getAccountInformationListByTypesPaginationData(AccountCreation accountCreation,long pageno, long rwcount) 
		{
			ProcessWebResponse processResponse = new ProcessWebResponse();
			try
			{
				Criteria criteria = createEntityCriteria();
				if (rwcount == 0) {
				    rwcount = 10;
				}
				 
		//		long firstResult = (pageno * rwcount) - rwcount;
				criteria.setFirstResult((int)pageno);
				criteria.setMaxResults((int)rwcount);
				
				if (accountCreation.getStrParticipantID()!=null && accountCreation.getStrParticipantID().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("strParticipantID", accountCreation.getStrParticipantID()));
				}
				if (accountCreation.getStrIsInstantAccount()!=null && accountCreation.getStrIsInstantAccount().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("strIsInstantAccount", accountCreation.getStrIsInstantAccount()));
				}
				if (accountCreation.getStrAccountType()!=null && accountCreation.getStrAccountType().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
				}
				if (accountCreation.getStrMobileNo()!=null && accountCreation.getStrMobileNo().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("strMobileNo", accountCreation.getStrMobileNo()));
				}
				if (accountCreation.getStrCustId()!=null && accountCreation.getStrCustId().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("strCustId", accountCreation.getStrCustId()));
				}
				if (accountCreation.getStrAccountType() !=null && accountCreation.getStrAccountType().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("strAccountType", accountCreation.getStrAccountType()));
				}
				if (accountCreation.getStrAccountNumber()!=null && accountCreation.getStrAccountNumber().trim().length() > 0)
				{
					criteria.add(Restrictions.eq("strAccountNumber", accountCreation.getStrAccountNumber()));
				}
				
				List<AccountCreation> listData2 = (List<AccountCreation>) criteria.list();
				if (listData2 !=null && listData2.size() > 0) 
				{
					processResponse.setAccountCreationList(listData2);
					processResponse.setTotalElementsSize(Double.valueOf(listData2.size()));
					return processResponse;
					
				}
				else {
					processResponse.setMessage("Data Not Found");
				}
			
			}
			catch (Exception e) 
			{
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			return processResponse;
		}
		
		@Override
		public ProcessWebResponse getAccoutBalanceList(AccountCreation accountCreation,String pageNo, int rwCount)
		{
			ProcessWebResponse processResponse = new ProcessWebResponse();
			try {
				StringBuilder queryBuilder = new StringBuilder("SELECT ");
						queryBuilder.append(" (SELECT COUNT(*) from account_master ");
						queryBuilder.append( ") AS strTotalCount,");
						queryBuilder.append("'"+accountCreation.getDate()+"' AS date, '"+accountCreation.getTime()+"' AS time, ");
						queryBuilder.append("am.account_type AS strAccountType, am.account_number AS strAccountNumber,");
						queryBuilder.append(" am.cust_id AS strCustId, am.closing_balance AS strClosingBalance,");
						queryBuilder.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, ");
						queryBuilder.append("am.cid AS strCid, am.bid AS strBid ");
						queryBuilder.append("FROM account_master am ");
						queryBuilder.append("LIMIT "+pageNo+" OFFSET "+rwCount+" ");
				  List<AccountCreation> getAccountBalanceList = jdbcTemplate.query(queryBuilder.toString(),
							new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),
							new Object[] { 
							}
							);
				  System.out.println("SQL:::::"+queryBuilder.toString());
				  if (getAccountBalanceList.isEmpty()) {
						processResponse.setMessage("Data Not Found");
						processResponse.setCode("E0000");
						processResponse.setStatus("Failed");
					}
					else {
						processResponse.setCode("S0000");
						processResponse.setAccountCreationList(getAccountBalanceList);
						processResponse.setTotalElementsSize(getAccountBalanceList.get(0).getStrTotalCount());
						return processResponse;
					}
				
		   }
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("AccountMasterDaoImpl.getAccoutBalanceList()"+e);
			amsLogger.writeInfoLog("Exception in getAccoutBalanceList::"+e);
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
			return processResponse;
		}

		@Override
		public AccountCreation getAccountDetails(AccountCreation accountMaster) {
			try 
			{
				StringBuilder queryBuilder = new StringBuilder("SELECT am.id AS strID, am.cid AS cid, am.bid AS bid, CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName, am.status AS strStatus, am.account_number AS strAccountNumber, atym.account_type_category AS strAccountTypeCategory, am.first_name AS strFirstName, ");
				queryBuilder.append("email AS strEmailID, am.middle_name AS strMiddleName, am.last_name AS strLastName, atym.allow_load_cash AS strAllowLoadCash, am.load_count AS strLoadCount, am.pre_cred_amount AS strPreCredAmount, am.ear_mark_amount AS strEarMarkAmount, am.account_type AS strAccountType,");
				queryBuilder.append("am.closing_balance AS strClosingBalance, atym.category_type AS strAccountCategory, atym.gl_account_type AS strGLAccountType from account_master am INNER JOIN account_type_master atym ");
				queryBuilder.append("ON am.account_type = atym.account_type ");
				queryBuilder.append("WHERE am.account_number like '%"+accountMaster.getStrAccountNumber()+"%'");
				
				if (accountMaster.getStrAccountType()!=null && accountMaster.getStrAccountType().trim().length() > 0)
				{
					queryBuilder.append("  and am.account_type = '"+accountMaster.getStrAccountType()+"'");
				}
				
				amsLogger.writeInfoLog("In getAccountDetails Query::"+queryBuilder.toString());
				
				List<AccountCreation> accountMasters  = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class), new Object[]  {});
				if (accountMasters!=null && accountMasters.size() > 0) 
				{
					return accountMasters.get(0);
				}	
			} 
			catch (Exception e) {
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			return null;
		}
     
		@Override
		public AccountCreation getAccountInformationForLinkage(AccountCreation accountCreation) 
		{
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT id AS strID, account_type AS strAccountType, account_number AS strAccountNumber, ");
			queryBuilder.append("title AS strTitle, first_name AS strFirstName, middle_name AS strMiddleName,");
			queryBuilder.append("last_name AS strLastName, gender AS strGender, dob AS strDOB,");
			queryBuilder.append("address1 AS strAddress1, address2 AS strAddress2, address3 AS strAddress3, pincode AS strPinCode,");
			queryBuilder.append("mobile_no AS strMobileNo, phone_no AS strPhoneNo, email AS strEmailID,");
			queryBuilder.append("city AS strCity, state AS strState, country AS strCountry, created_by AS strCreatedBy,");
			queryBuilder.append("status AS strStatus, is_instant_account As strIsInstantAccount");
			queryBuilder.append("from account_master WHERE account_type = ? AND account_number = ? ");
			
			List<AccountCreation> accountCretion  = jdbcTemplate.query(queryBuilder.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class), new Object[]  
			{ 
			});
			amsLogger.writeInfoLog(queryBuilder.toString());
			if (accountCretion!=null && accountCretion.size() > 0) 
			{
				return accountCretion.get(0);
			}	
		} 
		catch (Exception e) {
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return accountCreation;
	}
		
		//added by ankit for Dashboard- [start]
		
		
		
		
		
		@Override
		public Integer getTotalAccountCountByAccountStatus(AccountCreation accountCreation) {
			try 
			{
				StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(account_number)");
				queryBuilder.append("FROM account_master "); 
				queryBuilder.append(
						"WHERE status = '" + accountCreation.getStrStatus().trim() + "' ");
				if(accountCreation.getFromDate().trim() != null && accountCreation.getToDate().trim() != null
						&& !accountCreation.getFromDate().trim().isEmpty() && !accountCreation.getToDate().trim().isEmpty())
				{
				queryBuilder.append("AND creation_date BETWEEN '" + accountCreation.getFromDate().trim() + " 00:00:00' ");
				queryBuilder.append("AND '" + accountCreation.getToDate().trim() + " 23:59:59'");
				}
				Integer queryForObject = jdbcTemplate.queryForObject(queryBuilder.toString(), Integer.class);
				return queryForObject;
				
			} 
			catch (Exception e) {
				amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
			}
			return 0;
		}
		
		
		@Override
		public Map<String,Object> getTotalBalanceAndCountByAccountType(String accountType,String fromDate, String toDate)
		{
			try
			{
				StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(*) AS totalAccountCount, ");
				queryBuilder.append("CAST(COALESCE(SUM(closing_balance), 0) AS DECIMAL(20, 2)) AS totalClosingBalance ");
				queryBuilder.append("FROM account_master ");
				queryBuilder.append("WHERE account_type = '" + accountType.trim() + "' ");
				
				if(fromDate != null && toDate!= null && !fromDate.trim().isEmpty() && !toDate.trim().isEmpty())
				{
					queryBuilder.append("AND creation_date BETWEEN '" + fromDate + " 00:00:00' ");
					queryBuilder.append("AND '" + toDate + " 23:59:59'");
				}
				Map<String, Object> result = jdbcTemplate.queryForMap(queryBuilder.toString());
				return result;	
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}
		
		@Override
		public Map<String,Object> getTotalBalanceAndCountByAccountTypeOnDate(String accountType,
				String fromDate , String toDate)
		{
			try
			{
				StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(*) AS totalAccountCount, ");
				queryBuilder.append("CAST(COALESCE(SUM(closing_balance), 0) AS DECIMAL(20, 2)) AS totalClosingBalance ");
				queryBuilder.append("FROM account_master ");
				queryBuilder.append("WHERE account_type = '" + accountType.trim() + "' ");
				if(fromDate != null && toDate!= null && !fromDate.trim().isEmpty() && !toDate.trim().isEmpty())
				{
					queryBuilder.append("AND creation_date BETWEEN '" + fromDate + " 00:00:00' ");
					queryBuilder.append("AND '" + toDate + " 23:59:59'");
				}
				Map<String, Object> result = jdbcTemplate.queryForMap(queryBuilder.toString());
				return result;	
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return null;
		}
		//added by ankit for dashboard [end]

		@Override
		public Map<String, Object> getAllAccountTypeTransactionCount()
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT ");
			queryBuilder.append("COUNT(CASE WHEN ast.txn_mode = 'DEBIT' THEN 1 END) AS totalDebitTxnCount, ");
			queryBuilder.append("SUM(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount  ELSE 0 END) AS toalDebitTxnAmount, ");
			queryBuilder.append("COUNT(CASE WHEN ast.txn_mode = 'CREDIT' THEN 1 END) AS totalCreditTxnCount, ");
			queryBuilder.append("SUM(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount  ELSE 0 END) AS toalCreditTxnAmount ");
			queryBuilder.append("FROM account_statement AS ast");
			
			Map<String, Object> queryForMap = jdbcTemplate.queryForMap(queryBuilder.toString());
			
			Object object1 = queryForMap.get("totalDebitTxnCount");
			System.err.println("totalDebitTxnCount"+object1);
			Object object2 = queryForMap.get("toalDebitTxnAmount");
			System.err.println("toalDebitTxnAmount"+object2);
			Object object3 = queryForMap.get("totalCreditTxnCount");
			System.err.println("totalCreditTxnCount"+object3);
			Object object4 = queryForMap.get("toalCreditTxnAmount");
			System.err.println("toalCreditTxnAmount"+object4);
			Object object5 = queryForMap.get("totalDebitTxnCount");
			System.err.println(object5);
			
			return queryForMap;
			
			
		}
		
		@Override
		public Map<String, Object> getAccountTypeTransactionCount()
		{
			StringBuilder objectQuery = new StringBuilder("SELECT COUNT(txn_id) FROM account_tran_master");
			Object queryForObject = jdbcTemplate.queryForObject(objectQuery.toString(), Object.class);
			
			StringBuilder queryBuilder = new StringBuilder("SELECT ");
			queryBuilder.append("COUNT(CASE WHEN ast.txn_mode = 'DEBIT' THEN 1 END) AS totalDebitTxnCount, ");
			queryBuilder.append("SUM(CASE WHEN ast.txn_mode = 'DEBIT' THEN ast.transaction_amount  ELSE 0 END) AS toalDebitTxnAmount, ");
			queryBuilder.append("COUNT(CASE WHEN ast.txn_mode = 'CREDIT' THEN 1 END) AS totalCreditTxnCount, ");
			queryBuilder.append("SUM(CASE WHEN ast.txn_mode = 'CREDIT' THEN ast.transaction_amount  ELSE 0 END) AS toalCreditTxnAmount ");
			queryBuilder.append("FROM account_statement AS ast");
			Map<String, Object> queryForMap = jdbcTemplate.queryForMap(queryBuilder.toString());
			
			queryForMap.put("txnCount", queryForObject);
			Object object1 = queryForMap.get("totalDebitTxnCount");
			System.err.println("totalDebitTxnCount"+object1);
			Object object2 = queryForMap.get("toalDebitTxnAmount");
			System.err.println("toalDebitTxnAmount"+object2);
			Object object3 = queryForMap.get("totalCreditTxnCount");
			System.err.println("totalCreditTxnCount"+object3);
			Object object4 = queryForMap.get("toalCreditTxnAmount");
			System.err.println("toalCreditTxnAmount"+object4);
			Object object5 = queryForMap.get("txnCount");
			System.err.println(object5);
			return queryForMap;
		}

				
		//added by ankit for dashboard [start]
		//only two methods are useful
		//changed as per requirement
		@Override
		public Integer getTotalAccountCount(AccountCreation accountCreation)
		{

			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(account_number)");
			queryBuilder.append("FROM account_master "); 
			if(accountCreation.getFromDate() != null && !accountCreation.getFromDate().trim().isEmpty()
					&& accountCreation.getToDate() != null && !accountCreation.getToDate().trim().isEmpty())
			{
				queryBuilder.append("WHERE creation_date BETWEEN '" + accountCreation.getFromDate().trim() + " 00:00:00' ");
				queryBuilder.append("AND '" + accountCreation.getToDate().trim() + " 23:59:59'");
			}
			Integer queryForObject = jdbcTemplate.queryForObject(queryBuilder.toString(), Integer.class);
			return queryForObject;
		}
		
				@Override
				public List<Map<String, Object>> getTotalAccountCountList(AccountCreation accountCreation)
				{
					try 
					{
						final String Active = "Active";
						final String Dormant = "Dormant";
						final String PreClosure = "PreClosure";
						final String Closed = "Closed";
						
						
						StringBuilder allQuery = new StringBuilder("SELECT ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+Active+"' THEN 1 ELSE 0 END),0) AS Active, ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+Dormant+"' THEN 1 ELSE 0 END),0) AS Dormant, ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+PreClosure+"' THEN 1 ELSE 0 END),0) AS PreClosure, ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+Closed+"'  THEN 1 ELSE 0 END),0) AS Closed ");
						allQuery.append("FROM ");
						allQuery.append("account_master ");
						
						List<Map<String, Object>> results = jdbcTemplate.queryForList(allQuery.toString());
						return results;
					} 
					catch (Exception e) {
						amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
					}
					return null;
				}
				
				@Override
				public List<Map<String, Object>> getTotalAccountCountListByDate(AccountCreation accountCreation) {
					try 
					{
						final String Active = "Active";
						final String Dormant = "Dormant";
						final String PreClosure = "PreClosure";
						final String Closed = "Closed";
						
						StringBuilder allQuery = new StringBuilder("SELECT ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+Active+"' THEN 1 ELSE 0 END),0) AS Active, ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+Dormant+"' THEN 1 ELSE 0 END),0) AS Dormant, ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+PreClosure+"' THEN 1 ELSE 0 END),0) AS PreClosure, ");
						allQuery.append("COALESCE(SUM(CASE WHEN status = '"+Closed+"'  THEN 1 ELSE 0 END),0) AS Closed ");
						allQuery.append("FROM ");
						allQuery.append("account_master ");
						allQuery.append("WHERE creation_date BETWEEN '" + accountCreation.getFromDate().trim() + " 00:00:00' ");
						allQuery.append("AND '" + accountCreation.getToDate().trim() + " 23:59:59'");
						//allQuery.append("GROUP BY status ");
						List<Map<String, Object>> results = jdbcTemplate.queryForList(allQuery.toString());
						return results;
					} 
					catch (Exception e) {
						amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
					}
					return null;
				}
				//only two methods are useful
				//added by ankit for dashboard [end]
				
				@Override
				public List<Map<String, Object>> getTotalAccountCountListNew(AccountCreation accountCreation)
				{
					System.out.print("accountCreation Obj ->"+accountCreation);
					try 
					{
						final String Active = "Active";
						final String Dormant = "Dormant";
						final String PreClosure = "PreClosure";
						final String Closed = "Closed";
						
						StringBuilder allQuery = new StringBuilder("SELECT ");
						allQuery.append("COUNT(am.`status`) AS totalCount ,");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+Active+"' THEN 1 ELSE 0 END),0) AS Active, ");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+Dormant+"' THEN 1 ELSE 0 END),0) AS Dormant, ");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+PreClosure+"' THEN 1 ELSE 0 END),0) AS PreClosure, ");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+Closed+"'  THEN 1 ELSE 0 END),0) AS Closed ");
						allQuery.append("FROM ");
						allQuery.append("account_master am");
						
						if(accountCreation.getFromDate() != null && !accountCreation.getFromDate().trim().isEmpty()
								&& accountCreation.getToDate() != null && !accountCreation.getToDate().trim().isEmpty())
						{
							//allQuery.append(" WHERE am.creation_date BETWEEN '" + accountCreation.getFromDate().trim() + "' ");
							//allQuery.append("AND '" + accountCreation.getToDate().trim() + "'");
							
							allQuery.append(" WHERE am.creation_date BETWEEN '" + accountCreation.getFromDate().trim() + " 00:00:00' ");
							allQuery.append("AND '" + accountCreation.getToDate().trim() + " 23:59:59'");
						}
						
						/*if(accountCreation.getNewfromDate() != null && !accountCreation.getNewfromDate().trim().isEmpty()
								&& accountCreation.getNewToDate() != null && !accountCreation.getNewToDate().trim().isEmpty())
						{
							//allQuery.append(" WHERE am.creation_date BETWEEN '" + accountCreation.getFromDate().trim() + "' ");
							//allQuery.append("AND '" + accountCreation.getToDate().trim() + "'");
							
							allQuery.append(" WHERE am.creation_date BETWEEN '" + accountCreation.getNewfromDate().trim() + " 00:00:00' ");
							allQuery.append("AND '" + accountCreation.getNewToDate().trim() + " 23:59:59'");
						}*/
						List<Map<String, Object>> results = jdbcTemplate.queryForList(allQuery.toString());
						
						System.out.print("getTotal Count Query ===>>"+allQuery.toString());
						return results;
					} 
					catch (Exception e) {
						amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
					}
					return null;
				}
				
				//added by ankit for graph
				@Override
				public List<Map<String, Object>> getTotalAccountCountListNewForGraph(AccountCreation accountCreation) {
					try 
					{
						final String Active = "Active";
						final String Dormant = "Dormant";
						final String PreClosure = "PreClosure";
						final String Closed = "Closed";
						
						StringBuilder allQuery = new StringBuilder("SELECT ");
						allQuery.append("COUNT(am.`status`) AS totalCount ,");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+Active+"' THEN 1 ELSE 0 END),0) AS Active, ");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+Dormant+"' THEN 1 ELSE 0 END),0) AS Dormant, ");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+PreClosure+"' THEN 1 ELSE 0 END),0) AS PreClosure, ");
						allQuery.append("COALESCE(SUM(CASE WHEN am.status = '"+Closed+"'  THEN 1 ELSE 0 END),0) AS Closed ");
						allQuery.append("FROM ");
						allQuery.append("account_master am");
						if(accountCreation.getFromDate() != null && !accountCreation.getFromDate().trim().isEmpty()
								&& accountCreation.getToDate() != null && !accountCreation.getToDate().trim().isEmpty())
						{
							//allQuery.append(" WHERE am.creation_date BETWEEN '" + accountCreation.getFromDate().trim() + "' ");
							//allQuery.append("AND '" + accountCreation.getToDate().trim() + "'");
							
							allQuery.append(" WHERE am.creation_date BETWEEN '" + accountCreation.getFromDate().trim() + " 00:00:00' ");
							allQuery.append("AND '" + accountCreation.getToDate().trim() + " 23:59:59'");
						}
						List<Map<String, Object>> results = jdbcTemplate.queryForList(allQuery.toString());
						
						return results;
					} 
					catch (Exception e) {
						amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
					}
					return null;
				}
				
				//added by ankit for graph

				@Override
				public ProcessWebResponse getacctBalanceSearchList(String keyword,String pageno,int rwcount)  
				{
					ProcessWebResponse processResponse = new ProcessWebResponse();
					try
					{
						StringBuilder sqlQuery = new StringBuilder();

				        sqlQuery.append("SELECT ");
				        sqlQuery.append("(SELECT COUNT(*) FROM account_master am ");
				        sqlQuery.append("WHERE am.account_type LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.account_number LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.cust_id LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.closing_balance LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.cid LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.bid LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append(") AS strTotalCount,");
				        sqlQuery.append("am.account_type AS strAccountType,");
				        sqlQuery.append("am.account_number AS strAccountNumber,");
				        sqlQuery.append("am.cust_id AS strCustId,am.closing_balance AS strClosingBalance,");
				        sqlQuery.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName,");
				        sqlQuery.append("am.cid AS strCid, am.bid AS strBid ");
				        sqlQuery.append("FROM account_master am ");
				        sqlQuery.append("WHERE am.account_type LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.account_number LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.cust_id LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.closing_balance LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.cid LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("OR am.bid LIKE '%").append(keyword).append("%' ");
				        sqlQuery.append("order by am.cust_id desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
						
						System.out.println("Check Query Dispaly::"+sqlQuery);
						List<AccountCreation> acctBalanceSearchList = this.jdbcTemplate.query(sqlQuery.toString(),
						new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),new Object[] {});
						if (acctBalanceSearchList.isEmpty())
						 {
								processResponse.setMessage("Data Not Found");
								processResponse.setStatus("Failed");
								processResponse.setCode("E0000");
						 }
						 else
						 {
								processResponse.setCode("S0000");
								processResponse.setAcctBalanceSearchList(acctBalanceSearchList);
								processResponse.setTotalElementsSize(acctBalanceSearchList.get(0).getStrTotalCount());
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
	public ProcessWebResponse getInstantAcctSearchList(String keyword, String pageno, int rwcount) 
	{
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
			   StringBuilder sqlQuery = new StringBuilder();
			    sqlQuery.append("SELECT ");
		        sqlQuery.append("(SELECT COUNT(*) FROM account_master AS am  ");
		        sqlQuery.append("WHERE am.account_type LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR am.account_number LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR am.first_name LIKE '%").append(keyword).append("%') AS strTotalCount, ");
		        sqlQuery.append("am.account_type AS strAccountType,am.account_number AS strAccountNumber, ");
		        sqlQuery.append("CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strAccountHolderName ");
		        sqlQuery.append("FROM account_master AS am ");
		        sqlQuery.append("WHERE am.account_type LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR am.account_number LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("OR am.first_name LIKE '%").append(keyword).append("%' ");
		        sqlQuery.append("order by am.account_type desc LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
			System.out.println("Check Query Dispaly::"+sqlQuery);
			List<AccountCreation> viewInstantAcct = this.jdbcTemplate.query(sqlQuery.toString(),
			new BeanPropertyRowMapper<AccountCreation>(AccountCreation.class),new Object[] {});
		    if (viewInstantAcct.isEmpty())
			 {
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			 }
			 else
			 {
					processResponse.setCode("S0000");
				    processResponse.setViewInstantAcct(viewInstantAcct);
					processResponse.setTotalElementsSize(viewInstantAcct.get(0).getStrTotalCount());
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


