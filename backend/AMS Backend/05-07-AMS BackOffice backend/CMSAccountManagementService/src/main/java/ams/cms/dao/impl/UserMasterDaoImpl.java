package ams.cms.dao.impl;

import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.model.PreAccountMaster;
import ams.cms.dao.UserMasterDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.logger.AMSLogger;
import ams.cms.model.UserMaster;
import ams.cms.util.EncryptDecryptUtil;
import ams.cms.util.ProcessWebResponse;

@Service
public class UserMasterDaoImpl extends AbstractGenericDao<UserMaster> implements UserMasterDao {

	private AMSLogger amsLogger = AMSLogger.getInstance(UserMasterDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	EncryptDecryptUtil encryptDecryptUtil;
	
	@Override
	public UserMaster getUserInformationByUserId(UserMaster userMaster) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT role_id as strRoleId, user_id as strUserId, email as strEmailID, ");
			queryBuilder.append("password as strPassword ,CONCAT_WS(' ', am.first_name, am.middle_name, am.last_name) AS strUsername, ");
			queryBuilder.append("email as strEmailID, mobile_no as strMobileNo, last_login_date as strLastLoginDate, session_id as strSessionId ,participant_id as strParticipantId ");
			queryBuilder.append("FROM user_master AS am WHERE user_id = '" + userMaster.getStrUserId() + "'");
			System.out.println(queryBuilder.toString());
			
			List<UserMaster> userMasterList = jdbcTemplate.query(queryBuilder.toString(),
					new BeanPropertyRowMapper<UserMaster>(UserMaster.class), new Object[] {});
			
			if (userMasterList != null && userMasterList.size() > 0) 
			{
				return userMasterList.get(0);
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public int UpdateLastLoginDateWithSessionId(UserMaster userMaster) 
	{
		int count = 0;
		try 
		{
			 count = this.jdbcTemplate.update("UPDATE user_master "
					+ "SET "
					+ "session_id = ?, last_login_date = ?, jwtToken = ? "
					+ "WHERE user_id = ? ",
					new Object[] 
					{ 	
						userMaster.getStrSessionId(),
						userMaster.getStrLastLoginDate(),
						userMaster.getStrJwtToken(),
						userMaster.getStrUserId()
					});
			amsLogger.writeInfoLog("Count updateTotalOutstanding()" + count);
			return count;
		}
		catch (Exception e) 
		{
			System.out.println(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}

	@Override
	public String userRole(String user) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT role_id as strRoleId ");
			queryBuilder.append("FROM user_master AS am WHERE user_id = '" + user + "'");
			
			String userRole = jdbcTemplate.queryForObject(queryBuilder.toString(),
					String.class, new Object[] {
							
					});
			if(userRole != null && userRole.length() > 0)
			{
				return userRole;
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
	
	@Override
	public int isAlreasyExistsUserId(UserMaster userMaster) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(user_id) AS strUserId from user_master WHERE user_id = ? ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] {
							userMaster.getStrUserId()
							
					});
			if(Count > 0)
			{
				return Count;
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
		}
		return 0;
	}

	@Override
	public int updateUserPassword(UserMaster userMaster) {
		int count = 0;
		try 
		{
			 count = this.jdbcTemplate.update("UPDATE user_master "
					+ "SET "
					+ "password = ? "
					+ "WHERE user_id = ? ",
					new Object[] 
					{ 	
						encryptDecryptUtil.encrypt(userMaster.getStrPassword()),
						userMaster.getStrUserId()
					});
			amsLogger.writeInfoLog("Count updateTotalOutstanding()" + count);
			return count;
		}
		catch (Exception e) 
		{
			System.out.println(e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return count;
	}
	
	//created new for login logout
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public UserMaster getUserMasterBasedOnUserName(UserMaster userMaster)
	{
		try 
		{
//			String sql = "SELECT id as strID, isWeb as strIsWeb, mobile_no AS strMobileNo, email_id AS strEmailID,"
//					+ " password AS strPassword "
//					+ "FROM pre_account_master where mobile_no = ?";
			
//			StringBuilder sql = new StringBuilder("SELECT pam.id as strID, isWeb as strIsWeb, pam.mobile_no AS strMobileNo, pam.email_id AS strEmailID, ");
//			sql.append("pam.password AS strPassword, um.user_id AS userName,um.role_id as strRoleId FROM pre_account_master AS pam INNER JOIN user_master um ON ");
//			sql.append("pam.mobile_no = um.mobile_no WHERE um.user_id = ? ");
			
			StringBuilder sqlUserMaster = new StringBuilder("SELECT um.id as strID, 'Y' as strIsWeb, um.mobile_no AS strMobileNo, um.email AS strEmailID, ");
			sqlUserMaster.append("um.password AS strPassword, um.user_id AS strUserName,um.role_id as strRoleId  ");
			sqlUserMaster.append("FROM user_master um WHERE um.user_id = ? ");
			
			List<UserMaster> userMasterList = this.jdbcTemplate.query(sqlUserMaster.toString(),
					 (RowMapper) new BeanPropertyRowMapper(UserMaster.class),
						new Object[] 
						{
							userMaster.getStrUserId()
						} 
					);
			if(userMasterList!=null && userMasterList.size() >0 ) 
			{
				userMaster = userMasterList.get(0);
			}
			return userMaster;
		} 
		catch (Exception e)
		{
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return null;
	}

	//created new
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public List<UserMaster> getAllUsers(UserMaster userMaster) {
		StringBuilder getAllUsersQuery = new StringBuilder("SELECT um.user_id AS strUserId ");
		getAllUsersQuery.append("FROM user_master um WHERE um.participant_id = '" + userMaster.getStrParticipantId() + "' ");
		System.out.println(getAllUsersQuery.toString());
		if(userMaster.getStrFromDate() !=null &&  userMaster.getStrToDate() != null)
		{
			getAllUsersQuery.append("AND rm.created_date BETWEEN '" + userMaster.getStrFromDate().trim() + " 00:00:00' ");
			getAllUsersQuery.append("AND '" + userMaster.getStrToDate().trim() + " 23:59:59' ");
		}
		List<UserMaster> userMasterList = this.jdbcTemplate.query(getAllUsersQuery.toString(),
				 (RowMapper) new BeanPropertyRowMapper(UserMaster.class),
					new Object[] 
					{}
				);
		return userMasterList;
	}
	//created new

	@Override
	public ProcessWebResponse getAllUserInformationPaginationResponse(UserMaster userMaster, String pageno,
			String rwcount) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try 
		{
//			StringBuilder allUsersQuery = new StringBuilder("SELECT ");
//			allUsersQuery.append("um.user_id AS strUserId, um.role_id AS strRoleId , um.user_name AS strUserName,");
//			allUsersQuery.append("um.title AS strTitle , um.first_name AS strFirstName, um.middle_name AS strMiddleName,");
//			allUsersQuery.append("um.last_name AS strLastName , um.gender AS strGender, um.email AS strEmailID ,");
//			allUsersQuery.append("um.mobile_no AS strMobileNo, um.address1 AS strAddress1 , um.address2 AS strAddress2,");
//			allUsersQuery.append("um.address3 AS strAddress3, um.pincode AS strPinCode, um.city AS strCity, um.state AS strState,");
//			allUsersQuery.append("um.country AS strCountry, um.created_date AS strCreatedDate, um.created_by AS strCreatedBy,");
//			allUsersQuery.append("um.participant_id AS strParticipantName ");
//			allUsersQuery.append("FROM user_master um ");
//			allUsersQuery.append("WHERE ");
			
			StringBuilder allUsersQuery = new StringBuilder("SELECT ");
			allUsersQuery.append("um.user_id AS strUserId, um.role_id AS strRoleId ,");
			allUsersQuery.append("um.first_name AS strFirstName, um.middle_name AS strMiddleName,");
			allUsersQuery.append("um.last_name AS strLastName ,um.created_date AS strCreatedDate, ");
			allUsersQuery.append("ul.login_time AS strLoginDateTime , ul.active_time AS strLoginAciveTime,");
			allUsersQuery.append("ul.logout_time AS strLogoutDateTime , ul.`status` AS strUserStatus,");
			allUsersQuery.append("um.participant_id AS strParticipantName FROM user_master um ");
			allUsersQuery.append("INNER JOIN user_login ul ON ul.user_id = um.user_id ");
			allUsersQuery.append("WHERE ");
			allUsersQuery.append("um.created_date BETWEEN '" + userMaster.getStrFromDate().trim() + " 00:00:00' ");
			allUsersQuery.append("AND '" + userMaster.getStrToDate().trim() + " 23:59:59' ");
 
			//scenarion 1 All ANd ALL
			if(userMaster.getStrRoleId().equals("ALL") && userMaster.getStrUserId().equals("ALL"))
			{
				
			}
			else if(userMaster.getStrRoleId().equals("ALL") && userMaster.getStrUserId() != null)
			{
				allUsersQuery.append("AND um.user_id = '"+userMaster.getStrUserId()+"' ");
			}
			else if(userMaster.getStrRoleId() != null && userMaster.getStrUserId().equals("ALL"))
			{
				allUsersQuery.append("AND um.role_id = '"+userMaster.getStrRoleId()+"' ");
			}
			else if(userMaster.getStrRoleId() != null && userMaster.getStrUserId() != null)
			{
				allUsersQuery.append("AND um.user_id = '"+userMaster.getStrUserId()+"' ");
				allUsersQuery.append("AND um.role_id = '"+userMaster.getStrUserId()+"' ");
			}
			allUsersQuery.append("order by um.created_date DESC LIMIT "+pageno+" OFFSET "+rwcount+" ");
			
			System.err.println(allUsersQuery.toString());
			List<UserMaster> userList = this.jdbcTemplate.query(allUsersQuery.toString(),
			new BeanPropertyRowMapper<UserMaster>(UserMaster.class),
			new Object[] {});
			if (userList.isEmpty())
			{
					processResponse.setMessage("Data Not Found");
					processResponse.setStatus("Failed");
					processResponse.setCode("E0000");
			}
			 else
			{
					processResponse.setCode("S0000");
					processResponse.setUserList(userList);
					//processResponse.setTotalElementsSize(userList.get(0).getStrTotalCount());
					processResponse.setTotalElementsSize(Double.valueOf(userList.size()));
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
 