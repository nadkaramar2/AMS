package ams.cms.services;

import java.util.List;

import ams.cms.model.JwtToken;
import ams.cms.model.TransactionTypeModel;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

public interface JwtTokenService 
{
    public int getTokenByUserId(JwtToken jwtToken);
	
	public void storeToken(String userId, String token) throws Exception;
	
	public String checkTokenValidation(String token) throws Exception;
	
	public ProcessResponse deleteTokenById(String UserId);
	
	public int countAllToken();
	
	// public JwtToken selectAllToken();
	
	public int deleteExpiredToken(JwtToken jwtToken);
	
	public List<JwtToken> selectAllToken();
	
	public int refreshToken(String token ,String newToken);

}
