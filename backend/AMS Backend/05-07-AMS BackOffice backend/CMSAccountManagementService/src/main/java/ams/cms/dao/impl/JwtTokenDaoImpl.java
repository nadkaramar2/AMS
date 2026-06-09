package ams.cms.dao.impl;

import java.io.Serializable;
import java.util.List;

import ams.cms.api.model.AccountsInfoMaster;
import ams.cms.dao.JwtTokenDao;
import ams.cms.dao.MccWiseInterestDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.JwtToken;
import ams.cms.model.MccWiseInterestModel;
import ams.cms.model.TransactionTypeModel;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

@Repository
public class JwtTokenDaoImpl extends AbstractGenericDao<JwtToken> implements JwtTokenDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	String dformat = "yyyy/MM/dd HH:mm:ss";
	

	@Override
	public int getTokenByUserId(JwtToken jwtToken) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(user_id) AS userId from jwt_token WHERE user_id = ? ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] {
							jwtToken.getUserId()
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
	public JwtToken getTokenObjByCurrentToken(String jwtToken) {
		// TODO Auto-generated method stub
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT * from jwt_token WHERE token = ? ");
			
			List<JwtToken> jwtTokenList = jdbcTemplate.query(queryBuilder.toString(), new BeanPropertyRowMapper<JwtToken>(JwtToken.class), new Object[] { jwtToken });

			if(jwtTokenList.size() > 0)
			{
				return jwtTokenList.get(0);
			}
		} 
		catch (Exception e)
		{
			System.out.println(e.getMessage());
		}
		return null;
	}


	@Override
	public int getTokenCount(String jwtToken) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(token) from jwt_token WHERE token = ? ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] {
							jwtToken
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
	public int updatetokentime(String jwtToken, Date currentDateTime) 
	{	
		try
		{
			DateFormat dateFormat = new SimpleDateFormat(dformat);
			String currentDate = dateFormat.format(currentDateTime);
			
			StringBuilder queryBuilder = new StringBuilder("UPDATE jwt_token jwn set jwn.created_date_time = '"+currentDate+"' ");
			queryBuilder.append("Where jwn.token = '"+jwtToken+"' ");
			
			int Count = this.jdbcTemplate.update(queryBuilder.toString(), new Object[] {});
			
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
	public ProcessResponse deletetoken(String userId) 
	{
		ProcessResponse processResponse = new ProcessResponse();
		try
		{
			StringBuilder queryBuilder = new StringBuilder("DELETE FROM jwt_token WHERE user_Id = ? ");
			
			int Count = this.jdbcTemplate.update(queryBuilder.toString(), new Object[] { userId });
			
			if(Count > 0)
			{
				processResponse.setStatus("S0000");
				processResponse.setDesc("Token deleted successfully.");
			}
			else 
			{
				processResponse.setCode("E0000");
				processResponse.setDesc("No Token found with the given ID.");
			}
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return processResponse;
	}


	@Override
	public int countAllToken() {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT COUNT(token) from jwt_token ");
			
			int Count = jdbcTemplate.queryForObject(queryBuilder.toString(),
					Integer.class, new Object[] { });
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
	public List<JwtToken> selectAllToken() {
		try 
		{
			StringBuilder queryBuilder = new StringBuilder("SELECT * FROM jwt_token ");
			
			List<JwtToken> jwtTokenList = this.jdbcTemplate.query(queryBuilder.toString(),
				(RowMapper) new BeanPropertyRowMapper(JwtToken.class),
				new Object[] 
				{ }
			);
			return jwtTokenList;
		}
		catch(Exception ex)
		{
		    ex.printStackTrace();
		    System.out.println(ex);
		}
		return null;
	}


	@Override
	public int deleteExpiredToken(JwtToken jwtToken) {
		
		try
		{
			if(jwtToken != null && jwtToken.getToken()!= null && jwtToken.getToken().trim().length() > 0 )
			{
				StringBuilder queryBuilder = new StringBuilder("DELETE FROM jwt_token WHERE token = ? ");
				
				int Count = this.jdbcTemplate.update(queryBuilder.toString(), new Object[] { jwtToken.getToken() });
				
				return Count;
			}
			
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return 0;
	}


	@Override
	public int refreshToken(String token, String newToken) {
		try
		{
			StringBuilder queryBuilder = new StringBuilder("UPDATE jwt_token jwn set jwn.token = '"+newToken+"' ");
			queryBuilder.append("Where jwn.token = '"+token+"' ");
			
			int Count = this.jdbcTemplate.update(queryBuilder.toString(), new Object[] {});
			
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


	/*@Override
	public void storeToken(String userId, String token) throws Exception {
	
		JwtToken jwtn = new JwtToken();

		DateFormat dateFormat = new SimpleDateFormat(dformat);
		Date currenttime = new Date();
		String date = dateFormat.format(currenttime);
		
		jwtn.setToken(token);
		jwtn.setCreatedDateTime(dateFormat.parse(date));
		jwtn.setUserId(userId);

		jwtTokenDao.save(jwtn);
		
	}*/
	
	
	
}
