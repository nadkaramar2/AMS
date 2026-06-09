package ams.cms.dao.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ams.cms.model.AccountTypeMaster;
//import ams.speta.usermgtsdk.constant.UserConstant;
import ams.cms.model.UserLogin;
import ams.cms.dao.UserLoginDao;
import ams.cms.dao.generic.AbstractGenericDao;

@Repository
public class UserLoginDaoImpl extends AbstractGenericDao<UserLogin> implements UserLoginDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate; 
	
	@SuppressWarnings("unchecked")
	@Override
	public List<UserLogin> getUserLoginList(String userId){
		
		Criteria crit = createEntityCriteria();
		
		crit.add(Restrictions.eq("userId",userId));
		return crit.list();	
		
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<UserLogin> getUserLoginDetail(String sessionId) {
		
		Criteria crit = createEntityCriteria();
		
		crit.add(Restrictions.eq("sessionId",sessionId));
		
		return crit.list();	
	}

	@Override
	public UserLogin getLastUserLogin(String userId) {
		
		UserLogin userLogin = null;
		
		try{
			Criteria crit = createEntityCriteria();
			
			crit.add(Restrictions.eq("userId", userId));
			
			crit.addOrder(Order.desc("id"));
			
			crit.setMaxResults(1);
			
			userLogin = (UserLogin) crit.uniqueResult();
			
			
		}catch(Exception e){
			e.printStackTrace();
		}

		return userLogin;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<UserLogin> getUserLoginDetail(String userId, String sessionId) {
		
		Criteria crit = createEntityCriteria();
		crit.add(Restrictions.eq("userId",userId));
		crit.add(Restrictions.eq("sessionId",sessionId));
		crit.add(Restrictions.eq("status","A"));
		
		return crit.list();	
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public int updateUserLogin(UserLogin userLogin) {
		String sql = "UPDATE user_login SET logout_time = ?,status = ? WHERE session_id = ?";
		int update = this.jdbcTemplate.update(sql,
				new Object[] { userLogin.getLogoutTime(),userLogin.getStatus(),userLogin.getSessionId() });

		return update;
	}
	
	@Override
	public UserLogin getUserLastLoginDate(UserLogin userLogin) {
		try
		{
	        List<UserLogin> userLastLogin = this.jdbcTemplate.query(
					"SELECT logout_time as logoutTime FROM user_login WHERE user_id = ? AND STATUS = 'I' ORDER BY logout_time DESC ;"
					,
					(RowMapper) new BeanPropertyRowMapper(UserLogin.class),
					new Object[] 
					{
							userLogin.getUserId()
					}
					);
					
	        if(userLastLogin!=null && userLastLogin.size() > 0)
	        {
	        	userLogin = userLastLogin.get(0);
	        }
	        return userLogin;
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
     return null;
  }

	//created new
	@Override
	public void updateUserLogoutTimeAndTerminate(String strUserId) 
	{
		Date date = new Date();
		String sql = "UPDATE user_login SET logout_time = ?,status = ? WHERE user_id = ?";
		int update = this.jdbcTemplate.update(sql,
				new Object[] { date,"T",strUserId });
		//return update;
	}
	
	
	@Override
	public void updateInactiveStatus(String strUserId) 
	{
		Date date = new Date();
		String sql = "UPDATE user_login SET logout_time = ?,status = ? WHERE user_id = ?";
		int update = this.jdbcTemplate.update(sql,
				new Object[] { date,"I",strUserId });
		//return update;
	}
	//created new
}
