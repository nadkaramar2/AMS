package ams.cms.dao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import ams.cms.model.JwtToken;
import ams.cms.util.ProcessResponse;

public interface JwtTokenDao extends GenericDao<JwtToken>  {
	
	public int getTokenByUserId(JwtToken jwtToken);
	
	public JwtToken getTokenObjByCurrentToken(String jwtToken);
	
	public int getTokenCount(String jwtToken);
	
	public int updatetokentime(String jwtToken , Date currentDateTime);
	
	public ProcessResponse deletetoken(String userId);
	
	public int countAllToken();
	
	public List<JwtToken> selectAllToken();
	
	public int deleteExpiredToken(JwtToken jwtToken);
	
	public int refreshToken(String token ,String newToken);
	
	//public void storeToken(String userId, String token) throws Exception;

}
