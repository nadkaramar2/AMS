package ams.cms.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.JwtTokenDao;
import ams.cms.model.JwtToken;
import ams.cms.model.UserMaster;
import ams.cms.services.ConfigurationMasterService;
import ams.cms.services.JwtTokenService;
import ams.cms.services.UserMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


@Service
public class JwtTokenServiceImpl implements JwtTokenService  {
	
	String dformat = "yyyy/MM/dd HH:mm:ss";
	String dformat2 = "yyyy-MM-dd HH:mm:ss";

	@Autowired
	JwtTokenDao jwtTokenDao;
	
	@Autowired
	UserMasterService userMasterService;
	
	@Autowired
	ConfigurationMasterService configurationMasterService;
	
	@Override
	public int getTokenByUserId(JwtToken jwtToken) {
		// TODO Auto-generated method stub
		return jwtTokenDao.getTokenByUserId(jwtToken);
	}

	@Override
	public void storeToken(String userId, String token) throws Exception
	{
		
		JwtToken jwtn = new JwtToken();

		DateFormat dateFormat = new SimpleDateFormat(dformat);
		Date currenttime = new Date();
		String date = dateFormat.format(currenttime);
		
		jwtn.setToken(token);
		jwtn.setCreatedDateTime(dateFormat.parse(date));
		jwtn.setUserId(userId);

		jwtTokenDao.save(jwtn);
		
	}

	@Override
	public String checkTokenValidation(String token) throws Exception {
		// TODO Auto-generated method stub
		
		DateFormat dateFormat = new SimpleDateFormat(dformat2);
		String currenttime = dateFormat.format(new Date());
		Date timefromdb;
		long mins = 0;
		int tokenCount = 0;
		
		long idletimeout = 0;
		String participantId ="";

		JwtToken jwtn = new JwtToken();
		String response = "";

		jwtn = jwtTokenDao.getTokenObjByCurrentToken(token);
		
		tokenCount = jwtTokenDao.getTokenCount(token);

		if (tokenCount == 0 || jwtn == null) 
		{
			response = "Invalid";
		}

		else if (jwtn.getToken().equals(token)) 
		{
			 UserMaster um = new UserMaster();
			 um.setStrUserId(jwtn.getUserId());
			 um = userMasterService.getUserInformationByUserId(um);
				
			 participantId = um.getStrParticipantId();
			 idletimeout = configurationMasterService.getIdleTime(participantId);
           
			try {

				timefromdb = dateFormat.parse(dateFormat.format(jwtn.getCreatedDateTime()));

				mins = ((dateFormat.parse(currenttime)).getTime() - timefromdb.getTime()) / (1000 * 60);

				if (mins < idletimeout)
				{
					response = "Valid";
					jwtTokenDao.updatetokentime(token, dateFormat.parse(currenttime));
				}

				if (mins >= idletimeout) 
				{
					response = "Session Expired";
					jwtTokenDao.deleteExpiredToken(jwtn);
				}

			} catch (ParseException e) {

				e.printStackTrace();
			}
		}

		return response;
	}

	@Override
	public ProcessResponse deleteTokenById(String UserId) 
	{	
		return jwtTokenDao.deletetoken(UserId);
	}

	@Override
	public int countAllToken() 
	{
		return jwtTokenDao.countAllToken();
	}

	@Override
	public List<JwtToken> selectAllToken() {
		// TODO Auto-generated method stub
		return jwtTokenDao.selectAllToken();
	}

	@Override
	public int deleteExpiredToken(JwtToken jwtToken) 
	{
		return jwtTokenDao.deleteExpiredToken(jwtToken);
	}

	@Override
	public int refreshToken(String token, String newToken) {
		// TODO Auto-generated method stub
		return jwtTokenDao.refreshToken(token , newToken );
	}

}
